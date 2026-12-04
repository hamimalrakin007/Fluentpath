package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.runtime.rememberUpdatedState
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.data.model.SpeakingPrompt
import com.example.data.model.SpeakingPromptBank
import com.example.data.model.TeachingMode
import com.example.ui.SpeakingLabUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.AnimatedAudioWave
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.components.RubricCriterionRow
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.OxfordTealDark
import com.example.ui.theme.TerracottaAccent
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.VoiceCaptureMode
import com.example.util.rememberMicrophonePermissionState
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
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
    var accent by remember { mutableStateOf(ExaminerAccent.BRITISH) }
    var isRecording by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var livePartialText by remember { mutableStateOf("") }
    var audioLevel by remember { mutableFloatStateOf(0f) }
    var voiceNotice by remember { mutableStateOf<String?>(null) }
    var autoSpeakFollowUp by remember { mutableStateOf(true) }
    var pendingStartAfterPermission by remember { mutableStateOf(false) }

    val latestTranscript by rememberUpdatedState(state.transcript)
    val latestOnTranscriptChange by rememberUpdatedState(onTranscriptChange)

    val ttsSpeaker = remember { TtsSpeaker(context) }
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

    var captureMode by remember {
        mutableStateOf(VoiceCaptureMode.CONTINUOUS_STT)
    }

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
                voiceNotice = "On-device Speech-to-Text service isn't installed; recording local acoustic waveform."
            } else {
                isRecording = false
                voiceNotice = "Could not start microphone: ${result.exceptionOrNull()?.localizedMessage ?: "hardware unavailable"}. You can type below."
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
                voiceNotice = "Microphone permission is needed for spoken practice. You can enable it above or type below."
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

    // Poll local PCM recorder amplitude when fallback AudioRecord is active
    LaunchedEffect(isRecording) {
        if (isRecording && !voiceController.isAvailable()) {
            while (isRecording) {
                audioLevel = audioClipRecorder.currentNormalizedAmplitude()
                delay(100)
            }
            audioLevel = 0f
        }
    }

    // Auto-speak examiner follow-up question when a fresh Gemini evaluation arrives
    LaunchedEffect(state.evaluation) {
        val followUp = state.evaluation?.followUpQuestion
        if (autoSpeakFollowUp && !followUp.isNullOrBlank()) {
            ttsSpeaker.speak(followUp, accent)
        }
    }

    val currentMode = TeachingMode.fromName(profile.teachingMode)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.lab_speaking_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("speaking_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                },
                actions = {
                    TextButton(
                        onClick = { onNavigateNextActivity("examiner_simulator") },
                        modifier = Modifier.testTag("speaking_launch_examiner_sim")
                    ) {
                        Text("Mock Exam")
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
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Studio Header Banner
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(126.dp)
                            .clip(RoundedCornerShape(22.dp))
                    ) {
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
                                        listOf(OxfordTealDark.copy(alpha = 0.88f), Color.Transparent)
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(18.dp)
                        ) {
                            Text(
                                text = "IELTS SPEAKING · ${currentMode.displayName.uppercase()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFF3D5B5)
                            )
                            Text(
                                text = "AI Speaking Examiner",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White
                            )
                            Text(
                                text = "Self-sufficient on-device voice & IELTS rubric analysis",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }

                // Microphone permission banner when not yet granted
                if (!micPermission.isGranted) {
                    item {
                        MicPermissionStatusCard(permissionState = micPermission)
                    }
                }

                // Part 1 / Part 2 / Part 3 Selector + Accent Picker + Capture Mode
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            SpeakingPromptBank.forEach { prompt ->
                                FilterChip(
                                    selected = state.selectedPrompt.id == prompt.id,
                                    onClick = {
                                        if (isRecording) stopVoiceCapture()
                                        elapsedSeconds = 0
                                        livePartialText = ""
                                        onSelectPrompt(prompt)
                                    },
                                    label = { Text("Part ${prompt.part} · ${prompt.topic}") },
                                    modifier = Modifier.testTag("speaking_part_${prompt.part}")
                                )
                            }
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            ExaminerAccent.entries.forEach { acc ->
                                FilterChip(
                                    selected = accent == acc,
                                    onClick = { accent = acc },
                                    label = { Text(acc.label) }
                                )
                            }
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            VoiceCaptureMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = captureMode == mode,
                                    enabled = !isRecording && !state.isTranscribingAudio,
                                    onClick = {
                                        captureMode = mode
                                        voiceNotice = null
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = if (mode == VoiceCaptureMode.LIVE_STT) Icons.Rounded.GraphicEq else Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    label = { Text(mode.label) },
                                    modifier = Modifier.testTag("speaking_mode_${mode.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                // Cue Card
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "PART ${state.selectedPrompt.part} CUE CARD",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                OutlinedButton(
                                    onClick = {
                                        val spokenCue = "${state.selectedPrompt.promptText} You should explain: ${state.selectedPrompt.bulletPoints.joinToString(", ")}."
                                        ttsSpeaker.speak(spokenCue, accent)
                                    },
                                    shape = CircleShape,
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                    modifier = Modifier.testTag("speaking_play_prompt")
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = stringResource(R.string.cd_play_audio),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Hear Examiner", style = MaterialTheme.typography.labelMedium)
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = state.selectedPrompt.promptText,
                                style = MaterialTheme.typography.headlineSmall
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            state.selectedPrompt.bulletPoints.forEach { bullet ->
                                Text(
                                    text = "• $bullet",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }
                        }
                    }
                }

                // Live Recording Deck & Transcript Input
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(
                            if (isRecording) 1.5.dp else 1.dp,
                            if (isRecording) TerracottaAccent else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            val mins = elapsedSeconds / 60
                            val secs = elapsedSeconds % 60
                            Text(
                                text = String.format("%02d:%02d", mins, secs),
                                style = MaterialTheme.typography.displayMedium.copy(fontFamily = JetBrainsMonoFamily),
                                color = if (isRecording) TerracottaAccent else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = captureMode.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            AnimatedAudioWave(
                                isActive = isRecording,
                                audioLevel = audioLevel,
                                barColor = if (isRecording) TerracottaAccent else MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = {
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
                                    },
                                    enabled = !state.isTranscribingAudio && !state.isEvaluating,
                                    colors = if (isRecording) {
                                        ButtonDefaults.buttonColors(containerColor = TerracottaAccent)
                                    } else {
                                        ButtonDefaults.buttonColors()
                                    },
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("speaking_record_button")
                                ) {
                                    Icon(
                                        imageVector = if (isRecording) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                        contentDescription = stringResource(R.string.cd_mic_record)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        when {
                                            isRecording && captureMode == VoiceCaptureMode.CONTINUOUS_STT -> "Stop Dictation"
                                            isRecording -> "Stop Mic"
                                            else -> "Speak Answer"
                                        }
                                    )
                                }
                                OutlinedButton(
                                    onClick = {
                                        onTranscriptChange(
                                            "Last year I go on a very memorable train journey through the mountains with my cousin. Like, actually it was very good because our train stopped near a misty valley and we met local hikers who shared warm tea with us."
                                        )
                                        elapsedSeconds = 84
                                    },
                                    enabled = !isRecording && !state.isTranscribingAudio,
                                    shape = CircleShape,
                                    modifier = Modifier.testTag("speaking_load_sample_transcript")
                                ) {
                                    Text("Sample")
                                }
                            }

                            AnimatedVisibility(visible = isRecording || state.isTranscribingAudio) {
                                Column {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    LiveSpeechCaptionPill(
                                        statusLabel = when {
                                            state.isTranscribingAudio -> "Processing on-device voice capture..."
                                            captureMode == VoiceCaptureMode.CONTINUOUS_STT -> "Continuous on-device dictation (${accent.label}) — tap Stop when finished"
                                            else -> "Listening live on-device (${accent.label})..."
                                        },
                                        partialText = livePartialText,
                                        isTranscribing = state.isTranscribingAudio
                                    )
                                }
                            }

                            if (voiceNotice != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = voiceNotice!!,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            OutlinedTextField(
                                value = state.transcript,
                                onValueChange = onTranscriptChange,
                                label = { Text("Spoken transcript (voice or typed)") },
                                placeholder = { Text("Tap Speak Answer or type your response here...") },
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
                                minLines = 4,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("speaking_transcript_input")
                            )

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Auto-speak examiner follow-up",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Switch(
                                    checked = autoSpeakFollowUp,
                                    onCheckedChange = { autoSpeakFollowUp = it },
                                    modifier = Modifier.testTag("speaking_autospeak_switch")
                                )
                            }

                            if (state.errorMessage != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                AiErrorBanner(message = state.errorMessage)
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = {
                                    if (isRecording) stopVoiceCapture()
                                    val duration = elapsedSeconds.coerceAtLeast(25)
                                    val snapshot = if (elapsedSeconds > 0 && voiceController.isAvailable()) {
                                        voiceController.buildAcousticSnapshot(duration)
                                    } else {
                                        null
                                    }
                                    onSubmitEvaluation(duration, snapshot)
                                },
                                enabled = !state.isEvaluating && !state.isTranscribingAudio,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("speaking_evaluate_button")
                            ) {
                                if (state.isEvaluating) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text("Analyzing Fluency & Grammar...")
                                } else {
                                    Text("Analyze Speaking Performance")
                                }
                            }
                        }
                    }
                }

                // Evaluation Feedback Card
                state.evaluation?.let { eval ->
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "ILLUSTRATIVE AI ESTIMATE",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                        Text(
                                            text = String.format("Band %.1f", eval.overallBand),
                                            style = MaterialTheme.typography.displayMedium.copy(fontFamily = JetBrainsMonoFamily),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = "Target: ${String.format("%.1f", profile.targetSpeakingBand)}",
                                            style = MaterialTheme.typography.titleSmall
                                        )
                                        Text(
                                            text = "Not an official score",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                RubricCriterionRow("Fluency & coherence", eval.fluencyCoherence)
                                RubricCriterionRow("Lexical resource", eval.lexicalResource)
                                RubricCriterionRow("Grammatical range & accuracy", eval.grammaticalRange)
                                RubricCriterionRow("Pronunciation & intelligibility", eval.pronunciation)

                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainer
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text("Your main improvement area", style = MaterialTheme.typography.titleSmall)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(eval.mainImprovementArea, style = MaterialTheme.typography.bodyMedium)
                                        Spacer(modifier = Modifier.height(8.dp))
                                        eval.detectedIssues.forEach { issue ->
                                            Text(
                                                text = "• $issue",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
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
                                            Text("Natural Follow-Up Question", style = MaterialTheme.typography.labelMedium)
                                            Text(eval.followUpQuestion, style = MaterialTheme.typography.bodyMedium)
                                        }
                                        TextButton(
                                            onClick = { ttsSpeaker.speak(eval.followUpQuestion, accent) },
                                            modifier = Modifier.testTag("speaking_play_followup")
                                        ) {
                                            Icon(
                                                Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = stringResource(R.string.cd_play_audio),
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }

                                Button(
                                    onClick = { onNavigateNextActivity(eval.recommendedNextRoute) },
                                    shape = RoundedCornerShape(14.dp),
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

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}
