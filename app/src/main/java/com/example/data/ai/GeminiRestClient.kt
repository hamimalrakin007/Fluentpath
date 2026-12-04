package com.example.data.ai

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

private const val TAG = "GeminiRestClient"
private const val BASE_ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 30_000L

private val TRANSIENT_STATUS_CODES = setOf(408, 429, 500, 502, 503, 504)

data class RestChatTurn(
    val role: String, // "user" or "model"
    val text: String
)

private class GeminiHttpException(
    val statusCode: Int,
    message: String
) : IOException(message)

/**
 * Direct REST client for optional non-voice Gemini text coaching without any Firebase SDK.
 * Reads GEMINI_API_KEY from BuildConfig (injected from .env / AI Studio Secrets panel).
 */
class GeminiRestClient(
    private val apiKey: String = BuildConfig.GEMINI_API_KEY
) {
    fun isConfigured(): Boolean {
        val trimmed = apiKey.trim()
        return trimmed.isNotBlank() && trimmed != "YOUR_GEMINI_API_KEY"
    }

    private fun requireApiKey(): String {
        val trimmed = apiKey.trim()
        if (trimmed.isBlank() || trimmed == "YOUR_GEMINI_API_KEY") {
            throw IllegalStateException(
                "GEMINI_API_KEY is not configured. Add your key in the AI Studio Secrets panel to enable text AI coaching."
            )
        }
        return trimmed
    }

    suspend fun generateStructuredJson(
        systemPrompt: String,
        userPrompt: String,
        responseSchema: JSONObject,
        maxOutputTokens: Int = 4096
    ): JSONObject {
        val raw = runWithFallback(
            primaryCall = { key ->
                postGenerateContent(
                    apiKey = key,
                    model = PRIMARY_MODEL,
                    thinkingLevel = "LOW",
                    systemPrompt = systemPrompt,
                    turns = listOf(RestChatTurn("user", userPrompt)),
                    responseSchema = responseSchema,
                    maxOutputTokens = maxOutputTokens
                )
            },
            fallbackCall = { key ->
                postGenerateContent(
                    apiKey = key,
                    model = FALLBACK_MODEL,
                    thinkingLevel = "MINIMAL",
                    systemPrompt = systemPrompt,
                    turns = listOf(RestChatTurn("user", userPrompt)),
                    responseSchema = responseSchema,
                    maxOutputTokens = maxOutputTokens
                )
            }
        ).trim()

        if (raw.isBlank()) {
            throw IllegalStateException("AI service returned an empty response. Please try again.")
        }
        return JSONObject(raw)
    }

    suspend fun generateChatText(
        systemPrompt: String,
        turns: List<RestChatTurn>,
        maxOutputTokens: Int = 2048
    ): String {
        return runWithFallback(
            primaryCall = { key ->
                postGenerateContent(
                    apiKey = key,
                    model = PRIMARY_MODEL,
                    thinkingLevel = "LOW",
                    systemPrompt = systemPrompt,
                    turns = turns,
                    responseSchema = null,
                    maxOutputTokens = maxOutputTokens
                )
            },
            fallbackCall = { key ->
                postGenerateContent(
                    apiKey = key,
                    model = FALLBACK_MODEL,
                    thinkingLevel = "MINIMAL",
                    systemPrompt = systemPrompt,
                    turns = turns,
                    responseSchema = null,
                    maxOutputTokens = maxOutputTokens
                )
            }
        ).trim()
    }

    private suspend fun runWithFallback(
        primaryCall: suspend (String) -> String,
        fallbackCall: suspend (String) -> String
    ): String {
        val key = requireApiKey()
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { primaryCall(key) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; failing over to $FALLBACK_MODEL")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransient(e)) throw e
            Log.w(TAG, "Primary model hit transient error (${e.message}); failing over to $FALLBACK_MODEL")
        }

        return try {
            withTimeout(FALLBACK_TIMEOUT_MS) { fallbackCall(key) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransient(e)) throw e
            delay(1_200L)
            currentCoroutineContext().ensureActive()
            withTimeout(FALLBACK_TIMEOUT_MS) { fallbackCall(key) }
        }
    }

    private fun isTransient(e: Exception): Boolean = when (e) {
        is GeminiHttpException -> e.statusCode in TRANSIENT_STATUS_CODES
        is IOException -> true
        else -> false
    }

    private suspend fun postGenerateContent(
        apiKey: String,
        model: String,
        thinkingLevel: String,
        systemPrompt: String,
        turns: List<RestChatTurn>,
        responseSchema: JSONObject?,
        maxOutputTokens: Int
    ): String = withContext(Dispatchers.IO) {
        val payload = JSONObject().apply {
            if (systemPrompt.isNotBlank()) {
                put(
                    "systemInstruction",
                    JSONObject().put(
                        "parts",
                        JSONArray().put(JSONObject().put("text", systemPrompt))
                    )
                )
            }
            val contents = JSONArray()
            turns.forEach { turn ->
                contents.put(
                    JSONObject().apply {
                        put("role", turn.role)
                        put("parts", JSONArray().put(JSONObject().put("text", turn.text)))
                    }
                )
            }
            put("contents", contents)
            put(
                "generationConfig",
                JSONObject().apply {
                    put("maxOutputTokens", maxOutputTokens)
                    put("thinkingConfig", JSONObject().put("thinkingLevel", thinkingLevel))
                    if (responseSchema != null) {
                        put("responseMimeType", "application/json")
                        put("responseSchema", responseSchema)
                    }
                }
            )
        }

        val url = URL("$BASE_ENDPOINT/$model:generateContent")
        val conn = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            doOutput = true
            connectTimeout = 8_000
            readTimeout = 28_000
            setRequestProperty("Content-Type", "application/json; charset=utf-8")
            setRequestProperty("x-goog-api-key", apiKey)
        }
        try {
            conn.outputStream.use { it.write(payload.toString().toByteArray(Charsets.UTF_8)) }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) {
                val apiMsg = runCatching {
                    JSONObject(body).optJSONObject("error")?.optString("message")
                }.getOrNull()?.takeIf { it.isNotBlank() } ?: "Gemini API error (HTTP $code)"
                throw GeminiHttpException(code, apiMsg)
            }
            extractCandidateText(JSONObject(body))
        } finally {
            conn.disconnect()
        }
    }

    private fun extractCandidateText(root: JSONObject): String {
        val candidates = root.optJSONArray("candidates") ?: return ""
        val first = candidates.optJSONObject(0) ?: return ""
        val parts = first.optJSONObject("content")?.optJSONArray("parts") ?: return ""
        val out = StringBuilder()
        for (i in 0 until parts.length()) {
            val part = parts.optJSONObject(i) ?: continue
            if (part.optBoolean("thought", false)) continue
            val text = part.optString("text", "")
            if (text.isNotEmpty()) out.append(text)
        }
        return out.toString()
    }
}
