package com.example.data.ai

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.ConsoleMessage
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.WeaknessRecordEntity
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayInputStream
import java.io.File
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.roundToInt

private const val TAG = "OnDeviceTutorEngine"
private const val TUTOR_PREFS_NAME = "fluentpath_tutor_prefs"
private const val KEY_MODEL_TIER = "local_tutor_model_tier"
private const val KEY_MODEL_CACHED = "local_tutor_model_cached"
private const val LOCAL_ORIGIN = "https://local.fluentpath.app"
private const val ENTRY_URL = "$LOCAL_ORIGIN/tutor/tutor_engine.html"

enum class LocalTutorModelTier(
    val key: String,
    val shortLabel: String,
    val subtitle: String,
    val approxSizeLabel: String,
    val webGpuF16Id: String,
    val webGpuF32Id: String,
    val wasmModelId: String
) {
    LLAMA_1B(
        key = "LLAMA_1B",
        shortLabel = "Llama 3.2 1B",
        subtitle = "Balanced speed & IELTS coaching",
        approxSizeLabel = "~680 MB",
        webGpuF16Id = "Llama-3.2-1B-Instruct-q4f16_1-MLC",
        webGpuF32Id = "Llama-3.2-1B-Instruct-q4f32_1-MLC",
        wasmModelId = "onnx-community/Llama-3.2-1B-Instruct-ONNX"
    ),
    QWEN_0_6B(
        key = "QWEN_0_6B",
        shortLabel = "Qwen3 0.6B",
        subtitle = "Ultra-light · Great for mid devices",
        approxSizeLabel = "~420 MB",
        webGpuF16Id = "Qwen3-0.6B-q4f16_1-MLC",
        webGpuF32Id = "Qwen3-0.6B-q4f32_1-MLC",
        wasmModelId = "onnx-community/Qwen2.5-0.5B-Instruct"
    ),
    SMOLLM_360M(
        key = "SMOLLM_360M",
        shortLabel = "SmolLM2 360M",
        subtitle = "Ultra-light · Fastest & low-RAM",
        approxSizeLabel = "~250 MB",
        webGpuF16Id = "SmolLM2-360M-Instruct-q4f16_1-MLC",
        webGpuF32Id = "SmolLM2-360M-Instruct-q4f32_1-MLC",
        wasmModelId = "HuggingFaceTB/SmolLM2-360M-Instruct"
    );

    companion object {
        fun fromKey(raw: String?): LocalTutorModelTier =
            entries.firstOrNull { it.key == raw } ?: LLAMA_1B
    }
}

enum class LocalInferenceBackend(val label: String) {
    CHECKING("Detecting hardware..."),
    WEBGPU("WebLLM · WebGPU Worker"),
    WASM_CPU("Transformers · WASM/CPU"),
    UNSUPPORTED("Hardware Unsupported")
}

enum class LocalModelLoadPhase {
    IDLE,
    DOWNLOADING,
    READY,
    UNSUPPORTED,
    ERROR
}

data class LocalTutorEngineStatus(
    val backend: LocalInferenceBackend = LocalInferenceBackend.CHECKING,
    val selectedTier: LocalTutorModelTier = LocalTutorModelTier.LLAMA_1B,
    val resolvedModelId: String = LocalTutorModelTier.LLAMA_1B.webGpuF16Id,
    val hasShaderF16: Boolean = false,
    val phase: LocalModelLoadPhase = LocalModelLoadPhase.IDLE,
    val progressPercent: Int = 0,
    val statusText: String = "Checking local WebGPU & WASM hardware...",
    val isCachedOffline: Boolean = false,
    val deviceNotice: String? = null,
    val errorMessage: String? = null
)

private data class ActiveStreamRequest(
    val onDelta: (String) -> Unit,
    val deferred: CompletableDeferred<String>
)

/**
 * 100% on-device, zero-cost LLM inference controller running inside a dedicated
 * WebView Web Worker (@mlc-ai/web-llm on WebGPU with Browser Cache API persistence,
 * auto-fallback from q4f16_1 to q4f32_1 when shader-f16 is unavailable, and
 * @huggingface/transformers WASM/CPU fallback when WebGPU is unavailable).
 *
 * Strictly zero Gemini API or external cloud LLM calls.
 */
class OnDeviceTutorEngine(context: Context) {

    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences(TUTOR_PREFS_NAME, Context.MODE_PRIVATE)
    private val mainHandler = Handler(Looper.getMainLooper())
    private val activeRequests = ConcurrentHashMap<String, ActiveStreamRequest>()

    private val initialTier = LocalTutorModelTier.fromKey(prefs.getString(KEY_MODEL_TIER, null))
    private val initialCached = prefs.getBoolean(KEY_MODEL_CACHED, false)
    private val skipWebGpuOnEmulator = isEmulatorEnvironment()

    private val _status = MutableStateFlow(
        LocalTutorEngineStatus(
            backend = if (skipWebGpuOnEmulator) LocalInferenceBackend.WASM_CPU else LocalInferenceBackend.CHECKING,
            selectedTier = initialTier,
            resolvedModelId = if (skipWebGpuOnEmulator) initialTier.wasmModelId else initialTier.webGpuF16Id,
            isCachedOffline = initialCached,
            statusText = if (initialCached) {
                "Cached weights ready — opening Personal Tutor will warm the worker."
            } else {
                "Open Personal Tutor to detect local runtime & download model once."
            }
        )
    )
    val status: StateFlow<LocalTutorEngineStatus> = _status.asStateFlow()

    @Volatile
    private var webView: WebView? = null

    @Volatile
    private var pageReady = false

    @Volatile
    private var currentRequestId: String? = null

    private fun isEmulatorEnvironment(): Boolean {
        val fp = Build.FINGERPRINT.lowercase()
        val hw = Build.HARDWARE.lowercase()
        val model = Build.MODEL.lowercase()
        val product = Build.PRODUCT.lowercase()
        val brand = Build.BRAND.lowercase()
        val device = Build.DEVICE.lowercase()
        return fp.startsWith("generic") ||
            fp.contains("emulator") ||
            fp.contains("sdk_gphone") ||
            hw.contains("goldfish") ||
            hw.contains("ranchu") ||
            model.contains("emulator") ||
            model.contains("android sdk built for") ||
            product.contains("sdk") ||
            product.contains("emulator") ||
            (brand.startsWith("generic") && device.startsWith("generic"))
    }

    @SuppressLint("SetJavaScriptEnabled")
    fun obtainWebView(hostContext: Context): WebView {
        webView?.let { existing ->
            (existing.parent as? ViewGroup)?.removeView(existing)
            return existing
        }
        synchronized(this) {
            webView?.let { existing ->
                (existing.parent as? ViewGroup)?.removeView(existing)
                return existing
            }
            val wv = WebView(appContext).apply {
                if (skipWebGpuOnEmulator) {
                    setLayerType(View.LAYER_TYPE_SOFTWARE, null)
                }
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    databaseEnabled = true
                    cacheMode = WebSettings.LOAD_DEFAULT
                    allowFileAccess = false
                    allowContentAccess = false
                    mediaPlaybackRequiresUserGesture = true
                }
                addJavascriptInterface(JsBridge(), "AndroidTutorBridge")
                webChromeClient = object : WebChromeClient() {
                    override fun onConsoleMessage(consoleMessage: ConsoleMessage?): Boolean {
                        if (consoleMessage != null && consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                            Log.w(TAG, "TutorWebView: ${consoleMessage.message()} (line ${consoleMessage.lineNumber()})")
                        }
                        return true
                    }
                }
                webViewClient = object : WebViewClient() {
                    override fun shouldInterceptRequest(
                        view: WebView?,
                        request: WebResourceRequest?
                    ): WebResourceResponse? {
                        val uri = request?.url ?: return super.shouldInterceptRequest(view, request)
                        if (uri.scheme == "https" && uri.host == "local.fluentpath.app") {
                            return serveLocalAsset(uri)
                        }
                        return super.shouldInterceptRequest(view, request)
                    }

                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)
                        if (!pageReady && url == ENTRY_URL) {
                            pageReady = true
                            val tierKey = _status.value.selectedTier.key
                            evalJs("window.TutorEngineApi && window.TutorEngineApi.detectCapabilities('$tierKey', $skipWebGpuOnEmulator);")
                        }
                    }
                }
                loadUrl(ENTRY_URL)
            }
            webView = wv
            return wv
        }
    }

    private fun serveLocalAsset(uri: Uri): WebResourceResponse {
        val rawPath = uri.path.orEmpty().trimStart('/')
        val safePath = when (rawPath) {
            "tutor/tutor_engine.html",
            "tutor/webllm_worker.js",
            "tutor/transformers_worker.js" -> rawPath
            else -> null
        } ?: return WebResourceResponse(
            "text/plain",
            "utf-8",
            404,
            "Not Found",
            mapOf("Access-Control-Allow-Origin" to "*"),
            ByteArrayInputStream(ByteArray(0))
        )

        val mimeType = when {
            safePath.endsWith(".html") -> "text/html"
            safePath.endsWith(".js") -> "application/javascript"
            else -> "application/octet-stream"
        }
        return try {
            val stream = appContext.assets.open(safePath)
            WebResourceResponse(
                mimeType,
                "utf-8",
                200,
                "OK",
                mapOf(
                    "Access-Control-Allow-Origin" to "*",
                    "Cache-Control" to "no-cache"
                ),
                stream
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to serve asset $safePath", e)
            WebResourceResponse(
                "text/plain",
                "utf-8",
                500,
                "Asset Error",
                emptyMap(),
                ByteArrayInputStream(ByteArray(0))
            )
        }
    }

    private fun evalJs(script: String) {
        mainHandler.post {
            val wv = webView ?: return@post
            wv.evaluateJavascript(script, null)
        }
    }

    fun selectModelTier(tier: LocalTutorModelTier, autoLoad: Boolean = false) {
        prefs.edit().putString(KEY_MODEL_TIER, tier.key).apply()
        val currentBackend = _status.value.backend
        val nextResolved = when (currentBackend) {
            LocalInferenceBackend.WASM_CPU -> tier.wasmModelId
            LocalInferenceBackend.WEBGPU -> if (_status.value.hasShaderF16) tier.webGpuF16Id else tier.webGpuF32Id
            else -> tier.webGpuF16Id
        }
        _status.update {
            it.copy(
                selectedTier = tier,
                resolvedModelId = nextResolved,
                phase = if (autoLoad) LocalModelLoadPhase.DOWNLOADING else LocalModelLoadPhase.IDLE,
                progressPercent = if (autoLoad) 1 else 0,
                statusText = if (autoLoad) "Switching to ${tier.shortLabel}..." else "Selected ${tier.shortLabel}. Tap Download to cache locally.",
                isCachedOffline = false,
                errorMessage = null
            )
        }
        if (autoLoad && pageReady) {
            evalJs("window.TutorEngineApi && window.TutorEngineApi.loadModel('${tier.key}');")
        }
    }

    fun downloadAndPrepareModel(tier: LocalTutorModelTier = _status.value.selectedTier) {
        prefs.edit().putString(KEY_MODEL_TIER, tier.key).apply()
        if (!pageReady) {
            _status.update {
                it.copy(
                    selectedTier = tier,
                    phase = LocalModelLoadPhase.DOWNLOADING,
                    progressPercent = 2,
                    statusText = "Starting local runtime worker...",
                    errorMessage = null
                )
            }
            mainHandler.postDelayed({
                if (pageReady) {
                    evalJs("window.TutorEngineApi && window.TutorEngineApi.loadModel('${tier.key}');")
                }
            }, 600L)
            return
        }

        _status.update {
            it.copy(
                selectedTier = tier,
                phase = LocalModelLoadPhase.DOWNLOADING,
                progressPercent = 2,
                statusText = "Preparing ${tier.shortLabel} in Web Worker...",
                errorMessage = null
            )
        }
        evalJs("window.TutorEngineApi && window.TutorEngineApi.loadModel('${tier.key}');")
    }

    fun retryDetection() {
        _status.update {
            it.copy(
                backend = LocalInferenceBackend.CHECKING,
                phase = LocalModelLoadPhase.IDLE,
                progressPercent = 0,
                statusText = "Re-checking WebGPU & WASM capabilities...",
                errorMessage = null
            )
        }
        if (pageReady) {
            evalJs("window.TutorEngineApi && window.TutorEngineApi.detectCapabilities('${_status.value.selectedTier.key}', $skipWebGpuOnEmulator);")
        } else {
            mainHandler.post {
                webView?.loadUrl(ENTRY_URL)
            }
        }
    }

    fun clearLocalModelCache() {
        stopGeneration()
        prefs.edit().putBoolean(KEY_MODEL_CACHED, false).apply()
        if (webView != null) {
            evalJs("window.TutorEngineApi && window.TutorEngineApi.clearLocalModels();")
            mainHandler.post {
                webView?.clearCache(false)
            }
        } else {
            // Clear Chromium Cache Storage & IndexedDB directories directly without initializing WebView
            runCatching {
                val webViewDir = File(appContext.dataDir, "app_webview")
                File(webViewDir, "Default/Cache").deleteRecursively()
                File(webViewDir, "Default/Service Worker/CacheStorage").deleteRecursively()
                File(webViewDir, "Default/IndexedDB").deleteRecursively()
            }
        }
        _status.update {
            it.copy(
                phase = LocalModelLoadPhase.IDLE,
                progressPercent = 0,
                isCachedOffline = false,
                statusText = "Local model cache cleared. Ready to re-download anytime.",
                deviceNotice = "Local model weights removed from browser Cache API.",
                errorMessage = null
            )
        }
    }

    fun stopGeneration() {
        evalJs("window.TutorEngineApi && window.TutorEngineApi.stopGeneration();")
    }

    suspend fun streamTutorReply(
        history: List<TutorChatMessage>,
        question: String,
        profile: LearnerProfileEntity,
        weaknesses: List<WeaknessRecordEntity>,
        onStreamingText: (String) -> Unit
    ): TutorChatMessage {
        val current = _status.value
        if (current.phase != LocalModelLoadPhase.READY) {
            throw IllegalStateException(
                when (current.phase) {
                    LocalModelLoadPhase.DOWNLOADING -> "Local model is still loading (${current.progressPercent}%). Please wait a moment."
                    LocalModelLoadPhase.UNSUPPORTED -> current.deviceNotice ?: "On-device LLM is unsupported on this device."
                    else -> "Please download and initialize the local model first so it runs 100% offline on your device."
                }
            )
        }

        val requestId = UUID.randomUUID().toString()
        val deferred = CompletableDeferred<String>()
        activeRequests[requestId] = ActiveStreamRequest(onDelta = onStreamingText, deferred = deferred)
        currentRequestId = requestId

        val weaknessSummary = weaknesses.take(3).joinToString("; ") {
            "${it.category} (${it.masteryPercent}%)"
        }.ifBlank { "none logged yet" }

        // Concise IELTS tutor system prompt to preserve context budget on lightweight 360M-1B local models
        val systemPrompt = buildString {
            append("You are FluentPath Personal Tutor, a concise, supportive IELTS & English coach. ")
            append("Learner: ${profile.name}, Track: ${profile.ieltsTrack}, ")
            append("Current Band: ${profile.estimatedOverallBand}, Target Band: ${profile.targetOverallBand}, ")
            append("Mode: ${profile.teachingMode}, Top focus areas: $weaknessSummary. ")
            append("Give clear, structured, practical advice in plain text with concrete examples.")
        }

        // Enforce strict sliding context window: system prompt + only last 6 messages + new question
        val messagesArray = JSONArray().apply {
            put(JSONObject().put("role", "system").put("content", systemPrompt))
            history.takeLast(6).forEach { msg ->
                put(
                    JSONObject()
                        .put("role", if (msg.isUser) "user" else "assistant")
                        .put("content", msg.text.take(800))
                )
            }
            put(JSONObject().put("role", "user").put("content", question))
        }

        val payloadJson = JSONObject().put("messages", messagesArray).toString()
        val quotedReqId = JSONObject.quote(requestId)
        val quotedPayload = JSONObject.quote(payloadJson)

        withContext(Dispatchers.Main) {
            evalJs("window.TutorEngineApi && window.TutorEngineApi.streamChat($quotedReqId, $quotedPayload);")
        }

        return try {
            val finalReply = deferred.await()
            TutorChatMessage(isUser = false, text = finalReply)
        } finally {
            activeRequests.remove(requestId)
            if (currentRequestId == requestId) {
                currentRequestId = null
            }
        }
    }

    private inner class JsBridge {

        @JavascriptInterface
        fun onCapabilities(jsonStr: String) {
            runCatching {
                val obj = JSONObject(jsonStr)
                val backendStr = obj.optString("backend", "CHECKING")
                val backend = when (backendStr) {
                    "WEBGPU" -> LocalInferenceBackend.WEBGPU
                    "WASM_CPU" -> LocalInferenceBackend.WASM_CPU
                    "UNSUPPORTED" -> LocalInferenceBackend.UNSUPPORTED
                    else -> LocalInferenceBackend.CHECKING
                }
                val tier = LocalTutorModelTier.fromKey(obj.optString("tier", _status.value.selectedTier.key))
                val resolvedId = obj.optString("resolvedModelId", tier.webGpuF16Id)
                val hasF16 = obj.optBoolean("hasShaderF16", false)
                val isCached = obj.optBoolean("isCached", false)
                val notice = obj.optString("notice", "").takeIf { it.isNotBlank() }

                _status.update { prev ->
                    val nextPhase = when {
                        backend == LocalInferenceBackend.UNSUPPORTED -> LocalModelLoadPhase.UNSUPPORTED
                        isCached && prev.phase == LocalModelLoadPhase.READY -> LocalModelLoadPhase.READY
                        isCached -> LocalModelLoadPhase.DOWNLOADING
                        else -> LocalModelLoadPhase.IDLE
                    }
                    prev.copy(
                        backend = backend,
                        selectedTier = tier,
                        resolvedModelId = resolvedId,
                        hasShaderF16 = hasF16,
                        phase = nextPhase,
                        progressPercent = if (nextPhase == LocalModelLoadPhase.READY) 100 else 0,
                        isCachedOffline = isCached,
                        deviceNotice = notice,
                        statusText = when {
                            backend == LocalInferenceBackend.UNSUPPORTED ->
                                notice ?: "On-device WebGPU & WASM unavailable on this WebView."
                            isCached ->
                                "Found cached local weights — warming worker..."
                            else ->
                                "Tap Download Model once to cache weights for unlimited offline tutoring."
                        }
                    )
                }
            }.onFailure {
                Log.e(TAG, "Error parsing capabilities JSON: $jsonStr", it)
            }
        }

        @JavascriptInterface
        fun onLoadProgress(jsonStr: String) {
            runCatching {
                val obj = JSONObject(jsonStr)
                val progress = obj.optDouble("progress", 0.0).coerceIn(0.0, 1.0)
                val pct = (progress * 100.0).roundToInt().coerceIn(0, 100)
                val text = obj.optString("text", "Downloading local model weights...")
                _status.update {
                    it.copy(
                        phase = LocalModelLoadPhase.DOWNLOADING,
                        progressPercent = pct,
                        statusText = text,
                        errorMessage = null
                    )
                }
            }
        }

        @JavascriptInterface
        fun onModelReady(jsonStr: String) {
            runCatching {
                val obj = JSONObject(jsonStr)
                val modelId = obj.optString("modelId", _status.value.resolvedModelId)
                val backendStr = obj.optString("backend", "WEBGPU")
                val backend = if (backendStr == "WASM_CPU") LocalInferenceBackend.WASM_CPU else LocalInferenceBackend.WEBGPU
                val tier = LocalTutorModelTier.fromKey(obj.optString("tier", _status.value.selectedTier.key))
                val hasF16 = obj.optBoolean("hasShaderF16", _status.value.hasShaderF16)

                _status.update {
                    it.copy(
                        backend = backend,
                        selectedTier = tier,
                        resolvedModelId = modelId,
                        hasShaderF16 = hasF16,
                        phase = LocalModelLoadPhase.READY,
                        progressPercent = 100,
                        isCachedOffline = true,
                        statusText = "Ready · Offline On-Device",
                        errorMessage = null
                    )
                }
                prefs.edit().putBoolean(KEY_MODEL_CACHED, true).apply()
            }
        }

        @JavascriptInterface
        fun onEngineError(jsonStr: String) {
            runCatching {
                val obj = JSONObject(jsonStr)
                val msg = obj.optString("message", "Unable to start local AI engine.")
                val recoverable = obj.optBoolean("recoverable", true)
                _status.update {
                    it.copy(
                        phase = if (recoverable) LocalModelLoadPhase.ERROR else LocalModelLoadPhase.UNSUPPORTED,
                        progressPercent = 0,
                        errorMessage = msg,
                        statusText = if (recoverable) "Model download paused or interrupted" else "Unsupported hardware"
                    )
                }
            }
        }

        @JavascriptInterface
        fun onStreamDelta(jsonStr: String) {
            runCatching {
                val obj = JSONObject(jsonStr)
                val requestId = obj.optString("requestId", "")
                val fullText = obj.optString("text", "")
                val req = activeRequests[requestId] ?: return
                req.onDelta(fullText)
            }
        }

        @JavascriptInterface
        fun onStreamComplete(jsonStr: String) {
            runCatching {
                val obj = JSONObject(jsonStr)
                val requestId = obj.optString("requestId", "")
                val finalText = obj.optString("text", "").trim()
                val stopped = obj.optBoolean("stopped", false)
                val req = activeRequests.remove(requestId) ?: return
                val output = when {
                    finalText.isNotBlank() -> finalText
                    stopped -> "(Generation stopped.)"
                    else -> "I didn't receive a complete response. Please try asking again."
                }
                req.deferred.complete(output)
            }
        }

        @JavascriptInterface
        fun onStreamError(jsonStr: String) {
            runCatching {
                val obj = JSONObject(jsonStr)
                val requestId = obj.optString("requestId", "")
                val msg = obj.optString("message", "On-device inference error.")
                val req = activeRequests.remove(requestId) ?: return
                req.deferred.completeExceptionally(IllegalStateException(msg))
            }
        }

        @JavascriptInterface
        fun onCacheCleared(jsonStr: String) {
            _status.update {
                it.copy(
                    phase = LocalModelLoadPhase.IDLE,
                    progressPercent = 0,
                    isCachedOffline = false,
                    statusText = "Local model cache cleared.",
                    errorMessage = null
                )
            }
        }
    }
}
