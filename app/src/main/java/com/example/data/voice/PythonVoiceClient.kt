package com.example.data.voice

import android.util.Base64
import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.net.HttpURLConnection
import java.net.URL

private const val TAG = "PythonVoiceClient"

data class PythonVoiceAnalysis(
    val transcript: String,
    val engine: String,
    val durationSeconds: Double,
    val wordsPerMinute: Int,
    val fillerCount: Int,
    val pauseRatio: Double,
    val acousticNotes: String,
    val fluencyBand: Double,
    val lexicalBand: Double,
    val grammarBand: Double,
    val pronunciationBand: Double
)

data class SynthesizedVoiceClip(
    val audioBytes: ByteArray,
    val mimeType: String,
    val engine: String
)

/**
 * HTTP client connecting FluentPath Android voice operations (STT, TTS, and acoustic analysis)
 * directly to the companion Python script (`python_voice_service/voice_server.py`).
 */
class PythonVoiceClient(
    private val baseUrl: String = BuildConfig.PYTHON_VOICE_SERVER_URL.trimEnd('/')
) {

    suspend fun transcribeAudio(
        audioBytes: ByteArray,
        mimeType: String = "audio/wav",
        languageHint: String = "en-GB"
    ): PythonVoiceAnalysis = withContext(Dispatchers.IO) {
        if (audioBytes.isEmpty()) {
            throw IllegalArgumentException("Recorded audio clip is empty. Please speak and try again.")
        }
        val payload = JSONObject().apply {
            put("audio_base64", Base64.encodeToString(audioBytes, Base64.NO_WRAP))
            put("mime_type", mimeType)
            put("language", languageHint)
        }
        val json = postJson("$baseUrl/api/voice/transcribe", payload, readTimeoutMs = 30_000)
        parseAnalysis(json)
    }

    suspend fun analyzeVoiceTurn(
        audioBytes: ByteArray?,
        mimeType: String = "audio/wav",
        languageHint: String = "en-GB",
        durationSeconds: Int = 0,
        typedFallbackText: String? = null
    ): PythonVoiceAnalysis = withContext(Dispatchers.IO) {
        val payload = JSONObject().apply {
            if (audioBytes != null && audioBytes.isNotEmpty()) {
                put("audio_base64", Base64.encodeToString(audioBytes, Base64.NO_WRAP))
                put("mime_type", mimeType)
            }
            put("language", languageHint)
            put("duration_seconds", durationSeconds)
            if (!typedFallbackText.isNullOrBlank()) {
                put("typed_text", typedFallbackText)
            }
        }
        val json = postJson("$baseUrl/api/voice/analyze", payload, readTimeoutMs = 30_000)
        parseAnalysis(json)
    }

    /**
     * Requests spoken audio synthesis from the Python voice script.
     * Returns null if the companion Python script is currently unreachable so callers can
     * fall back seamlessly to Android's native TextToSpeech without dropping playback.
     */
    suspend fun synthesizeSpeechOrNull(
        text: String,
        accentTag: String = "en-GB",
        speechRate: Float = 1.0f
    ): SynthesizedVoiceClip? = withContext(Dispatchers.IO) {
        if (text.isBlank()) return@withContext null
        val payload = JSONObject().apply {
            put("text", text)
            put("accent", accentTag)
            put("rate", speechRate.coerceIn(0.65f, 1.35f).toDouble())
        }
        var conn: HttpURLConnection? = null
        try {
            conn = (URL("$baseUrl/api/voice/synthesize").openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                doOutput = true
                connectTimeout = 2_000
                readTimeout = 8_000
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
                setRequestProperty("Accept", "audio/mpeg, audio/wav, audio/*")
            }
            conn.outputStream.use { it.write(payload.toString().toByteArray(Charsets.UTF_8)) }
            val code = conn.responseCode
            if (code !in 200..299) {
                Log.w(TAG, "Python TTS returned HTTP $code")
                return@withContext null
            }
            val bytes = conn.inputStream.use { input ->
                val out = ByteArrayOutputStream()
                val buf = ByteArray(8192)
                var n: Int
                while (input.read(buf).also { n = it } != -1) {
                    out.write(buf, 0, n)
                }
                out.toByteArray()
            }
            if (bytes.size < 64) return@withContext null
            SynthesizedVoiceClip(
                audioBytes = bytes,
                mimeType = conn.contentType ?: "audio/mpeg",
                engine = conn.getHeaderField("X-Voice-Engine") ?: "python-tts"
            )
        } catch (e: Exception) {
            Log.d(TAG, "Python TTS unreachable (${e.message}); falling back to Android TTS")
            null
        } finally {
            conn?.disconnect()
        }
    }

    private fun postJson(
        endpoint: String,
        payload: JSONObject,
        connectTimeoutMs: Int = 4_000,
        readTimeoutMs: Int = 25_000
    ): JSONObject {
        var conn: HttpURLConnection? = null
        try {
            conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                doOutput = true
                connectTimeout = connectTimeoutMs
                readTimeout = readTimeoutMs
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
                setRequestProperty("Accept", "application/json")
            }
            conn.outputStream.use { it.write(payload.toString().toByteArray(Charsets.UTF_8)) }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) {
                val errMsg = runCatching { JSONObject(body).optString("error") }.getOrNull()
                    ?.takeIf { it.isNotBlank() }
                    ?: "Python Voice Service returned HTTP $code."
                throw IllegalStateException(errMsg)
            }
            return JSONObject(body)
        } catch (e: IllegalStateException) {
            throw e
        } catch (e: Exception) {
            throw IllegalStateException(
                "Could not connect to Python Voice Service at $baseUrl. " +
                    "Start it on your host with: python3 python_voice_service/voice_server.py",
                e
            )
        } finally {
            conn?.disconnect()
        }
    }

    private fun parseAnalysis(json: JSONObject): PythonVoiceAnalysis {
        return PythonVoiceAnalysis(
            transcript = json.optString("transcript", "").trim(),
            engine = json.optString("engine", "python"),
            durationSeconds = json.optDouble("duration_seconds", 0.0),
            wordsPerMinute = json.optInt("words_per_minute", 0),
            fillerCount = json.optInt("filler_count", 0).coerceAtLeast(0),
            pauseRatio = json.optDouble("pause_ratio", 0.15),
            acousticNotes = json.optString(
                "acoustic_notes",
                "Clear, steady voice delivery analyzed by the Python Voice Service."
            ),
            fluencyBand = json.optDouble("fluency_band", 6.5),
            lexicalBand = json.optDouble("lexical_band", 6.0),
            grammarBand = json.optDouble("grammar_band", 6.0),
            pronunciationBand = json.optDouble("pronunciation_band", 6.5)
        )
    }
}
