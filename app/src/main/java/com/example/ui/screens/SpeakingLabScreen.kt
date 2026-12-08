package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.data.model.IeltsTrack
import com.example.data.model.SpeakingPrompt
import com.example.data.speaking.IeltsSpeakingCatalog
import com.example.ui.SpeakingLabUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.AnimatedAudioWave
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.AudioPlayPauseIconButton
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.components.RubricCriterionRow
import com.example.ui.components.adaptiveCardTitleColor
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.VoiceCaptureMode
import com.example.util.rememberMicrophonePermissionState
import java.util.Locale
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpeakingLabScreen(
    profile: LearnerProfileEntity,
    state: SpeakingLabUiState,
    onSelectPrompt: (SpeakingPrompt) -> Unit,
    onTranscriptChange: (String) -> Unit,
    onTranscribeAudioClip: (ByteArray, String) -> Unit,
    onSubmitEvaluation: (Int, com.example.data.voice.AcousticMetrics?) -> Unit,
    onNavigateNextActivity: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var inWorkspace by rememberSaveable { mutableStateOf(false) }
    var selectedTrack by rememberSaveable { mutableStateOf(IeltsTrack.ACADEMIC) }
    var selectedPartFilter by rememberSaveable { mutableIntStateOf(0) }
    var searchQuery by rememberSaveable { mutableStateOf("") }

    var accent by remember { mutableStateOf(ExaminerAccent.BRITISH) }
    var isRecording by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var livePartialText by remember { mutableStateOf("") }
    var audioLevel by remember { mutableFloatStateOf(0f) }
    var voiceNotice by remember { mutableStateOf<String?>(null) }
    var autoSpeakFollowUp by remember { mutableStateOf(true) }
    var pendingStartAfterPermission by remember { mutableStateOf(false) }
    var showTypedEditor by remember { mutableStateOf(false) }
    var showAccentSheet by remember { mutableStateOf(false) }

    val latestTranscript by rememberUpdatedState(state.transcript)
    val latestOnTranscriptChange by rememberUpdatedState(onTranscriptChange)

    val ttsSpeaker = remember { TtsSpeaker(context) }
    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
    val audioClipRecorder = remember { AudioClipRecorder(context) }
    val voiceController = remember {
        VoiceCaptureController(
            context = context,
            onPartialText = { partial -> livePartialText = partial },
            onFinalText = { spoken ->
                val base = latestTranscript.trim()
                val merged = if (base.isBlank()) spoken else "$base $spoken"
                latestOnTranscriptChange(merged)
                livePartialText = ""
            },
            onListeningChanged = { active -> isRecording = active },
            onAudioLevelChanged = { level -> audioLevel = level },
            onErrorMessage = { msg -> voiceNotice = msg }
        )
    }

    var captureMode by remember { mutableStateOf(VoiceCaptureMode.CONTINUOUS_STT) }

    fun startVoiceCapture() {
        ttsSpeaker.stop()
        voiceNotice = null
        livePartialText = ""
        if (voiceController.isAvailable()) {
            voiceController.startListening(
                accent = accent,
                continuous = captureMode == VoiceCaptureMode.CONTINUOUS_STT
            )
        } else {
            val result = audioClipRecorder.startRecording()
            if (result.isSuccess) {
                isRecording = true
                voiceNotice = "On-device Speech-to-Text isn't installed; recording local acoustic waveform."
            } else {
                isRecording = false
                showTypedEditor = true
                voiceNotice = "Microphone unavailable right now. You can type your response below."
            }
        }
    }

    fun stopVoiceCapture() {
        if (voiceController.isAvailable()) {
            voiceController.stopListening()
            if (livePartialText.isNotBlank()) {
                val base = latestTranscript.trim()
                val merged = if (base.isBlank()) livePartialText else "$base $livePartialText"
                latestOnTranscriptChange(merged)
                livePartialText = ""
            }
        } else {
            isRecording = false
            audioLevel = 0f
            val clipResult = audioClipRecorder.stopAndReadBytes()
            clipResult.onSuccess { bytes ->
                onTranscribeAudioClip(bytes, accent.locale.toLanguageTag())
            }.onFailure { err ->
                voiceNotice = err.localizedMessage ?: "Recording stopped before speech was captured."
            }
        }
    }

    val micPermission = rememberMicrophonePermissionState { granted ->
        if (granted && pendingStartAfterPermission) {
            pendingStartAfterPermission = false
            startVoiceCapture()
        } else {
            pendingStartAfterPermission = false
            if (!granted) {
                showTypedEditor = true
                voiceNotice = "Microphone permission needed for spoken practice, or type below."
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsSpeaker.shutdown()
            voiceController.stopListening()
            audioClipRecorder.stopAndDiscard()
        }
    }

    LaunchedEffect(isRecording) {
        while (isRecording) {
            delay(1000)
            elapsedSeconds += 1
        }
    }

    LaunchedEffect(isRecording) {
        if (isRecording && !voiceController.isAvailable()) {
            while (isRecording) {
                audioLevel = audioClipRecorder.currentNormalizedAmplitude()
                delay(100)
            }
            audioLevel = 0f
        }
    }

    LaunchedEffect(state.evaluation) {
        val followUp = state.evaluation?.followUpQuestion
        if (autoSpeakFollowUp && !followUp.isNullOrBlank()) {
            ttsSpeaker.speak(followUp, accent, key = "speaking_followup")
        }
    }

    val trackTasks = remember(selectedTrack) { IeltsSpeakingCatalog.tasksForTrack(selectedTrack) }

    if (!inWorkspace) {
        SpeakingTaskLibraryPane(
            selectedTrack = selectedTrack,
            tasks = trackTasks,
            selectedPartFilter = selectedPartFilter,
            searchQuery = searchQuery,
            onSelectTrack = { track ->
                selectedTrack = track
                selectedPartFilter = 0
            },
            onSelectPartFilter = { selectedPartFilter = it },
            onSearchChange = { searchQuery = it },
            onSelectTask = { prompt ->
                if (isRecording) stopVoiceCapture()
                ttsSpeaker.stop()
                elapsedSeconds = 0
                livePartialText = ""
                onSelectPrompt(prompt)
                inWorkspace = true
            },
            onNavigateNextActivity = onNavigateNextActivity,
            onBack = onBack
        )
        return
    }

    fun exitToLibrary() {
        if (isRecording) stopVoiceCapture()
        ttsSpeaker.stop()
        inWorkspace = false
    }

    BackHandler { exitToLibrary() }

    val activeTrackList = remember(selectedTrack, state.selectedPrompt.id) {
        if (IeltsSpeakingCatalog.generalTasks.any { it.id == state.selectedPrompt.id }) {
            IeltsSpeakingCatalog.generalTasks
        } else if (IeltsSpeakingCatalog.academicTasks.any { it.id == state.selectedPrompt.id }) {
            IeltsSpeakingCatalog.academicTasks
        } else {
            trackTasks
        }
    }
    val activeTrack = if (activeTrackList === IeltsSpeakingCatalog.generalTasks) {
        IeltsTrack.GENERAL_TRAINING
    } else {
        IeltsTrack.ACADEMIC
    }
    val activeIndex = activeTrackList.indexOfFirst { it.id == state.selectedPrompt.id }
    val prevPrompt = if (activeIndex > 0) activeTrackList[activeIndex - 1] else null
    val nextPrompt = if (activeIndex in 0 until activeTrackList.lastIndex) activeTrackList[activeIndex + 1] else null
    val trackPrefix = if (activeTrack == IeltsTrack.ACADEMIC) "AC" else "GT"
    val taskPositionLabel = if (activeIndex >= 0) {
        String.format(Locale.US, "%s %02d / %d", trackPrefix, activeIndex + 1, activeTrackList.size)
    } else {
        "Part ${state.selectedPrompt.part}"
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Subpage Header
            item {
                AtelierSubpageHeader(
                    title = "Speaking Lab",
                    subtitle = "${activeTrack.displayName} · Part ${state.selectedPrompt.part} · ${state.selectedPrompt.topic}",
                    onBack = { exitToLibrary() },
                    backTestTag = "speaking_back_button",
                    trailingContent = {
                        TextButton(
                            onClick = { onNavigateNextActivity("examiner_simulator") },
                            modifier = Modifier.testTag("speaking_launch_examiner_sim")
                        ) {
                            Text("Mock", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                )
            }

            // 2. Hero Studio Banner matching Mockup 05
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = OxfordTealDeep,
                    shadowElevation = 5.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_speaking_studio),
                            contentDescription = stringResource(R.string.cd_speaking_banner),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            OxfordTealDeep.copy(alpha = 0.85f),
                                            OxfordTealDeep.copy(alpha = 0.35f),
                                            Color.Transparent
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            AtelierTagPill(
                                text = "TIMED SPEAKING",
                                isGold = true,
                                onDarkSurface = true
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "Speak beyond the exam.",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = "Build clarity, pace and confidence.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE3ECE9)
                                )
                            }
                        }
                    }
                }
            }

            // 3. Frosted Active Task Navigator (Previous / 60 Tasks / Next)
            item {
                FrostedGlassSurface(
                    shape = RoundedCornerShape(20.dp),
                    blurRadius = 14.dp,
                    elevation = 3.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                prevPrompt?.let {
                                    if (isRecording) stopVoiceCapture()
                                    ttsSpeaker.stop()
                                    elapsedSeconds = 0
                                    livePartialText = ""
                                    onSelectPrompt(it)
                                }
                            },
                            enabled = prevPrompt != null,
                            modifier = Modifier.testTag("speaking_prev_task")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Previous speaking task"
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { exitToLibrary() }
                                .minimumInteractiveComponentSize()
                                .testTag("speaking_open_library_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.GridView,
                                    contentDescription = "All 60 speaking tasks",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "$taskPositionLabel · All 60 Tasks",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = adaptiveCardTitleColor()
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                nextPrompt?.let {
                                    if (isRecording) stopVoiceCapture()
                                    ttsSpeaker.stop()
                                    elapsedSeconds = 0
                                    livePartialText = ""
                                    onSelectPrompt(it)
                                }
                            },
                            enabled = nextPrompt != null,
                            modifier = Modifier.testTag("speaking_next_task")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Next speaking task"
                            )
                        }
                    }
                }
            }

            if (!micPermission.isGranted) {
                item { MicPermissionStatusCard(permissionState = micPermission) }
            }

            // 4. PART X OFFICIAL CUE CARD
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialSectionHeader(title = "PART ${state.selectedPrompt.part} OFFICIAL CUE CARD")

                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = state.selectedPrompt.promptText,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium,
                                        lineHeight = 24.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                val cueAudioKey = "speaking_cue_${state.selectedPrompt.id}"
                                val spokenCue = "${state.selectedPrompt.promptText} You should explain: ${state.selectedPrompt.bulletPoints.joinToString(", ")}."
                                AudioPlayPauseIconButton(
                                    isPlaying = playbackSnap.isPlayingKey(cueAudioKey),
                                    isPaused = playbackSnap.isPausedKey(cueAudioKey),
                                    onClick = {
                                        ttsSpeaker.togglePlayPause(
                                            key = cueAudioKey,
                                            text = spokenCue,
                                            accent = accent
                                        )
                                    },
                                    testTagValue = "speaking_play_prompt"
                                )
                            }

                            if (state.selectedPrompt.bulletPoints.isNotEmpty()) {
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = "You should say:",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    state.selectedPrompt.bulletPoints.forEach { bullet ->
                                        Text(
                                            text = "• $bullet",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }

                            val timingTag = when (state.selectedPrompt.part) {
                                2 -> "${state.selectedPrompt.prepSeconds}S PREP + ${state.selectedPrompt.speakSeconds / 60}M"
                                3 -> "${state.selectedPrompt.speakSeconds}S DISCUSSION"
                                else -> "${state.selectedPrompt.speakSeconds}S INTERVIEW"
                            }
                            AtelierTagPill(
                                text = timingTag,
                                isGold = true
                            )
                        }
                    }
                }
            }

            // 5. TIMED SPEAKING Midnight Forest Timer Card + Gold Record Button
            item {
                val targetSecs = state.selectedPrompt.speakSeconds.coerceAtLeast(45)
                val displaySecs = if (isRecording || elapsedSeconds > 0) elapsedSeconds else targetSecs
                val mins = displaySecs / 60
                val secs = displaySecs % 60

                AtelierDarkHeroCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "TIMED SPEAKING",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 1.sp,
                                        fontSize = 10.sp
                                    ),
                                    color = Color(0xFFB5C8C4)
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Text(
                                        text = String.format("%02d:%02d", mins, secs),
                                        style = MaterialTheme.typography.displayMedium.copy(
                                            fontFamily = FrauncesFontFamily,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 40.sp
                                        ),
                                        color = if (isRecording) WarmGold else Color(0xFFFAF7ED)
                                    )
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = if (state.selectedPrompt.part == 2) "Long turn" else "Direct turn",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color(0xFFFAF7ED)
                                        )
                                        Text(
                                            text = if (isRecording) "Recording live..." else "Speak for at least 60s",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFFB5C8C4)
                                        )
                                    }
                                }
                            }

                            // Circular Gold Record / Stop Button
                            Surface(
                                shape = CircleShape,
                                color = if (isRecording) TerracottaAccent else WarmGold,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .clickable(enabled = !state.isTranscribingAudio && !state.isEvaluating) {
                                        if (isRecording) {
                                            stopVoiceCapture()
                                        } else if (micPermission.isGranted) {
                                            startVoiceCapture()
                                        } else if (micPermission.wasDeniedPermanently) {
                                            micPermission.openAppSettings()
                                        } else {
                                            pendingStartAfterPermission = true
                                            micPermission.requestPermission()
                                        }
                                    }
                                    .testTag("speaking_record_button")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    if (isRecording) {
                                        Icon(
                                            imageVector = Icons.Rounded.Stop,
                                            contentDescription = "Stop recording",
                                            tint = Color.White,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    } else {
                                        Surface(
                                            shape = CircleShape,
                                            color = OxfordTealDeep,
                                            modifier = Modifier.size(16.dp)
                                        ) {}
                                    }
                                }
                            }
                        }

                        AnimatedVisibility(visible = isRecording || state.isTranscribingAudio) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                AnimatedAudioWave(
                                    isActive = isRecording,
                                    audioLevel = audioLevel,
                                    barColor = WarmGold
                                )
                                LiveSpeechCaptionPill(
                                    statusLabel = if (state.isTranscribingAudio) {
                                        "Transcribing on-device capture..."
                                    } else {
                                        "Listening (${accent.label})..."
                                    },
                                    partialText = livePartialText,
                                    isTranscribing = state.isTranscribingAudio
                                )
                            }
                        }
                    }
                }
            }

            // 6. Primary Emerald CTA & No-Mic Text Fallback
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            if (state.transcript.trim().length >= 12) {
                                if (isRecording) stopVoiceCapture()
                                val duration = elapsedSeconds.coerceAtLeast(25)
                                val snapshot = if (elapsedSeconds > 0 && voiceController.isAvailable()) {
                                    voiceController.buildAcousticSnapshot(duration)
                                } else null
                                onSubmitEvaluation(duration, snapshot)
                            } else if (isRecording) {
                                stopVoiceCapture()
                            } else if (micPermission.isGranted) {
                                startVoiceCapture()
                            } else if (micPermission.wasDeniedPermanently) {
                                micPermission.openAppSettings()
                            } else {
                                pendingStartAfterPermission = true
                                micPermission.requestPermission()
                            }
                        },
                        enabled = !state.isEvaluating && !state.isTranscribingAudio,
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("speaking_evaluate_button")
                    ) {
                        if (state.isEvaluating) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Analyzing Fluency & Grammar...")
                        } else {
                            Text(
                                text = when {
                                    state.transcript.trim().length >= 12 -> "Analyze Speaking Performance"
                                    isRecording -> "Stop Recording"
                                    else -> "Start Spoken Answer"
                                },
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                    }

                    TextButton(
                        onClick = { showTypedEditor = !showTypedEditor }
                    ) {
                        Text(
                            text = if (showTypedEditor) "Hide Written Transcript" else "No Mic? Type Response Instead",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    AnimatedVisibility(visible = showTypedEditor || state.transcript.isNotBlank() || voiceNotice != null) {
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                if (voiceNotice != null) {
                                    Text(
                                        text = voiceNotice!!,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                OutlinedTextField(
                                    value = state.transcript,
                                    onValueChange = onTranscriptChange,
                                    label = { Text("Spoken transcript (voice or typed)") },
                                    placeholder = { Text("Speak or type your response here...") },
                                    trailingIcon = if (state.transcript.isNotBlank() && !isRecording) {
                                        {
                                            IconButton(
                                                onClick = {
                                                    onTranscriptChange("")
                                                    elapsedSeconds = 0
                                                },
                                                modifier = Modifier.testTag("speaking_clear_transcript")
                                            ) {
                                                Icon(Icons.Rounded.Clear, contentDescription = "Clear transcript")
                                            }
                                        }
                                    } else null,
                                    minLines = 3,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("speaking_transcript_input")
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            onTranscriptChange(
                                                "Last year I went on a memorable train journey through the mountains with my cousin. It was rewarding because our train stopped near a misty valley and we met local hikers who shared warm tea."
                                            )
                                            elapsedSeconds = 84
                                        },
                                        shape = CircleShape,
                                        modifier = Modifier.testTag("speaking_load_sample_transcript")
                                    ) {
                                        Text("Load Sample")
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "Auto-speak",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Switch(
                                            checked = autoSpeakFollowUp,
                                            onCheckedChange = { autoSpeakFollowUp = it },
                                            modifier = Modifier.testTag("speaking_autospeak_switch")
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (state.errorMessage != null) {
                        AiErrorBanner(message = state.errorMessage)
                    }

                    // Accent & Capture footer link
                    Text(
                        text = "Accent and timing · ${accent.label} · ${captureMode.label}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { showAccentSheet = !showAccentSheet }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    )

                    AnimatedVisibility(visible = showAccentSheet) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                ExaminerAccent.entries.forEach { acc ->
                                    FilterChip(
                                        selected = accent == acc,
                                        onClick = { accent = acc },
                                        label = { Text(acc.label) }
                                    )
                                }
                            }
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                VoiceCaptureMode.entries.forEach { mode ->
                                    FilterChip(
                                        selected = captureMode == mode,
                                        onClick = { captureMode = mode },
                                        label = { Text(mode.label) },
                                        modifier = Modifier.testTag("speaking_mode_${mode.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 7. Evaluation Breakdown Card
            state.evaluation?.let { eval ->
                item {
                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    AtelierTagPill(text = "ILLUSTRATIVE AI ESTIMATE")
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = String.format("Band %.1f", eval.overallBand),
                                        style = MaterialTheme.typography.displaySmall.copy(
                                            fontFamily = FrauncesFontFamily,
                                            fontWeight = FontWeight.Medium
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text("Target: ${String.format("%.1f", profile.targetSpeakingBand)}", style = MaterialTheme.typography.titleSmall)
                                    Text("Not an official score", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }

                            RubricCriterionRow("Fluency & coherence", eval.fluencyCoherence)
                            RubricCriterionRow("Lexical resource", eval.lexicalResource)
                            RubricCriterionRow("Grammatical range & accuracy", eval.grammaticalRange)
                            RubricCriterionRow("Pronunciation & intelligibility", eval.pronunciation)

                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("Priority focus", style = MaterialTheme.typography.titleSmall)
                                    Text(eval.mainImprovementArea, style = MaterialTheme.typography.bodyMedium)
                                    eval.detectedIssues.forEach { issue ->
                                        Text("• $issue", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Follow-Up Question", style = MaterialTheme.typography.labelMedium)
                                        Text(eval.followUpQuestion, style = MaterialTheme.typography.bodyMedium)
                                    }
                                    val followUpKey = "speaking_followup"
                                    AudioPlayPauseIconButton(
                                        isPlaying = playbackSnap.isPlayingKey(followUpKey),
                                        isPaused = playbackSnap.isPausedKey(followUpKey),
                                        onClick = {
                                            ttsSpeaker.togglePlayPause(
                                                key = followUpKey,
                                                text = eval.followUpQuestion,
                                                accent = accent
                                            )
                                        },
                                        testTagValue = "speaking_play_followup"
                                    )
                                }
                            }

                            Button(
                                onClick = { onNavigateNextActivity(eval.recommendedNextRoute) },
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("speaking_next_activity_cta")
                            ) {
                                Text("Next: ${eval.recommendedNextTitle} · ${eval.recommendedNextDuration}")
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
