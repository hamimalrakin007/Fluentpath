package com.example.util

import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

private const val TAG = "DictionaryAudioPlayer"

/**
 * Plays real Wiktionary pronunciation recordings (MP3/OGG URLs) asynchronously with
 * genuine MediaPlayer pause/resume support and automatic fallback to pauseable Android TTS
 * if a remote recording fails or is unavailable.
 */
class DictionaryAudioPlayer {
    private var mediaPlayer: MediaPlayer? = null
    private var currentKey: String? = null
    private var isPrepared: Boolean = false

    private val _playbackState = MutableStateFlow(AudioPlaybackSnapshot())
    val playbackState: StateFlow<AudioPlaybackSnapshot> = _playbackState

    fun togglePlayPause(
        key: String,
        audioUrl: String?,
        fallbackWord: String,
        accent: ExaminerAccent,
        ttsSpeaker: TtsSpeaker
    ) {
        val snap = _playbackState.value
        if (snap.isPlayingKey(key)) {
            pause()
            return
        }
        if (snap.isPausedKey(key) && mediaPlayer != null && isPrepared) {
            resume()
            return
        }
        if (audioUrl.isNullOrBlank()) {
            stop()
            ttsSpeaker.togglePlayPause(key = key, text = fallbackWord, accent = accent)
            return
        }
        ttsSpeaker.stop()
        playUrlOrFallback(
            key = key,
            audioUrl = audioUrl,
            fallbackWord = fallbackWord,
            accent = accent,
            ttsSpeaker = ttsSpeaker
        )
    }

    fun playUrlOrFallback(
        audioUrl: String?,
        fallbackWord: String,
        accent: ExaminerAccent,
        ttsSpeaker: TtsSpeaker,
        key: String = audioUrl ?: fallbackWord
    ) {
        if (audioUrl.isNullOrBlank()) {
            stop()
            ttsSpeaker.speak(fallbackWord, accent, key = key)
            return
        }
        stop()
        currentKey = key
        isPrepared = false
        _playbackState.value = AudioPlaybackSnapshot(
            status = AudioPlaybackStatus.PLAYING,
            activeKey = key
        )
        try {
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(audioUrl)
                setOnPreparedListener { mp ->
                    isPrepared = true
                    if (_playbackState.value.status == AudioPlaybackStatus.PLAYING && currentKey == key) {
                        mp.start()
                    }
                }
                setOnCompletionListener { releaseSafely(it) }
                setOnErrorListener { mp, _, _ ->
                    releaseSafely(mp)
                    ttsSpeaker.speak(fallbackWord, accent, key = key)
                    true
                }
                prepareAsync()
            }
            mediaPlayer = player
        } catch (e: Exception) {
            Log.w(TAG, "Audio URL playback failed, falling back to TTS: ${e.message}")
            stop()
            ttsSpeaker.speak(fallbackWord, accent, key = key)
        }
    }

    fun pause() {
        val mp = mediaPlayer ?: return
        runCatching {
            if (mp.isPlaying) {
                mp.pause()
            }
        }
        _playbackState.value = AudioPlaybackSnapshot(
            status = AudioPlaybackStatus.PAUSED,
            activeKey = currentKey
        )
    }

    fun resume() {
        val mp = mediaPlayer ?: return
        if (!isPrepared) return
        runCatching {
            mp.start()
            _playbackState.value = AudioPlaybackSnapshot(
                status = AudioPlaybackStatus.PLAYING,
                activeKey = currentKey
            )
        }.onFailure {
            stop()
        }
    }

    fun stop() {
        mediaPlayer?.let { releaseSafely(it) }
        mediaPlayer = null
        currentKey = null
        isPrepared = false
        _playbackState.value = AudioPlaybackSnapshot()
    }

    private fun releaseSafely(player: MediaPlayer) {
        runCatching {
            if (player.isPlaying) player.stop()
            player.reset()
            player.release()
        }
        if (mediaPlayer === player) {
            mediaPlayer = null
            currentKey = null
            isPrepared = false
            _playbackState.value = AudioPlaybackSnapshot()
        }
    }
}
