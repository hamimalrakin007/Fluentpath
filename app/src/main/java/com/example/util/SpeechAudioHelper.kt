package com.example.util

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.data.voice.AcousticMetrics
import com.example.data.voice.OnDeviceVoiceAnalyzer
import java.io.ByteArrayOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Locale
import java.util.UUID
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference
import kotlin.math.sqrt

private const val TAG = "SpeechAudioHelper"
private const val SAMPLE_RATE_HZ = 16_000
private const val MAX_PCM_BYTES = 16 * 1024 * 1024 // ~8.5 minutes of 16kHz 16-bit mono PCM

enum class ExaminerAccent(val label: String, val locale: Locale) {
    BRITISH("British (UK)", Locale.UK),
    AMERICAN("American (US)", Locale.US),
    AUSTRALIAN("Australian (AU)", Locale.forLanguageTag("en-AU"))
}

enum class VoiceCaptureMode(val label: String, val subtitle: String) {
    LIVE_STT("Quick Dictation", "Single-turn on-device Speech-to-Text"),
    CONTINUOUS_STT("Long-Turn Dictation", "Continuous on-device STT for 1–2 min answers")
}

data class MicPermissionState(
    val isGranted: Boolean,
    val shouldShowRationale: Boolean,
    val wasDeniedPermanently: Boolean,
    val requestPermission: () -> Unit,
    val openAppSettings: () -> Unit
)

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

/**
 * Reusable Compose runtime permission handler for Manifest.permission.RECORD_AUDIO.
 * Tracks granted, rationale, and permanently-denied states cleanly.
 */
@Composable
fun rememberMicrophonePermissionState(
    onPermissionResult: (Boolean) -> Unit = {}
): MicPermissionState {
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }

    fun checkGranted(): Boolean = ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.RECORD_AUDIO
    ) == PackageManager.PERMISSION_GRANTED

    var isGranted by remember { mutableStateOf(checkGranted()) }
    var hasRequestedOnce by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasRequestedOnce = true
        isGranted = granted
        onPermissionResult(granted)
    }

    val rationale = !isGranted && (activity?.let {
        ActivityCompat.shouldShowRequestPermissionRationale(it, Manifest.permission.RECORD_AUDIO)
    } ?: false)

    val permanentlyDenied = !isGranted && hasRequestedOnce && !rationale

    return MicPermissionState(
        isGranted = isGranted,
        shouldShowRationale = rationale,
        wasDeniedPermanently = permanentlyDenied,
        requestPermission = {
            if (checkGranted()) {
                isGranted = true
                onPermissionResult(true)
            } else {
                launcher.launch(Manifest.permission.RECORD_AUDIO)
            }
        },
        openAppSettings = {
            val intent = Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", context.packageName, null)
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    )
}

enum class AudioPlaybackStatus {
    IDLE,
    PLAYING,
    PAUSED
}

data class AudioPlaybackSnapshot(
    val status: AudioPlaybackStatus = AudioPlaybackStatus.IDLE,
    val activeKey: String? = null,
    val progress: Float = 0f
) {
    val isPlaying: Boolean get() = status == AudioPlaybackStatus.PLAYING
    val isPaused: Boolean get() = status == AudioPlaybackStatus.PAUSED
    fun isPlayingKey(key: String): Boolean = status == AudioPlaybackStatus.PLAYING && activeKey == key
    fun isPausedKey(key: String): Boolean = status == AudioPlaybackStatus.PAUSED && activeKey == key
}

/**
 * Self-sufficient on-device Text-to-Speech wrapper powered by Android's native TextToSpeech engine.
 * Supports British (UK), American (US), and Australian (AU) accents plus true word-boundary
 * pause & resume across long passages and short word pronunciations.
 */
class TtsSpeaker(context: Context, private val onSpeakingChanged: (Boolean) -> Unit = {}) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private val mainHandler = Handler(Looper.getMainLooper())

    private val _playbackState = kotlinx.coroutines.flow.MutableStateFlow(AudioPlaybackSnapshot())
    val playbackState: kotlinx.coroutines.flow.StateFlow<AudioPlaybackSnapshot> = _playbackState

    private var activeUtteranceId: String? = null
    private var currentKey: String? = null
    private var fullText: String = ""
    private var segmentBaseOffset: Int = 0
    private var lastSpokenCharIndex: Int = 0
    private var currentAccent: ExaminerAccent = ExaminerAccent.BRITISH
    private var currentSpeechRate: Float = 1.0f

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            isReady = status == TextToSpeech.SUCCESS
            if (isReady) {
                tts?.language = Locale.UK
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        if (utteranceId != activeUtteranceId) return
                        mainHandler.post {
                            val total = fullText.length.coerceAtLeast(1)
                            val prog = (lastSpokenCharIndex.toFloat() / total.toFloat()).coerceIn(0f, 1f)
                            _playbackState.value = AudioPlaybackSnapshot(
                                status = AudioPlaybackStatus.PLAYING,
                                activeKey = currentKey,
                                progress = prog
                            )
                            onSpeakingChanged(true)
                        }
                    }

                    override fun onRangeStart(utteranceId: String?, start: Int, end: Int, frame: Int) {
                        if (utteranceId != activeUtteranceId) return
                        val absoluteIndex = (segmentBaseOffset + start).coerceIn(0, fullText.length)
                        lastSpokenCharIndex = absoluteIndex
                        val total = fullText.length.coerceAtLeast(1)
                        val prog = ((segmentBaseOffset + end).toFloat() / total.toFloat()).coerceIn(0f, 1f)
                        mainHandler.post {
                            if (_playbackState.value.status == AudioPlaybackStatus.PLAYING) {
                                _playbackState.value = _playbackState.value.copy(progress = prog)
                            }
                        }
                    }

                    override fun onDone(utteranceId: String?) {
                        if (utteranceId != activeUtteranceId) return
                        mainHandler.post {
                            activeUtteranceId = null
                            currentKey = null
                            lastSpokenCharIndex = 0
                            segmentBaseOffset = 0
                            _playbackState.value = AudioPlaybackSnapshot()
                            onSpeakingChanged(false)
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        if (utteranceId != activeUtteranceId) return
                        mainHandler.post {
                            activeUtteranceId = null
                            currentKey = null
                            _playbackState.value = AudioPlaybackSnapshot()
                            onSpeakingChanged(false)
                        }
                    }
                })
            }
        }
    }

    fun speak(
        text: String,
        accent: ExaminerAccent = ExaminerAccent.BRITISH,
        speechRate: Float = 1.0f,
        key: String = text
    ) {
        if (!isReady || text.isBlank()) return
        currentKey = key
        fullText = text.trim()
        segmentBaseOffset = 0
        lastSpokenCharIndex = 0
        currentAccent = accent
        currentSpeechRate = speechRate.coerceIn(0.65f, 1.35f)
        startSegment(fullText, offset = 0)
    }

    fun pause() {
        val snap = _playbackState.value
        if (snap.status != AudioPlaybackStatus.PLAYING) return
        activeUtteranceId = null
        tts?.stop()
        val total = fullText.length.coerceAtLeast(1)
        val prog = (lastSpokenCharIndex.toFloat() / total.toFloat()).coerceIn(0f, 1f)
        _playbackState.value = AudioPlaybackSnapshot(
            status = AudioPlaybackStatus.PAUSED,
            activeKey = currentKey,
            progress = prog
        )
        onSpeakingChanged(false)
    }

    fun resume() {
        val snap = _playbackState.value
        if (snap.status != AudioPlaybackStatus.PAUSED || !isReady || fullText.isBlank()) return
        val resumeOffset = lastSpokenCharIndex.coerceIn(0, (fullText.length - 1).coerceAtLeast(0))
        val remaining = fullText.substring(resumeOffset).trimStart()
        if (remaining.isBlank()) {
            startSegment(fullText, offset = 0)
        } else {
            val adjustedOffset = fullText.length - remaining.length
            startSegment(remaining, offset = adjustedOffset)
        }
    }

    fun togglePlayPause(
        key: String,
        text: String,
        accent: ExaminerAccent = ExaminerAccent.BRITISH,
        speechRate: Float = 1.0f
    ) {
        val snap = _playbackState.value
        when {
            snap.isPlayingKey(key) -> pause()
            snap.isPausedKey(key) -> {
                currentAccent = accent
                currentSpeechRate = speechRate.coerceIn(0.65f, 1.35f)
                resume()
            }
            else -> speak(text = text, accent = accent, speechRate = speechRate, key = key)
        }
    }

    private fun startSegment(segmentText: String, offset: Int) {
        segmentBaseOffset = offset
        lastSpokenCharIndex = offset
        val langResult = tts?.setLanguage(currentAccent.locale)
        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts?.language = Locale.US
        }
        tts?.setSpeechRate(currentSpeechRate)
        val utteranceId = UUID.randomUUID().toString()
        activeUtteranceId = utteranceId
        val total = fullText.length.coerceAtLeast(1)
        _playbackState.value = AudioPlaybackSnapshot(
            status = AudioPlaybackStatus.PLAYING,
            activeKey = currentKey,
            progress = (offset.toFloat() / total.toFloat()).coerceIn(0f, 1f)
        )
        onSpeakingChanged(true)
        tts?.speak(segmentText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        activeUtteranceId = null
        currentKey = null
        lastSpokenCharIndex = 0
        segmentBaseOffset = 0
        tts?.stop()
        _playbackState.value = AudioPlaybackSnapshot()
        onSpeakingChanged(false)
    }

    fun shutdown() {
        activeUtteranceId = null
        currentKey = null
        mainHandler.removeCallbacksAndMessages(null)
        tts?.stop()
        tts?.shutdown()
        tts = null
        _playbackState.value = AudioPlaybackSnapshot()
        onSpeakingChanged(false)
    }
}

/**
 * Self-sufficient on-device Speech-to-Text controller wrapping Android's native `SpeechRecognizer`.
 * Supports both single-turn capture and continuous multi-segment dictation (auto-restarting across
 * natural pauses for 1–2 minute IELTS Part 2 answers), while recording live RMS energy samples
 * for real-time acoustic fluency and pause telemetry.
 */
class VoiceCaptureController(
    private val context: Context,
    private val onPartialText: (String) -> Unit,
    private val onFinalText: (String) -> Unit,
    private val onListeningChanged: (Boolean) -> Unit,
    private val onAudioLevelChanged: (Float) -> Unit = {},
    private val onErrorMessage: (String) -> Unit
) {
    private var recognizer: SpeechRecognizer? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private val rmsHistory = CopyOnWriteArrayList<Float>()
    private var keepAliveContinuous = false
    private var activeAccent = ExaminerAccent.BRITISH
    private var consecutiveRestartErrors = 0

    fun isAvailable(): Boolean = SpeechRecognizer.isRecognitionAvailable(context)

    fun resetTelemetry() {
        rmsHistory.clear()
    }

    fun buildAcousticSnapshot(durationSeconds: Int): AcousticMetrics {
        return OnDeviceVoiceAnalyzer.analyzeNormalizedRmsTimeline(
            normalizedSamples = rmsHistory.toList(),
            durationSeconds = durationSeconds
        )
    }

    fun startListening(
        accent: ExaminerAccent = ExaminerAccent.BRITISH,
        continuous: Boolean = false
    ) {
        if (!isAvailable()) {
            onErrorMessage(
                "On-device Speech-to-Text service is unavailable on this device. You can type your answer below."
            )
            return
        }
        stopListening()
        rmsHistory.clear()
        keepAliveContinuous = continuous
        activeAccent = accent
        consecutiveRestartErrors = 0
        startRecognizerSession(accent)
    }

    private fun startRecognizerSession(accent: ExaminerAccent) {
        try {
            recognizer?.destroy()
            recognizer = SpeechRecognizer.createSpeechRecognizer(context).apply {
                setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        consecutiveRestartErrors = 0
                        onListeningChanged(true)
                    }

                    override fun onBeginningOfSpeech() = Unit

                    override fun onRmsChanged(rmsdB: Float) {
                        val normalized = ((rmsdB + 2f) / 12f).coerceIn(0.05f, 1f)
                        rmsHistory.add(normalized)
                        onAudioLevelChanged(normalized)
                    }

                    override fun onBufferReceived(buffer: ByteArray?) = Unit

                    override fun onEndOfSpeech() {
                        onAudioLevelChanged(0.06f)
                    }

                    override fun onError(error: Int) {
                        onAudioLevelChanged(0f)
                        onPartialText("")
                        val isSoftPauseError = error == SpeechRecognizer.ERROR_NO_MATCH ||
                            error == SpeechRecognizer.ERROR_SPEECH_TIMEOUT

                        if (keepAliveContinuous && isSoftPauseError && consecutiveRestartErrors < 4) {
                            consecutiveRestartErrors += 1
                            mainHandler.postDelayed({
                                if (keepAliveContinuous) {
                                    startRecognizerSession(activeAccent)
                                }
                            }, 220L)
                            return
                        }

                        keepAliveContinuous = false
                        onListeningChanged(false)
                        val msg = when (error) {
                            SpeechRecognizer.ERROR_NO_MATCH ->
                                "Didn't catch clear speech—speak closer to the mic or type below."
                            SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                                "No speech heard before timeout. Tap Speak again when ready."
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                                "Microphone permission is required for voice practice."
                            SpeechRecognizer.ERROR_AUDIO ->
                                "Audio input error on this device. Verify mic access or type below."
                            else ->
                                "On-device speech recognition paused (code $error). Tap Speak to continue or type below."
                        }
                        onErrorMessage(msg)
                    }

                    override fun onResults(results: Bundle?) {
                        onAudioLevelChanged(0f)
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val finalUtterance = matches?.firstOrNull().orEmpty().trim()
                        onPartialText("")
                        if (finalUtterance.isNotBlank()) {
                            onFinalText(finalUtterance)
                        }
                        if (keepAliveContinuous) {
                            consecutiveRestartErrors = 0
                            mainHandler.postDelayed({
                                if (keepAliveContinuous) {
                                    startRecognizerSession(activeAccent)
                                }
                            }, 180L)
                        } else {
                            onListeningChanged(false)
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val partial = matches?.firstOrNull().orEmpty().trim()
                        if (partial.isNotBlank()) {
                            onPartialText(partial)
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) = Unit
                })
            }

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, accent.locale.toLanguageTag())
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, accent.locale.toLanguageTag())
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 2200L)
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 1800L)
            }
            recognizer?.startListening(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start SpeechRecognizer", e)
            keepAliveContinuous = false
            onListeningChanged(false)
            onErrorMessage("Could not start speech recognizer: ${e.localizedMessage ?: "unknown error"}")
        }
    }

    fun stopListening() {
        keepAliveContinuous = false
        mainHandler.removeCallbacksAndMessages(null)
        try {
            recognizer?.stopListening()
            recognizer?.destroy()
        } catch (e: Exception) {
            Log.w(TAG, "Error releasing SpeechRecognizer", e)
        } finally {
            recognizer = null
            onListeningChanged(false)
            onAudioLevelChanged(0f)
        }
    }
}

/**
 * Self-sufficient hardware microphone recorder capturing 16kHz mono 16-bit PCM WAV bytes
 * directly via Android's `AudioRecord` for on-device acoustic waveform DSP analysis
 * whenever SpeechRecognizer is unavailable or raw audio analysis is requested.
 */
class AudioClipRecorder(@Suppress("UNUSED_PARAMETER") private val context: Context) {
    private var audioRecord: AudioRecord? = null
    private var captureThread: Thread? = null
    private val recordingFlag = AtomicBoolean(false)
    private val pcmBufferRef = AtomicReference<ByteArrayOutputStream?>(null)
    @Volatile
    private var latestNormalizedLevel: Float = 0f

    val isRecording: Boolean
        get() = recordingFlag.get()

    @SuppressLint("MissingPermission")
    fun startRecording(): Result<Unit> {
        return try {
            stopAndDiscard()
            val minBuf = AudioRecord.getMinBufferSize(
                SAMPLE_RATE_HZ,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            if (minBuf == AudioRecord.ERROR || minBuf == AudioRecord.ERROR_BAD_VALUE) {
                return Result.failure(IllegalStateException("AudioRecord hardware parameters unsupported on this device."))
            }
            val bufferSize = (minBuf * 2).coerceAtLeast(4096)
            val recorder = AudioRecord(
                MediaRecorder.AudioSource.MIC,
                SAMPLE_RATE_HZ,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                bufferSize
            )
            if (recorder.state != AudioRecord.STATE_INITIALIZED) {
                recorder.release()
                return Result.failure(IllegalStateException("Microphone hardware could not be initialized."))
            }

            val pcmOut = ByteArrayOutputStream(bufferSize * 8)
            pcmBufferRef.set(pcmOut)
            audioRecord = recorder
            recordingFlag.set(true)
            latestNormalizedLevel = 0.08f
            recorder.startRecording()

            captureThread = Thread {
                val chunk = ShortArray(1024)
                val byteBuf = ByteBuffer.allocate(chunk.size * 2).order(ByteOrder.LITTLE_ENDIAN)
                while (recordingFlag.get()) {
                    val read = recorder.read(chunk, 0, chunk.size)
                    if (read > 0) {
                        var sumSq = 0.0
                        byteBuf.clear()
                        for (i in 0 until read) {
                            val s = chunk[i]
                            sumSq += (s.toDouble() * s.toDouble())
                            byteBuf.putShort(s)
                        }
                        val rms = sqrt(sumSq / read) / 32768.0
                        latestNormalizedLevel = (rms.toFloat() * 6.5f).coerceIn(0.06f, 1f)
                        synchronized(pcmOut) {
                            if (pcmOut.size() < MAX_PCM_BYTES) {
                                pcmOut.write(byteBuf.array(), 0, read * 2)
                            }
                        }
                    }
                }
            }.apply {
                name = "FluentPathWavCapture"
                start()
            }

            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(TAG, "AudioRecord failed to start", e)
            stopAndDiscard()
            Result.failure(e)
        }
    }

    fun currentNormalizedAmplitude(): Float = if (isRecording) latestNormalizedLevel else 0f

    fun stopAndReadBytes(): Result<ByteArray> {
        return try {
            recordingFlag.set(false)
            captureThread?.join(500)
            captureThread = null
            try {
                audioRecord?.stop()
            } catch (_: Exception) {
            }
            try {
                audioRecord?.release()
            } catch (_: Exception) {
            }
            audioRecord = null
            latestNormalizedLevel = 0f

            val pcmOut = pcmBufferRef.getAndSet(null)
            val pcmBytes = if (pcmOut != null) {
                synchronized(pcmOut) { pcmOut.toByteArray() }
            } else {
                ByteArray(0)
            }
            if (pcmBytes.size < 640) {
                return Result.failure(IllegalStateException("Recorded audio clip was too short. Please speak for at least a second."))
            }
            Result.success(wrapPcmAsWav(pcmBytes, SAMPLE_RATE_HZ))
        } catch (e: Exception) {
            Log.e(TAG, "AudioRecord stop failed", e)
            Result.failure(e)
        }
    }

    fun stopAndDiscard() {
        recordingFlag.set(false)
        try {
            captureThread?.join(300)
        } catch (_: Exception) {
        }
        captureThread = null
        try {
            audioRecord?.stop()
        } catch (_: Exception) {
        }
        try {
            audioRecord?.release()
        } catch (_: Exception) {
        }
        audioRecord = null
        pcmBufferRef.set(null)
        latestNormalizedLevel = 0f
    }

    private fun wrapPcmAsWav(pcmData: ByteArray, sampleRate: Int): ByteArray {
        val channels = 1
        val bitsPerSample = 16
        val byteRate = sampleRate * channels * bitsPerSample / 8
        val blockAlign = channels * bitsPerSample / 8
        val totalDataLen = pcmData.size + 36
        val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            put("RIFF".toByteArray(Charsets.US_ASCII))
            putInt(totalDataLen)
            put("WAVE".toByteArray(Charsets.US_ASCII))
            put("fmt ".toByteArray(Charsets.US_ASCII))
            putInt(16) // Subchunk1Size for PCM
            putShort(1) // PCM format
            putShort(channels.toShort())
            putInt(sampleRate)
            putInt(byteRate)
            putShort(blockAlign.toShort())
            putShort(bitsPerSample.toShort())
            put("data".toByteArray(Charsets.US_ASCII))
            putInt(pcmData.size)
        }.array()
        return header + pcmData
    }
}
