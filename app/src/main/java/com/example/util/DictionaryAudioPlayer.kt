package com.example.util

import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.Log

private const val TAG = "DictionaryAudioPlayer"

/**
 * Plays real Wiktionary pronunciation recordings (MP3/OGG URLs) asynchronously with
 * automatic fallback to Android TTS if a remote recording fails or is unavailable.
 */
class DictionaryAudioPlayer {
    private var mediaPlayer: MediaPlayer? = null

    fun playUrlOrFallback(
        audioUrl: String?,
        fallbackWord: String,
        accent: ExaminerAccent,
        ttsSpeaker: TtsSpeaker
    ) {
        if (audioUrl.isNullOrBlank()) {
            ttsSpeaker.speak(fallbackWord, accent)
            return
        }
        stop()
        try {
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(audioUrl)
                setOnPreparedListener { it.start() }
                setOnCompletionListener { releaseSafely(it) }
                setOnErrorListener { mp, _, _ ->
                    releaseSafely(mp)
                    ttsSpeaker.speak(fallbackWord, accent)
                    true
                }
                prepareAsync()
            }
            mediaPlayer = player
        } catch (e: Exception) {
            Log.w(TAG, "Audio URL playback failed, falling back to TTS: ${e.message}")
            stop()
            ttsSpeaker.speak(fallbackWord, accent)
        }
    }

    fun stop() {
        mediaPlayer?.let { releaseSafely(it) }
        mediaPlayer = null
    }

    private fun releaseSafely(player: MediaPlayer) {
        runCatching {
            if (player.isPlaying) player.stop()
            player.reset()
            player.release()
        }
        if (mediaPlayer === player) {
            mediaPlayer = null
        }
    }
}
