package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.ai.ExamPacing
import com.example.data.ai.ExaminerStage
import com.example.data.ai.ExaminerTopicBank
import com.example.data.ai.ExaminerTopicPack
import com.example.data.local.LearnerProfileEntity
import com.example.data.voice.AcousticMetrics
import com.example.ui.ExaminerSimulatorUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.AnimatedAudioWave
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.AudioPlayPausePill
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmSandContainer
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExaminerSimulatorScreen(
    profile: LearnerProfileEntity,
    state: ExaminerSimulatorUiState,
    onSelectTopic: (ExaminerTopicPack) -> Unit,
    onSelectPacing: (ExamPacing) -> Unit,
    onStartMock: () -> Unit,
    onUpdatePart2Notes: (String) -> Unit,
    onBeginPart2Speaking: () -> Unit,
    onSubmitTurn: (audioBytes: ByteArray?, typedFallback: String?, durationSeconds: Int, accentLabel: String, acousticMetrics: AcousticMetrics?) -> Unit,
    onFinishEarly: () -> Unit,
    onResetExam: () -> Unit,
    onNavigateNextActivity: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var accent by remember { mutableStateOf(ExaminerAccent.BRITISH) }
    var autoAccentMode by remember { mutableStateOf(true) }
    var autoSpeakFollowUp by remember { mutableStateOf(true) }
    var strictExamMode by remember { mutableStateOf(true) }
    var showTypedFallback by remember { mutableStateOf(false) }
    var typedAnswer by remember { mutableStateOf("") }
    var capturedSpokenText by remember { mutableStateOf("") }
    var livePartialText by remember { mutableStateOf("") }
    var isRecording by remember { mutableStateOf(false) }
    var audioLevel by remember { mutableFloatStateOf(0f) }
    var recordingNotice by remember { mutableStateOf<String?>(null) }
    var pendingRecordAfterPermission by remember { mutableStateOf(false) }

    val ttsSpeaker = remember { TtsSpeaker(context) }
    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
    val examinerAudioKey = "examiner_q_${state.stage.name}"
    val audioClipRecorder = remember { AudioClipRecorder(context) }
    val voiceController = remember {
        VoiceCaptureController(
            context = context,
            onPartialText = { partial -> livePartialText = partial },
            onFinalText = { spoken ->
                capturedSpokenText = if (capturedSpokenText.isBlank()) spoken else "$capturedSpokenText $spoken"
                livePartialText = ""
            },
            onListeningChanged = { active -> isRecording = active },
            onAudioLevelChanged = { level -> audioLevel = level },
            onErrorMessage = { msg -> recordingNotice = msg }
        )
    }
    val useOnDeviceStt = remember { voiceController.isAvailable() }

    val stageBudgetSeconds = remember(state.stage, state.pacing) {
        when (state.stage) {
            ExaminerStage.PART_1_Q1, ExaminerStage.PART_1_Q2 -> state.pacing.part1Seconds
            ExaminerStage.PART_2_PREP -> state.pacing.part2PrepSeconds
            ExaminerStage.PART_2_SPEAKING -> state.pacing.part2SpeakSeconds
            ExaminerStage.PART_3_Q1, ExaminerStage.PART_3_Q2 -> state.pacing.part3Seconds
            else -> 0
        }
    }

    var secondsRemaining by remember(state.stage, state.pacing) {
        mutableIntStateOf(stageBudgetSeconds)
    }

    fun startAudioRecording() {
        ttsSpeaker.stop()
        recordingNotice = null
        capturedSpokenText = ""
        livePartialText = ""
        if (useOnDeviceStt) {
            voiceController.startListening(accent = accent, continuous = true)
            isRecording = true
        } else {
            val startResult = audioClipRecorder.startRecording()
            if (startResult.isSuccess) {
                isRecording = true
            } else {
                isRecording = false
                recordingNotice = "Microphone unavailable: ${startResult.exceptionOrNull()?.localizedMessage ?: "use typed fallback below"}."
                showTypedFallback = true
            }
        }
    }

    fun stopAndEvaluateRecording() {
        if (!isRecording) return
        isRecording = false
        audioLevel = 0f
        val elapsed = (stageBudgetSeconds - secondsRemaining).coerceAtLeast(3)
        if (useOnDeviceStt) {
            voiceController.stopListening()
            val merged = listOf(capturedSpokenText, livePartialText)
                .filter { it.isNotBlank() }
                .joinToString(" ")
                .trim()
            val telemetry = voiceController.buildAcousticSnapshot(elapsed)
            capturedSpokenText = ""
            livePartialText = ""
            if (merged.isBlank()) {
                recordingNotice = "No clear speech recognized. Speak closer to the mic or use the typed fallback below."
                showTypedFallback = true
            } else {
                typedAnswer = ""
                onSubmitTurn(null, merged, elapsed, accent.label, telemetry)
            }
        } else {
            audioClipRecorder.stopAndReadBytes()
                .onSuccess { bytes ->
                    typedAnswer = ""
                    onSubmitTurn(bytes, null, elapsed, accent.label, null)
                }
                .onFailure { err ->
                    recordingNotice = err.localizedMessage ?: "Recording was too short. Try again or use typed fallback."
                }
        }
    }

    val micPermission = rememberMicrophonePermissionState { granted ->
        if (granted && pendingRecordAfterPermission) {
            pendingRecordAfterPermission = false
            startAudioRecording()
        } else {
            pendingRecordAfterPermission = false
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsSpeaker.shutdown()
            voiceController.stopListening()
            audioClipRecorder.stopAndDiscard()
        }
    }

    LaunchedEffect(state.stage, state.currentExaminerPrompt, autoSpeakFollowUp) {
        if (autoSpeakFollowUp &&
            state.stage != ExaminerStage.LOBBY &&
            state.stage != ExaminerStage.FINAL_REPORT &&
            state.currentExaminerPrompt.isNotBlank()
        ) {
            recordingNotice = null
            typedAnswer = ""
            ttsSpeaker.speak(state.currentExaminerPrompt, accent, key = examinerAudioKey)
        }
    }

    LaunchedEffect(state.stage, state.pacing) {
        if (state.stage == ExaminerStage.PART_2_PREP) {
            var left = state.pacing.part2PrepSeconds
            secondsRemaining = left
            while (left > 0) {
                delay(1000)
                left -= 1
                secondsRemaining = left
            }
            onBeginPart2Speaking()
        }
    }

    LaunchedEffect(isRecording, state.stage) {
        if (isRecording) {
            while (isRecording && secondsRemaining > 0) {
                delay(1000)
                secondsRemaining = (secondsRemaining - 1).coerceAtLeast(0)
            }
            if (isRecording && secondsRemaining == 0) {
                stopAndEvaluateRecording()
            }
        }
    }

    LaunchedEffect(isRecording) {
        if (isRecording && !useOnDeviceStt) {
            while (isRecording) {
                audioLevel = audioClipRecorder.currentNormalizedAmplitude()
                delay(90)
            }
            audioLevel = 0f
        }
    }

    BackHandler {
        if (isRecording) {
            voiceController.stopListening()
            audioClipRecorder.stopAndDiscard()
            isRecording = false
        }
        ttsSpeaker.stop()
        if (state.stage == ExaminerStage.LOBBY) onBack() else onResetExam()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        when {
            state.stage == ExaminerStage.LOBBY -> {
                ExaminerLobbyView(
                    state = state,
                    accent = accent,
                    autoAccentMode = autoAccentMode,
                    autoSpeakFollowUp = autoSpeakFollowUp,
                    strictExamMode = strictExamMode,
                    micPermissionGranted = micPermission.isGranted,
                    micPermissionCard = { MicPermissionStatusCard(permissionState = micPermission) },
                    onSelectAutoAccent = {
                        autoAccentMode = true
                        accent = ExaminerAccent.BRITISH
                    },
                    onSelectAccent = {
                        autoAccentMode = false
                        accent = it
                    },
                    onToggleAutoSpeak = { autoSpeakFollowUp = it },
                    onToggleStrictMode = { strictExamMode = it },
                    onSelectTopic = onSelectTopic,
                    onSelectPacing = onSelectPacing,
                    onStartMock = onStartMock,
                    onBack = onBack
                )
            }

            state.isCompilingReport -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(54.dp),
                        strokeWidth = 4.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = "Compiling Official-Style Band Report",
                        style = MaterialTheme.typography.headlineSmall.copy(fontFamily = FrauncesFontFamily)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Scoring fluency, pronunciation, lexical range & grammar across Parts 1–3...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            state.stage == ExaminerStage.FINAL_REPORT && state.finalReport != null -> {
                ExaminerReportContent(
                    profile = profile,
                    topicPack = state.selectedTopic,
                    report = state.finalReport,
                    turns = state.turns,
                    onStartNextActivity = onNavigateNextActivity,
                    onRetakeExam = onResetExam,
                    onBack = onBack
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 720.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        AtelierSubpageHeader(
                            title = "IELTS Mock",
                            subtitle = state.stage.label,
                            onBack = {
                                audioClipRecorder.stopAndDiscard()
                                isRecording = false
                                ttsSpeaker.stop()
                                onBack()
                            },
                            backTestTag = "examiner_back_button",
                            trailingContent = {
                                if (state.turns.isNotEmpty()) {
                                    TextButton(
                                        onClick = {
                                            if (isRecording) {
                                                audioClipRecorder.stopAndDiscard()
                                                isRecording = false
                                            }
                                            onFinishEarly()
                                        },
                                        enabled = !state.isEvaluatingTurn && !state.isCompilingReport,
                                        modifier = Modifier.testTag("examiner_finish_early")
                                    ) {
                                        Icon(Icons.Rounded.Flag, contentDescription = null, modifier = Modifier.size(15.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Finish", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        )
                    }

                    item {
                        ExaminerStageStepper(
                            stage = state.stage,
                            completedTurns = state.turns.size
                        )
                    }

                    if (!micPermission.isGranted) {
                        item { MicPermissionStatusCard(permissionState = micPermission) }
                    }

                    // Examiner Prompt Dark Hero Card
                    item {
                        AtelierDarkHeroCard {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Gavel,
                                            contentDescription = null,
                                            tint = Color(0xFFD5C48D),
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "EXAMINER · ${accent.label.uppercase()}",
                                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                            color = Color(0xFFD5C48D)
                                        )
                                    }
                                    AudioPlayPausePill(
                                        isPlaying = playbackSnap.isPlayingKey(examinerAudioKey),
                                        isPaused = playbackSnap.isPausedKey(examinerAudioKey),
                                        idleLabel = "Replay",
                                        onDarkSurface = true,
                                        onClick = {
                                            ttsSpeaker.togglePlayPause(
                                                key = examinerAudioKey,
                                                text = state.currentExaminerPrompt,
                                                accent = accent
                                            )
                                        },
                                        testTagValue = "examiner_replay_question"
                                    )
                                }
                                Text(
                                    text = state.currentExaminerPrompt,
                                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = FrauncesFontFamily),
                                    color = Color(0xFFFAF7ED)
                                )
                            }
                        }
                    }

                    if (state.stage == ExaminerStage.PART_2_PREP || state.stage == ExaminerStage.PART_2_SPEAKING) {
                        item {
                            AtelierCard {
                                Column(
                                    modifier = Modifier.padding(18.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "PART 2 OFFICIAL CUE CARD",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = state.selectedTopic.part2CueTitle,
                                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = FrauncesFontFamily)
                                    )
                                    state.selectedTopic.part2CueBullets.forEach { bullet ->
                                        Text(
                                            text = "• $bullet",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (state.stage == ExaminerStage.PART_2_PREP) {
                                        OutlinedTextField(
                                            value = state.part2Notes,
                                            onValueChange = onUpdatePart2Notes,
                                            label = { Text("Quick bullet notes") },
                                            minLines = 3,
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("examiner_prep_notes")
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Audio Capture & Timer Card
                    item {
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = String.format("%02d:%02d", secondsRemaining / 60, secondsRemaining % 60),
                                    style = MaterialTheme.typography.displayMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontSize = 36.sp
                                    ),
                                    color = if (isRecording) TerracottaAccent else MaterialTheme.colorScheme.primary
                                )
                                LinearProgressIndicator(
                                    progress = {
                                        if (stageBudgetSeconds <= 0) 0f
                                        else (secondsRemaining.toFloat() / stageBudgetSeconds).coerceIn(0f, 1f)
                                    },
                                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
                                )

                                if (state.stage == ExaminerStage.PART_2_PREP) {
                                    Button(
                                        onClick = onBeginPart2Speaking,
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(50.dp)
                                            .testTag("examiner_start_part2_early")
                                    ) {
                                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Begin 2-Minute Long Turn")
                                    }
                                } else {
                                    AnimatedAudioWave(
                                        isActive = isRecording,
                                        audioLevel = audioLevel,
                                        barColor = if (isRecording) TerracottaAccent else MaterialTheme.colorScheme.primary
                                    )
                                    AnimatedVisibility(visible = isRecording && useOnDeviceStt) {
                                        val previewCaption = listOf(capturedSpokenText, livePartialText)
                                            .filter { it.isNotBlank() }
                                            .joinToString(" ")
                                        LiveSpeechCaptionPill(
                                            statusLabel = "Live capture (${accent.label})...",
                                            partialText = previewCaption,
                                            isTranscribing = false
                                        )
                                    }

                                    if (state.isEvaluatingTurn) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                            Text("Scoring spoken response...", style = MaterialTheme.typography.bodySmall)
                                        }
                                    } else {
                                        Button(
                                            onClick = {
                                                if (isRecording) {
                                                    stopAndEvaluateRecording()
                                                } else if (micPermission.isGranted) {
                                                    startAudioRecording()
                                                } else if (micPermission.wasDeniedPermanently) {
                                                    micPermission.openAppSettings()
                                                } else {
                                                    pendingRecordAfterPermission = true
                                                    micPermission.requestPermission()
                                                }
                                            },
                                            colors = if (isRecording) {
                                                ButtonDefaults.buttonColors(containerColor = TerracottaAccent)
                                            } else {
                                                ButtonDefaults.buttonColors()
                                            },
                                            shape = CircleShape,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(52.dp)
                                                .testTag("examiner_record_button")
                                        ) {
                                            Icon(
                                                imageVector = if (isRecording) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                                contentDescription = stringResource(R.string.cd_mic_record)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(if (isRecording) "Stop & Evaluate Audio" else "Start Spoken Answer")
                                        }
                                        if (!isRecording) {
                                            TextButton(
                                                onClick = { showTypedFallback = !showTypedFallback },
                                                modifier = Modifier.testTag("examiner_toggle_typed_fallback")
                                            ) {
                                                Icon(Icons.Rounded.Keyboard, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(if (showTypedFallback) "Hide Typed Fallback" else "Type Response Instead")
                                            }
                                        }
                                    }

                                    recordingNotice?.let {
                                        Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                                    }

                                    AnimatedVisibility(visible = showTypedFallback && !state.isEvaluatingTurn) {
                                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                            OutlinedTextField(
                                                value = typedAnswer,
                                                onValueChange = { typedAnswer = it },
                                                label = { Text("Typed response fallback") },
                                                minLines = 3,
                                                shape = RoundedCornerShape(14.dp),
                                                modifier = Modifier.fillMaxWidth().testTag("examiner_typed_input")
                                            )
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                TextButton(
                                                    onClick = { typedAnswer = sampleAnswerForStage(state.stage, state.selectedTopic) },
                                                    modifier = Modifier.testTag("examiner_load_sample")
                                                ) {
                                                    Text("Load Sample")
                                                }
                                                OutlinedButton(
                                                    onClick = {
                                                        val elapsed = (stageBudgetSeconds - secondsRemaining).coerceAtLeast(15)
                                                        onSubmitTurn(null, typedAnswer.trim(), elapsed, accent.label, null)
                                                    },
                                                    enabled = typedAnswer.trim().length >= 8,
                                                    shape = RoundedCornerShape(14.dp),
                                                    modifier = Modifier.weight(1f).testTag("examiner_submit_typed_button")
                                                ) {
                                                    Text("Submit Answer")
                                                }
                                            }
                                        }
                                    }
                                }

                                state.errorMessage?.let { err ->
                                    AiErrorBanner(message = err)
                                }
                            }
                        }
                    }

                    if (!strictExamMode && state.latestTurnEvaluation != null) {
                        val latest = state.latestTurnEvaluation
                        item {
                            AtelierCard {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                        Text(
                                            text = "LIVE AUDIO NOTE",
                                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Text(latest.liveMicroNote, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExaminerLobbyView(
    state: ExaminerSimulatorUiState,
    accent: ExaminerAccent,
    autoAccentMode: Boolean,
    autoSpeakFollowUp: Boolean,
    strictExamMode: Boolean,
    micPermissionGranted: Boolean,
    micPermissionCard: @Composable () -> Unit,
    onSelectAutoAccent: () -> Unit,
    onSelectAccent: (ExaminerAccent) -> Unit,
    onToggleAutoSpeak: (Boolean) -> Unit,
    onToggleStrictMode: (Boolean) -> Unit,
    onSelectTopic: (ExaminerTopicPack) -> Unit,
    onSelectPacing: (ExamPacing) -> Unit,
    onStartMock: () -> Unit,
    onBack: () -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Subpage Header (Mockup 15)
        item {
            AtelierSubpageHeader(
                title = "IELTS Mock",
                subtitle = "Examiner simulation",
                onBack = onBack,
                backTestTag = "examiner_back_button"
            )
        }

        // 2. STRICT EXAM MODE Gold Pill + Tagline (Mockup 15)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                AtelierTagPill(
                    text = if (strictExamMode) "STRICT EXAM MODE" else "COACHING EXAM MODE",
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onToggleStrictMode(!strictExamMode) }
                        .testTag("examiner_strict_mode_switch")
                )
                Text(
                    text = "A timed, structured speaking mock.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 3. Midnight Forest TIMED IELTS SPEAKING MOCK TEST Hero Card (Mockup 15)
        item {
            AtelierDarkHeroCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "TIMED IELTS SPEAKING MOCK TEST",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 1.0.sp,
                            fontSize = 10.sp
                        ),
                        color = Color(0xFFD5C48D)
                    )
                    Text(
                        text = "Full speaking interview",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontFamily = FrauncesFontFamily,
                            fontWeight = FontWeight.Medium
                        ),
                        color = Color(0xFFFAF7ED)
                    )
                    Text(
                        text = "Part 1 · Part 2 · Part 3",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFE7E2D4)
                    )
                    Text(
                        text = "Examiner follow-ups adapt to your answers.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFB5C8C6)
                    )
                }
            }
        }

        if (!micPermissionGranted) {
            item { micPermissionCard() }
        }

        // 4. EXAM STRUCTURE REFERENCE Card (Mockup 15)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "EXAM STRUCTURE REFERENCE",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 1.0.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ExamStructureRow("Part 1", "Introduction & interview")
                        ExamStructureRow("Part 2", "Individual long turn")
                        ExamStructureRow("Part 3", "Two-way discussion")
                    }
                }
            }
        }

        // 5. ACCENT AND TIMING Card (Mockup 15)
        item {
            AtelierCard {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "ACCENT AND TIMING",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 0.9.sp,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LobbyOptionPill(
                            label = "Auto",
                            selected = autoAccentMode,
                            onClick = onSelectAutoAccent,
                            modifier = Modifier.weight(1f)
                        )
                        LobbyOptionPill(
                            label = "British",
                            selected = !autoAccentMode && accent == ExaminerAccent.BRITISH,
                            onClick = { onSelectAccent(ExaminerAccent.BRITISH) },
                            modifier = Modifier.weight(1f)
                        )
                        LobbyOptionPill(
                            label = "American",
                            selected = !autoAccentMode && accent == ExaminerAccent.AMERICAN,
                            onClick = { onSelectAccent(ExaminerAccent.AMERICAN) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ExamPacing.entries.forEach { pace ->
                            val selected = state.pacing == pace
                            Surface(
                                shape = CircleShape,
                                color = if (selected) MaterialTheme.colorScheme.primary else if (isDark) DarkSlateContainer else WarmSandContainer,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onSelectPacing(pace) }
                                    .testTag("examiner_pacing_${pace.name.lowercase()}")
                            ) {
                                Text(
                                    text = pace.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Auto-speak examiner follow-up",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Switch(
                            checked = autoSpeakFollowUp,
                            onCheckedChange = onToggleAutoSpeak,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                                checkedTrackColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Topic pack selector
                    Text(
                        text = "TOPIC: ${state.selectedTopic.theme}",
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = MaterialTheme.colorScheme.primary
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ExaminerTopicBank.forEach { pack ->
                            val selected = state.selectedTopic.id == pack.id
                            Surface(
                                shape = CircleShape,
                                color = if (selected) MaterialTheme.colorScheme.primary else if (isDark) DarkSlateContainer else WarmSandContainer,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onSelectTopic(pack) }
                                    .testTag("examiner_topic_${pack.id}")
                            ) {
                                Text(
                                    text = pack.theme,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 6. READY WHEN YOU ARE 00:00 Card (Mockup 15)
        item {
            AtelierCard {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "READY WHEN YOU ARE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 0.9.sp,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "00:00",
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 36.sp
                            ),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "No preparation needed yet",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // 7. Full-width Start timed mock Emerald CTA (Mockup 15)
        item {
            Button(
                onClick = onStartMock,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("examiner_begin_mock_button")
            ) {
                Text("Start timed mock", style = MaterialTheme.typography.titleSmall)
            }
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}

@Composable
private fun ExamStructureRow(part: String, description: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = part,
            style = MaterialTheme.typography.titleSmall.copy(
                fontFamily = FrauncesFontFamily,
                fontWeight = FontWeight.Medium
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(0.32f)
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.68f)
        )
    }
}

@Composable
private fun LobbyOptionPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalFluentPathDarkTheme.current
    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = if (selected) MaterialTheme.colorScheme.primary else if (isDark) DarkSlateContainer else WarmSandContainer
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = JetBrainsMonoFamily
                ),
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ExaminerStageStepper(stage: ExaminerStage, completedTurns: Int) {
    val activeIdx = when (stage) {
        ExaminerStage.PART_1_Q1, ExaminerStage.PART_1_Q2 -> 0
        ExaminerStage.PART_2_PREP, ExaminerStage.PART_2_SPEAKING -> 1
        ExaminerStage.PART_3_Q1, ExaminerStage.PART_3_Q2 -> 2
        else -> 0
    }
    AtelierCard(cornerRadius = 18.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf("Part 1", "Part 2", "Part 3").forEachIndexed { idx, label ->
                Surface(
                    shape = CircleShape,
                    color = if (idx == activeIdx) MaterialTheme.colorScheme.primary else WarmSandContainer
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = if (idx == activeIdx) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
            Text(
                text = "$completedTurns turns",
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

