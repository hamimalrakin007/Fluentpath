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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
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
    var strictExamMode by remember { mutableStateOf(false) }
    var showLiveTelemetry by remember { mutableStateOf(true) }
    var showTypedFallback by remember { mutableStateOf(false) }
    var typedAnswer by remember { mutableStateOf("") }
    var capturedSpokenText by remember { mutableStateOf("") }
    var livePartialText by remember { mutableStateOf("") }
    var isRecording by remember { mutableStateOf(false) }
    var isExaminerSpeaking by remember { mutableStateOf(false) }
    var audioLevel by remember { mutableFloatStateOf(0f) }
    var recordingNotice by remember { mutableStateOf<String?>(null) }
    var pendingRecordAfterPermission by remember { mutableStateOf(false) }

    val ttsSpeaker = remember {
        TtsSpeaker(context) { speaking -> isExaminerSpeaking = speaking }
    }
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

    // Automatically speak every new examiner prompt aloud
    LaunchedEffect(state.stage, state.currentExaminerPrompt) {
        if (state.stage != ExaminerStage.LOBBY &&
            state.stage != ExaminerStage.FINAL_REPORT &&
            state.currentExaminerPrompt.isNotBlank()
        ) {
            recordingNotice = null
            typedAnswer = ""
            ttsSpeaker.speak(state.currentExaminerPrompt, accent)
        }
    }

    // Countdown timer for Part 2 Prep phase (auto-advances to Part 2 Speaking at 00:00)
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

    // Countdown timer during active audio recording (auto-stops & evaluates at 00:00!)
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

    // Smooth real-time hardware microphone amplitude metering when fallback WAV recorder is active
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(stringResource(R.string.lab_examiner_title), style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = state.stage.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            audioClipRecorder.stopAndDiscard()
                            isRecording = false
                            ttsSpeaker.stop()
                            onBack()
                        },
                        modifier = Modifier.testTag("examiner_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                },
                actions = {
                    if (state.stage != ExaminerStage.LOBBY && state.stage != ExaminerStage.FINAL_REPORT && state.turns.isNotEmpty()) {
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
                            Icon(Icons.Rounded.Flag, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Finish & Score")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .editorialBackdrop()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            when {
                state.stage == ExaminerStage.LOBBY -> {
                    ExaminerLobbyView(
                        state = state,
                        accent = accent,
                        strictExamMode = strictExamMode,
                        showLiveTelemetry = showLiveTelemetry && !strictExamMode,
                        micPermissionGranted = micPermission.isGranted,
                        micPermissionCard = { MicPermissionStatusCard(permissionState = micPermission) },
                        onSelectAccent = { accent = it },
                        onToggleStrictMode = { strict ->
                            strictExamMode = strict
                            if (strict) showLiveTelemetry = false
                        },
                        onToggleTelemetry = { showLiveTelemetry = it },
                        onSelectTopic = onSelectTopic,
                        onSelectPacing = onSelectPacing,
                        onStartMock = onStartMock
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
                        Text("Compiling Official-Style Band Report", style = MaterialTheme.typography.headlineSmall)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Compiling your on-device voice fluency, pronunciation, vocabulary, and grammar across Parts 1–3...",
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
                        onRetakeExam = onResetExam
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
                        // 1. Refined 3-Part Exam Visual Stepper
                        item {
                            ExaminerStageStepper(
                                stage = state.stage,
                                completedTurns = state.turns.size
                            )
                        }

                        if (!micPermission.isGranted) {
                            item { MicPermissionStatusCard(permissionState = micPermission) }
                        }

                        // 2. Examiner Speaking Card
                        item {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(24.dp),
                                shadowElevation = 4.dp
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Brush.linearGradient(listOf(OxfordTealDeep, OxfordTeal))
                                        )
                                        .padding(18.dp)
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Surface(
                                                    shape = CircleShape,
                                                    color = WarmGold.copy(alpha = 0.24f)
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Rounded.Gavel,
                                                        contentDescription = null,
                                                        tint = Color(0xFFFFE5B4),
                                                        modifier = Modifier.padding(7.dp).size(18.dp)
                                                    )
                                                }
                                                Column {
                                                    Text(
                                                        text = "IELTS EXAMINER · ${accent.label.uppercase()}",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = Color(0xFFFFE5B4)
                                                    )
                                                    Text(
                                                        text = if (isExaminerSpeaking) "Speaking aloud..." else "Listening for your response",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = Color(0xFFB7ECE1)
                                                    )
                                                }
                                            }
                                            OutlinedButton(
                                                onClick = { ttsSpeaker.speak(state.currentExaminerPrompt, accent) },
                                                shape = CircleShape,
                                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                                modifier = Modifier.testTag("examiner_replay_question")
                                            ) {
                                                Icon(
                                                    Icons.AutoMirrored.Rounded.VolumeUp,
                                                    contentDescription = stringResource(R.string.cd_play_audio),
                                                    tint = Color.White,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text("Replay", color = Color.White, style = MaterialTheme.typography.labelSmall)
                                            }
                                        }
                                        Text(
                                            text = state.currentExaminerPrompt,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }

                        // 3. Part 2 Official Cue Card & Prep Scratchpad (when in Part 2)
                        if (state.stage == ExaminerStage.PART_2_PREP || state.stage == ExaminerStage.PART_2_SPEAKING) {
                            item {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(22.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.5.dp, WarmGold.copy(alpha = 0.6f))
                                ) {
                                    Column(
                                        modifier = Modifier.padding(18.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "PART 2 OFFICIAL CUE CARD",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = state.selectedTopic.part2CueTitle,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        state.selectedTopic.part2CueBullets.forEach { bullet ->
                                            Text(
                                                text = "• $bullet",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        if (state.stage == ExaminerStage.PART_2_PREP) {
                                            Spacer(modifier = Modifier.height(6.dp))
                                            OutlinedTextField(
                                                value = state.part2Notes,
                                                onValueChange = onUpdatePart2Notes,
                                                label = { Text("Quick bullet notes (1-minute scratchpad)") },
                                                placeholder = { Text("Jot keywords: where, who, turning point, reflection...") },
                                                minLines = 3,
                                                shape = RoundedCornerShape(14.dp),
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .testTag("examiner_prep_notes")
                                            )
                                        } else if (state.part2Notes.isNotBlank()) {
                                            Surface(
                                                shape = RoundedCornerShape(12.dp),
                                                color = MaterialTheme.colorScheme.surfaceContainer
                                            ) {
                                                Column(modifier = Modifier.padding(12.dp)) {
                                                    Text("YOUR PREP NOTES", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                                    Text(state.part2Notes, style = MaterialTheme.typography.bodySmall)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // 4. Countdown Clock & Live Audio Capture Deck
                        item {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(24.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(
                                    if (isRecording) 2.dp else 1.dp,
                                    if (isRecording) TerracottaAccent else MaterialTheme.colorScheme.outlineVariant
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    val elapsedSeconds = (stageBudgetSeconds - secondsRemaining).coerceAtLeast(0)

                                    CountdownRingTimer(
                                        secondsRemaining = secondsRemaining,
                                        totalSeconds = stageBudgetSeconds,
                                        isRecording = isRecording,
                                        isPrep = state.stage == ExaminerStage.PART_2_PREP
                                    )

                                    if (state.stage == ExaminerStage.PART_2_SPEAKING) {
                                        Part2PacingChip(elapsedSeconds = elapsedSeconds)
                                    }

                                    if (state.stage == ExaminerStage.PART_2_PREP) {
                                        Text(
                                            text = "Organize 3–4 keywords. Recording opens automatically when time reaches 00:00.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Button(
                                            onClick = onBeginPart2Speaking,
                                            shape = CircleShape,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(52.dp)
                                                .testTag("examiner_start_part2_early")
                                        ) {
                                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("I'm Ready — Begin 2-Minute Long Turn")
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
                                                statusLabel = "On-device voice capture active (${accent.label})...",
                                                partialText = previewCaption,
                                                isTranscribing = false
                                            )
                                        }

                                        if (state.isEvaluatingTurn) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                                modifier = Modifier.padding(vertical = 8.dp)
                                            ) {
                                                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                                                Text(
                                                    text = "Analyzing on-device voice telemetry & preparing next question...",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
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
                                                    .height(54.dp)
                                                    .testTag("examiner_record_button")
                                            ) {
                                                Icon(
                                                    imageVector = if (isRecording) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                                    contentDescription = stringResource(R.string.cd_mic_record)
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(
                                                    text = if (isRecording) "Stop & Evaluate Audio" else "Start Spoken Answer",
                                                    style = MaterialTheme.typography.titleSmall
                                                )
                                            }

                                            if (isRecording && !strictExamMode) {
                                                TextButton(
                                                    onClick = {
                                                        voiceController.stopListening()
                                                        audioClipRecorder.stopAndDiscard()
                                                        capturedSpokenText = ""
                                                        livePartialText = ""
                                                        isRecording = false
                                                        audioLevel = 0f
                                                        secondsRemaining = stageBudgetSeconds
                                                        recordingNotice = "Take discarded. Tap Start Spoken Answer to try again."
                                                    },
                                                    modifier = Modifier.testTag("examiner_discard_retry")
                                                ) {
                                                    Text("Discard Take & Restart Timer")
                                                }
                                            } else if (!isRecording) {
                                                TextButton(
                                                    onClick = { showTypedFallback = !showTypedFallback },
                                                    modifier = Modifier.testTag("examiner_toggle_typed_fallback")
                                                ) {
                                                    Icon(Icons.Rounded.Keyboard, contentDescription = null, modifier = Modifier.size(16.dp))
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Text(if (showTypedFallback) "Hide Typed Fallback" else "No Mic? Type Response Instead")
                                                }
                                            }
                                        }

                                        recordingNotice?.let { notice ->
                                            Text(
                                                text = notice,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                        }

                                        AnimatedVisibility(visible = showTypedFallback && !state.isEvaluatingTurn) {
                                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                                OutlinedTextField(
                                                    value = typedAnswer,
                                                    onValueChange = { typedAnswer = it },
                                                    label = { Text("Typed response fallback") },
                                                    placeholder = { Text("Type what you would say to the examiner...") },
                                                    minLines = 3,
                                                    shape = RoundedCornerShape(14.dp),
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .testTag("examiner_typed_input")
                                                )
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                                ) {
                                                    TextButton(
                                                        onClick = {
                                                            typedAnswer = sampleAnswerForStage(state.stage, state.selectedTopic)
                                                        },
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
                                                        modifier = Modifier
                                                            .weight(1f)
                                                            .minimumInteractiveComponentSize()
                                                            .testTag("examiner_submit_typed_button")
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

                        // 5. Real-Time Gemini Audio Telemetry Strip (hidden in Strict Official Exam Mode!)
                        if (!strictExamMode && showLiveTelemetry && state.latestTurnEvaluation != null) {
                            val latest = state.latestTurnEvaluation
                            item {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(20.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                            Text(
                                                text = "REAL-TIME AUDIO EVALUATION (LAST TURN)",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            LiveBandPill("Fluency", latest.fluencyBand, Modifier.weight(1f))
                                            LiveBandPill("Lexical", latest.lexicalBand, Modifier.weight(1f))
                                            LiveBandPill("Grammar", latest.grammarBand, Modifier.weight(1f))
                                            LiveBandPill("Pronunc.", latest.pronunciationBand, Modifier.weight(1f))
                                        }
                                        Text(
                                            text = "Acoustic notes: ${latest.acousticPronunciationNotes}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "Coach cue: ${latest.liveMicroNote}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        item { Spacer(modifier = Modifier.height(20.dp)) }
                    }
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
    strictExamMode: Boolean,
    showLiveTelemetry: Boolean,
    micPermissionGranted: Boolean,
    micPermissionCard: @Composable () -> Unit,
    onSelectAccent: (ExaminerAccent) -> Unit,
    onToggleStrictMode: (Boolean) -> Unit,
    onToggleTelemetry: (Boolean) -> Unit,
    onSelectTopic: (ExaminerTopicPack) -> Unit,
    onSelectPacing: (ExamPacing) -> Unit,
    onStartMock: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                shadowElevation = 6.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(listOf(OxfordTealDeep, OxfordTeal, OxfordTealBright))
                        )
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            shape = CircleShape,
                            color = WarmGold.copy(alpha = 0.22f),
                            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "ON-DEVICE VOICE & ACOUSTIC EVALUATION",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFFFE5B4),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "IELTS Examiner Simulator",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = "Experience a full timed 3-part Speaking mock test powered 100% on-device—live speech capture, vocal pacing, pause ratio, filler detection, and native accent playback.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.88f)
                        )
                    }
                }
            }
        }

        if (!micPermissionGranted) {
            item { micPermissionCard() }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("EXAM TOPIC PACK", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                ExaminerTopicBank.forEach { pack ->
                    val selected = state.selectedTopic.id == pack.id
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onSelectTopic(pack) }
                            .testTag("examiner_topic_${pack.id}"),
                        shape = RoundedCornerShape(18.dp),
                        color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            if (selected) 1.5.dp else 1.dp,
                            if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(pack.theme, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    text = "Cue card: ${pack.part2CueTitle}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (selected) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("EXAMINER ACCENT & TIMING", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    ExaminerAccent.entries.forEach { acc ->
                        FilterChip(
                            selected = accent == acc,
                            onClick = { onSelectAccent(acc) },
                            label = { Text(acc.label) }
                        )
                    }
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    ExamPacing.entries.forEach { pace ->
                        FilterChip(
                            selected = state.pacing == pace,
                            onClick = { onSelectPacing(pace) },
                            label = { Text(pace.label) },
                            modifier = Modifier.testTag("examiner_pacing_${pace.name.lowercase()}")
                        )
                    }
                }
                Text(
                    text = state.pacing.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Strict Official Exam Mode", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "No retakes & scores withheld until Final Band Report",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = strictExamMode,
                                onCheckedChange = onToggleStrictMode,
                                modifier = Modifier.testTag("examiner_strict_mode_switch")
                            )
                        }
                        if (!strictExamMode) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Show Live Audio Telemetry", style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        text = "Display real-time 4-band estimates & acoustic notes after each turn",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Switch(
                                    checked = showLiveTelemetry,
                                    onCheckedChange = onToggleTelemetry,
                                    modifier = Modifier.testTag("examiner_telemetry_switch")
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            Button(
                onClick = onStartMock,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("examiner_begin_mock_button")
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Enter Timed Exam Room", style = MaterialTheme.typography.titleSmall)
            }
        }

        item { Spacer(modifier = Modifier.height(18.dp)) }
    }
}

@Composable
private fun LiveBandPill(label: String, score: Double, modifier: Modifier = Modifier) {
    val color = when {
        score >= 7.0 -> MasteryEmerald
        score >= 6.0 -> OxfordTeal
        else -> CautionAmber
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = color.copy(alpha = 0.12f)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                text = String.format("%.1f", score),
                style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = color,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
