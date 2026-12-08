package com.example.ui.screens

import android.content.Context
import android.webkit.WebView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.ai.LocalInferenceBackend
import com.example.data.ai.LocalModelLoadPhase
import com.example.data.ai.LocalTutorEngineStatus
import com.example.data.ai.LocalTutorModelTier
import com.example.ui.TutorUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.AudioPlayPauseIconButton
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmSandContainer
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState

private const val TUTOR_UI_PREFS = "fluentpath_tutor_prefs"
private const val KEY_AUTO_SPEAK = "auto_speak_replies"

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PersonalTutorScreen(
    state: TutorUiState,
    engineStatus: LocalTutorEngineStatus = LocalTutorEngineStatus(),
    webViewFactory: ((Context) -> WebView)? = null,
    onSelectModel: (LocalTutorModelTier, Boolean) -> Unit = { _, _ -> },
    onDownloadModel: (LocalTutorModelTier) -> Unit = {},
    onRetryDetection: () -> Unit = {},
    onStopGenerating: () -> Unit = {},
    onAskTutor: (String) -> Unit,
    onTranscribeVoiceQuestion: (ByteArray, String) -> Unit,
    onNavigateToSetup: () -> Unit = {},
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val isDark = LocalFluentPathDarkTheme.current
    var input by remember { mutableStateOf("") }
    var isListening by remember { mutableStateOf(false) }
    var livePartial by remember { mutableStateOf("") }
    var voiceNotice by remember { mutableStateOf<String?>(null) }
    var pendingVoiceStart by remember { mutableStateOf(false) }
    var lastAutoSpokenId by remember { mutableStateOf<Long?>(null) }

    val latestOnAskTutor by rememberUpdatedState(onAskTutor)
    val ttsSpeaker = remember { TtsSpeaker(context) }
    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
    val audioClipRecorder = remember { AudioClipRecorder(context) }
    val listState = rememberLazyListState()

    val voiceController = remember {
        VoiceCaptureController(
            context = context,
            onPartialText = { partial -> livePartial = partial },
            onFinalText = { spoken ->
                livePartial = ""
                if (spoken.isNotBlank()) latestOnAskTutor(spoken)
            },
            onListeningChanged = { active -> isListening = active },
            onErrorMessage = { msg -> voiceNotice = msg }
        )
    }
    val useLiveStt = remember { voiceController.isAvailable() }

    LaunchedEffect(state.messages.size, state.streamingReply.length) {
        val total = state.messages.size + if (state.streamingReply.isNotEmpty() || state.isResponding) 1 else 0
        if (total > 0) {
            listState.animateScrollToItem((total + 2).coerceAtLeast(0))
        }
    }

    // Honor Local Tutor auto-speak preference on completed replies
    LaunchedEffect(state.messages.size, state.isResponding) {
        if (!state.isResponding) {
            val latest = state.messages.lastOrNull()
            val autoSpeak = context.getSharedPreferences(TUTOR_UI_PREFS, Context.MODE_PRIVATE)
                .getBoolean(KEY_AUTO_SPEAK, false)
            if (autoSpeak && latest != null && !latest.isUser && latest.id != lastAutoSpokenId) {
                lastAutoSpokenId = latest.id
                ttsSpeaker.speak(latest.text, ExaminerAccent.BRITISH, key = "tutor_msg_${latest.id}")
            }
        }
    }

    fun startVoiceQuestion() {
        ttsSpeaker.stop()
        voiceNotice = null
        livePartial = ""
        if (useLiveStt) {
            voiceController.startListening(ExaminerAccent.BRITISH)
        } else {
            val res = audioClipRecorder.startRecording()
            if (res.isSuccess) {
                isListening = true
            } else {
                voiceNotice = res.exceptionOrNull()?.localizedMessage ?: "Unable to start microphone."
            }
        }
    }

    fun stopVoiceQuestion() {
        if (useLiveStt) {
            voiceController.stopListening()
            if (livePartial.isNotBlank()) {
                val spoken = livePartial
                livePartial = ""
                latestOnAskTutor(spoken)
            }
        } else {
            isListening = false
            audioClipRecorder.stopAndReadBytes()
                .onSuccess { bytes -> onTranscribeVoiceQuestion(bytes, ExaminerAccent.BRITISH.locale.toLanguageTag()) }
                .onFailure { err -> voiceNotice = err.localizedMessage ?: "Audio capture failed." }
        }
    }

    val micPermission = rememberMicrophonePermissionState { granted ->
        if (granted && pendingVoiceStart) {
            pendingVoiceStart = false
            startVoiceQuestion()
        } else {
            pendingVoiceStart = false
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsSpeaker.shutdown()
            voiceController.stopListening()
            audioClipRecorder.stopAndDiscard()
        }
    }

    val isModelReady = engineStatus.phase == LocalModelLoadPhase.READY
    val quickPrompts = listOf(
        "Essay structure" to "How should I structure a Band 7.5 Task 2 essay?",
        "Speaking tips" to "How can I speak more naturally in IELTS Speaking Part 2?",
        "Study plan" to "Build my 20-minute daily revision plan"
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        if (webViewFactory != null) {
            AndroidView(
                factory = webViewFactory,
                modifier = Modifier
                    .size(1.dp)
                    .alpha(0f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .padding(horizontal = 20.dp)
        ) {
            // 1. Subpage Header (Mockup 12)
            AtelierSubpageHeader(
                title = "Personal AI Tutor",
                subtitle = "Guidance when you need it",
                onBack = onBack,
                backTestTag = "tutor_back_button",
                trailingContent = {
                    IconButton(
                        onClick = onNavigateToSetup,
                        modifier = Modifier.testTag("tutor_setup_header_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MoreHoriz,
                            contentDescription = "Local model settings",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                modifier = Modifier.padding(top = 10.dp, bottom = 8.dp)
            )

            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 8.dp)
            ) {
                // Status pill + tagline (Mockup 12)
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        AtelierTagPill(
                            text = when (engineStatus.phase) {
                                LocalModelLoadPhase.READY -> "OFFLINE ON-DEVICE"
                                LocalModelLoadPhase.DOWNLOADING -> "DOWNLOADING · ${engineStatus.progressPercent}%"
                                LocalModelLoadPhase.UNSUPPORTED -> "HARDWARE NOTICE"
                                LocalModelLoadPhase.ERROR -> "SETUP NEEDED"
                                LocalModelLoadPhase.IDLE -> "ON-DEVICE READY TO CACHE"
                            },
                            modifier = Modifier.testTag("tutor_ready_offline_badge")
                        )
                        Text(
                            text = "A study partner for your next question.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // 2. Midnight Forest "Meet Lumi" Dark Hero Card (Mockup 12)
                item {
                    AtelierDarkHeroCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Meet Lumi",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = "Ask about IELTS rubrics, study plans, or overcoming test anxiety.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFC5D5D2)
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFF194B4E),
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable {
                                            if (engineStatus.phase == LocalModelLoadPhase.IDLE) {
                                                onDownloadModel(engineStatus.selectedTier)
                                            } else {
                                                onNavigateToSetup()
                                            }
                                        }
                                        .testTag(
                                            if (engineStatus.phase == LocalModelLoadPhase.IDLE) "tutor_download_button"
                                            else "tutor_hero_status_pill"
                                        )
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        if (engineStatus.phase == LocalModelLoadPhase.IDLE) {
                                            Icon(Icons.Rounded.Download, contentDescription = null, tint = Color(0xFFD8EBE7), modifier = Modifier.size(14.dp))
                                        }
                                        Text(
                                            text = when (engineStatus.phase) {
                                                LocalModelLoadPhase.READY -> "READY TO HELP"
                                                LocalModelLoadPhase.DOWNLOADING -> "CACHING ${engineStatus.progressPercent}%"
                                                LocalModelLoadPhase.IDLE -> if (engineStatus.backend == LocalInferenceBackend.CHECKING) "CHECKING DEVICE..." else "DOWNLOAD ${engineStatus.selectedTier.shortLabel.uppercase()}"
                                                else -> "MANAGE MODEL"
                                            },
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = JetBrainsMonoFamily,
                                                letterSpacing = 0.8.sp,
                                                fontSize = 10.sp
                                            ),
                                            color = Color(0xFFD8EBE7)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Image(
                                painter = painterResource(id = R.drawable.img_mascot_guide),
                                contentDescription = stringResource(R.string.cd_mascot_guide),
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.size(96.dp)
                            )
                        }
                    }
                }

                // Inline Download Progress or Error/Unsupported Helper if not Ready
                if (engineStatus.phase == LocalModelLoadPhase.DOWNLOADING) {
                    item {
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(engineStatus.statusText, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                    Text(
                                        text = "${engineStatus.progressPercent}%",
                                        style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.testTag("tutor_download_percent")
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { (engineStatus.progressPercent / 100f).coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(CircleShape)
                                        .testTag("tutor_download_progress_bar")
                                )
                            }
                        }
                    }
                } else if (engineStatus.phase == LocalModelLoadPhase.ERROR || engineStatus.phase == LocalModelLoadPhase.UNSUPPORTED) {
                    item {
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = engineStatus.errorMessage ?: engineStatus.deviceNotice ?: "On-device model unavailable.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(onClick = onRetryDetection) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Retry")
                                    }
                                    if (engineStatus.selectedTier != LocalTutorModelTier.SMOLLM_360M) {
                                        Button(onClick = { onSelectModel(LocalTutorModelTier.SMOLLM_360M, true) }) {
                                            Icon(Icons.Rounded.Bolt, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Use SmolLM2 360M")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (!micPermission.isGranted) {
                    item { MicPermissionStatusCard(permissionState = micPermission) }
                }

                state.errorMessage?.let { err ->
                    item { AiErrorBanner(message = err) }
                }

                voiceNotice?.let { notice ->
                    item {
                        Text(
                            text = notice,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }

                // 3. YOUR CONVERSATION Section (Mockup 12)
                if (state.messages.isNotEmpty() || state.streamingReply.isNotEmpty() || state.isResponding) {
                    item {
                        Text(
                            text = "YOUR CONVERSATION",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 1.0.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                itemsIndexed(state.messages, key = { _, it -> it.id }) { idx, msg ->
                    val isLastTutorMsg = !msg.isUser && idx == state.messages.lastIndex && !state.isResponding
                    if (msg.isUser) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.End
                        ) {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = if (isDark) DarkSlateContainer else WarmSandContainer,
                                modifier = Modifier.widthIn(max = 310.dp)
                            ) {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                                )
                            }
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.Start
                        ) {
                            AtelierCard(modifier = Modifier.widthIn(max = 340.dp)) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "LUMI · PERSONAL COACH",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = JetBrainsMonoFamily,
                                                letterSpacing = 0.8.sp,
                                                fontSize = 10.sp
                                            ),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        val msgAudioKey = "tutor_msg_${msg.id}"
                                        AudioPlayPauseIconButton(
                                            isPlaying = playbackSnap.isPlayingKey(msgAudioKey),
                                            isPaused = playbackSnap.isPausedKey(msgAudioKey),
                                            onClick = {
                                                ttsSpeaker.togglePlayPause(
                                                    key = msgAudioKey,
                                                    text = msg.text,
                                                    accent = ExaminerAccent.BRITISH
                                                )
                                            },
                                            buttonSize = 32.dp,
                                            iconSize = 16.dp,
                                            testTagValue = "tutor_audio_${msg.id}"
                                        )
                                    }
                                    Text(
                                        text = msg.text,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (isLastTutorMsg && isModelReady) {
                                        Surface(
                                            shape = CircleShape,
                                            color = if (isDark) Color(0xFF332D19) else Color(0xFFEFE2AF),
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .clickable {
                                                    onAskTutor("Please elaborate on that with one specific Band 7.5 example.")
                                                }
                                        ) {
                                            Text(
                                                text = "KEEP ELABORATING",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontFamily = JetBrainsMonoFamily,
                                                    letterSpacing = 0.8.sp,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                ),
                                                color = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (state.streamingReply.isNotEmpty()) {
                    item {
                        AtelierCard(modifier = Modifier.widthIn(max = 340.dp)) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "LUMI · STREAMING ON-DEVICE",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    CircularProgressIndicator(modifier = Modifier.size(14.dp), strokeWidth = 2.dp)
                                }
                                Text(text = state.streamingReply, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                } else if (state.isResponding) {
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                            Text("Thinking locally on your device...", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }

                // 4. Quick Prompts Card (Mockup 12)
                item {
                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Quick prompts",
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                quickPrompts.forEach { (label, promptText) ->
                                    Surface(
                                        shape = CircleShape,
                                        color = if (isDark) DarkSlateContainer else WarmSandContainer,
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .clickable(enabled = isModelReady && !state.isResponding && !state.isTranscribingAudio) {
                                                onAskTutor(promptText)
                                            }
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 5. Rounded Composer "Ask anything" + Emerald Up-Arrow Send / Stop + Mic + Footer Link (Mockup 12)
            AnimatedVisibility(visible = isListening || state.isTranscribingAudio) {
                LiveSpeechCaptionPill(
                    statusLabel = when {
                        state.isTranscribingAudio -> "Processing on-device voice input..."
                        useLiveStt -> "Ask aloud — Speech-to-Text active"
                        else -> "Recording voice question — tap Stop to send"
                    },
                    partialText = livePartial,
                    isTranscribing = state.isTranscribingAudio,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
            }

            AtelierCard(cornerRadius = 22.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = {
                            if (isListening) {
                                stopVoiceQuestion()
                            } else if (micPermission.isGranted) {
                                startVoiceQuestion()
                            } else if (micPermission.wasDeniedPermanently) {
                                micPermission.openAppSettings()
                            } else {
                                pendingVoiceStart = true
                                micPermission.requestPermission()
                            }
                        },
                        enabled = isModelReady && !state.isResponding && !state.isTranscribingAudio,
                        modifier = Modifier
                            .size(40.dp)
                            .testTag("tutor_mic_button")
                    ) {
                        Icon(
                            imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                            contentDescription = stringResource(R.string.cd_mic_record),
                            tint = if (isListening) TerracottaAccent else MaterialTheme.colorScheme.primary
                        )
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        if (input.isEmpty()) {
                            Text(
                                text = if (isModelReady) "Ask anything" else "Cache local model to chat",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        BasicTextField(
                            value = input,
                            onValueChange = { input = it },
                            enabled = !state.isResponding,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface
                            ),
                            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("tutor_input")
                        )
                    }

                    if (state.isResponding) {
                        Surface(
                            shape = CircleShape,
                            color = TerracottaAccent
                        ) {
                            IconButton(
                                onClick = onStopGenerating,
                                modifier = Modifier
                                    .size(42.dp)
                                    .testTag("tutor_stop_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Stop,
                                    contentDescription = stringResource(R.string.cd_stop_generation),
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    } else {
                        val canSend = isModelReady && !state.isTranscribingAudio && input.isNotBlank()
                        Surface(
                            shape = CircleShape,
                            color = if (canSend) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                        ) {
                            IconButton(
                                onClick = {
                                    if (canSend) {
                                        onAskTutor(input)
                                        input = ""
                                    }
                                },
                                enabled = canSend,
                                modifier = Modifier
                                    .size(42.dp)
                                    .testTag("tutor_send_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ArrowUpward,
                                    contentDescription = stringResource(R.string.cd_send_message),
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Local model settings · ${if (engineStatus.isCachedOffline || isModelReady) "Cached offline" else "Manage cache"}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(CircleShape)
                    .clickable(onClick = onNavigateToSetup)
                    .padding(vertical = 4.dp)
                    .testTag("tutor_local_settings_footer")
            )
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}
