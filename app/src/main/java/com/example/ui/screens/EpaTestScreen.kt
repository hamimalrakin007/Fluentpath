package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.epa.EpaMcqQuestion
import com.example.data.epa.EpaStage
import com.example.data.voice.AcousticMetrics
import com.example.data.voice.OnDeviceVoiceAnalyzer
import com.example.ui.EpaPlacementUiState
import com.example.ui.components.AnimatedAudioWave
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmGoldSoft
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState
import kotlinx.coroutines.delay

@Composable
fun EpaTestScreen(
    state: EpaPlacementUiState,
    onStartNewTest: () -> Unit,
    onAdvanceStage: (EpaStage) -> Unit,
    onCompleteAssessment: (
        grammarAnswers: Map<Int, Int>,
        readingAnswers: Map<Int, Int>,
        listeningAnswers: Map<Int, Int>,
        writingResponse: String,
        speakingTranscript: String,
        speakingDurationSeconds: Int,
        speakingAcoustic: AcousticMetrics?,
        hasAudioRecording: Boolean
    ) -> Unit,
    onApplyResultToProfile: () -> Unit,
    onResetToLobby: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val testSet = state.activeTestSet
    val listState = rememberLazyListState()

    val grammarAnswers = remember(testSet.id) { mutableStateMapOf<Int, Int>() }
    val readingAnswers = remember(testSet.id) { mutableStateMapOf<Int, Int>() }
    val listeningAnswers = remember(testSet.id) { mutableStateMapOf<Int, Int>() }
    var writingText by remember(testSet.id) { mutableStateOf("") }

    var listeningPlaysUsed by remember(testSet.id) { mutableIntStateOf(0) }
    var speakingTranscript by remember(testSet.id) { mutableStateOf("") }
    var speakingPartial by remember(testSet.id) { mutableStateOf("") }
    var speakingElapsedSec by remember(testSet.id) { mutableIntStateOf(0) }
    var isRecordingSpeaking by remember(testSet.id) { mutableStateOf(false) }
    var speakingAudioLevel by remember(testSet.id) { mutableFloatStateOf(0f) }
    var speakingAcoustic by remember(testSet.id) { mutableStateOf<AcousticMetrics?>(null) }
    var hasAudioRecording by remember(testSet.id) { mutableStateOf(false) }
    var speakingStatusMsg by remember(testSet.id) { mutableStateOf<String?>(null) }
    var usingRawAudioFallback by remember(testSet.id) { mutableStateOf(false) }

    var showExitDialog by remember { mutableStateOf(false) }
    var sectionRemainingSec by remember(state.stage, testSet.id) {
        mutableIntStateOf(state.stage.durationSeconds)
    }

    val ttsSpeaker = remember(context) { TtsSpeaker(context) }
    val playbackSnapshot by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
    val audioClipRecorder = remember(context) { AudioClipRecorder(context) }
    val voiceController = remember(context) {
        VoiceCaptureController(
            context = context,
            onPartialText = { speakingPartial = it },
            onFinalText = { chunk ->
                if (chunk.isNotBlank()) {
                    speakingTranscript = if (speakingTranscript.isBlank()) chunk else "$speakingTranscript $chunk"
                }
            },
            onListeningChanged = { listening ->
                if (!usingRawAudioFallback) isRecordingSpeaking = listening
            },
            onAudioLevelChanged = { level ->
                if (!usingRawAudioFallback) speakingAudioLevel = level
            },
            onErrorMessage = { msg -> speakingStatusMsg = msg }
        )
    }
    val micPermission = rememberMicrophonePermissionState()

    fun stopSpeakingCapture() {
        if (!isRecordingSpeaking) return
        isRecordingSpeaking = false
        speakingAudioLevel = 0f
        speakingPartial = ""
        val capturedSec = speakingElapsedSec.coerceAtLeast(1)
        if (usingRawAudioFallback) {
            usingRawAudioFallback = false
            val wavRes = audioClipRecorder.stopAndReadBytes()
            wavRes.onSuccess { wavBytes ->
                hasAudioRecording = true
                speakingAcoustic = OnDeviceVoiceAnalyzer.analyzeWavPcm(wavBytes, capturedSec)
            }
        } else {
            voiceController.stopListening()
            hasAudioRecording = true
            speakingAcoustic = voiceController.buildAcousticSnapshot(capturedSec)
        }
    }

    fun submitFullAssessment() {
        ttsSpeaker.stop()
        stopSpeakingCapture()
        onCompleteAssessment(
            grammarAnswers.toMap(),
            readingAnswers.toMap(),
            listeningAnswers.toMap(),
            writingText,
            speakingTranscript,
            speakingElapsedSec,
            speakingAcoustic,
            hasAudioRecording
        )
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsSpeaker.shutdown()
            voiceController.stopListening()
            audioClipRecorder.stopAndDiscard()
        }
    }

    // Scroll to top when changing EPA stage & stop audio when leaving Listening/Speaking
    LaunchedEffect(state.stage) {
        listState.scrollToItem(0)
        if (state.stage != EpaStage.PART_C_LISTENING) ttsSpeaker.stop()
        if (state.stage != EpaStage.PART_E_SPEAKING) stopSpeakingCapture()
    }

    // Active section countdown timer (auto-advances cleanly when time expires)
    val isTimedStage = state.stage.stepIndex in 1..5
    LaunchedEffect(state.stage, testSet.id) {
        if (!isTimedStage) return@LaunchedEffect
        var remaining = state.stage.durationSeconds
        sectionRemainingSec = remaining
        while (remaining > 0) {
            delay(1000L)
            remaining -= 1
            sectionRemainingSec = remaining
        }
        when (state.stage) {
            EpaStage.PART_A_GRAMMAR -> onAdvanceStage(EpaStage.PART_B_READING)
            EpaStage.PART_B_READING -> onAdvanceStage(EpaStage.PART_C_LISTENING)
            EpaStage.PART_C_LISTENING -> onAdvanceStage(EpaStage.PART_D_WRITING)
            EpaStage.PART_D_WRITING -> onAdvanceStage(EpaStage.PART_E_SPEAKING)
            EpaStage.PART_E_SPEAKING -> submitFullAssessment()
            else -> Unit
        }
    }

    // Speaking recording elapsed timer + amplitude polling for raw PCM fallback
    LaunchedEffect(isRecordingSpeaking) {
        if (!isRecordingSpeaking) return@LaunchedEffect
        while (isRecordingSpeaking && speakingElapsedSec < 60) {
            repeat(5) {
                delay(200L)
                if (usingRawAudioFallback && isRecordingSpeaking) {
                    speakingAudioLevel = audioClipRecorder.currentNormalizedAmplitude()
                }
            }
            if (isRecordingSpeaking) {
                speakingElapsedSec += 1
            }
        }
        if (isRecordingSpeaking && speakingElapsedSec >= 60) {
            stopSpeakingCapture()
        }
    }

    BackHandler(enabled = isTimedStage) {
        showExitDialog = true
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text("Exit Placement Test?", fontFamily = FrauncesFontFamily) },
            text = { Text("Your current timed assessment progress will not be saved.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExitDialog = false
                        ttsSpeaker.stop()
                        stopSpeakingCapture()
                        onResetToLobby()
                    },
                    modifier = Modifier.testTag("epa_confirm_exit_btn")
                ) { Text("Exit Test") }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) { Text("Continue Test") }
            }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (state.stage) {
                EpaStage.LOBBY -> {
                    item {
                        AtelierSubpageHeader(
                            title = "Placement Test",
                            subtitle = "15-minute CEFR assessment (A1–C1)",
                            onBack = onBack,
                            backTestTag = "epa_lobby_back_btn"
                        )
                    }
                    item {
                        EpaLobbyContent(
                            completedSetCount = state.completedSetCount,
                            onStart = onStartNewTest
                        )
                    }
                }

                EpaStage.RESULT -> {
                    val report = state.resultReport
                    if (report != null) {
                        item {
                            AtelierSubpageHeader(
                                title = "Proficiency Report",
                                subtitle = "Set ${report.setNumber} · ${report.setTheme}",
                                onBack = onBack,
                                backTestTag = "epa_result_back_btn"
                            )
                        }
                        item {
                            EpaResultContent(
                                report = report,
                                onApplyToProfile = onApplyResultToProfile,
                                onTakeNewTestSet = onStartNewTest,
                                onDone = onBack
                            )
                        }
                    }
                }

                EpaStage.PART_A_GRAMMAR -> {
                    item {
                        EpaTimedHeader(
                            stage = state.stage,
                            setNumber = testSet.setNumber,
                            remainingSeconds = sectionRemainingSec,
                            onExitClick = { showExitDialog = true }
                        )
                    }
                    item {
                        EpaPartIntroBanner(
                            badge = "10 QUESTIONS · 20 MARKS · 3 MIN",
                            headline = "Grammar & Vocabulary",
                            instruction = "Choose the single best option (A–D) to complete each sentence."
                        )
                    }
                    items(testSet.grammarQuestions, key = { "g_${testSet.id}_${it.number}" }) { q ->
                        EpaMcqCard(
                            question = q,
                            selectedIndex = grammarAnswers[q.number],
                            onSelect = { grammarAnswers[q.number] = it }
                        )
                    }
                    item {
                        EpaSectionNextButton(
                            label = "Continue to Part B: Reading →",
                            answeredNote = "${grammarAnswers.size}/${testSet.grammarQuestions.size} answered",
                            testTag = "epa_next_part_b",
                            onClick = { onAdvanceStage(EpaStage.PART_B_READING) }
                        )
                    }
                }

                EpaStage.PART_B_READING -> {
                    item {
                        EpaTimedHeader(
                            stage = state.stage,
                            setNumber = testSet.setNumber,
                            remainingSeconds = sectionRemainingSec,
                            onExitClick = { showExitDialog = true }
                        )
                    }
                    item {
                        EpaPartIntroBanner(
                            badge = "5 QUESTIONS · 15 MARKS · 3 MIN",
                            headline = "Reading Comprehension",
                            instruction = "Read the passage carefully, then answer Questions 11–15."
                        )
                    }
                    item {
                        AtelierCard(cornerRadius = 24.dp) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = testSet.reading.title,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                testSet.reading.paragraphs.forEach { para ->
                                    Text(
                                        text = para,
                                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                    items(testSet.reading.questions, key = { "r_${testSet.id}_${it.number}" }) { q ->
                        EpaMcqCard(
                            question = q,
                            selectedIndex = readingAnswers[q.number],
                            onSelect = { readingAnswers[q.number] = it }
                        )
                    }
                    item {
                        EpaSectionNextButton(
                            label = "Continue to Part C: Listening →",
                            answeredNote = "${readingAnswers.size}/${testSet.reading.questions.size} answered",
                            testTag = "epa_next_part_c",
                            onClick = { onAdvanceStage(EpaStage.PART_C_LISTENING) }
                        )
                    }
                }

                EpaStage.PART_C_LISTENING -> {
                    val audioKey = "epa_listen_${testSet.id}"
                    val isPlaying = playbackSnapshot.isPlayingKey(audioKey)
                    val isPaused = playbackSnapshot.isPausedKey(audioKey)
                    val playsLeft = (2 - listeningPlaysUsed).coerceAtLeast(0)
                    val canTriggerPlay = isPlaying || isPaused || playsLeft > 0

                    item {
                        EpaTimedHeader(
                            stage = state.stage,
                            setNumber = testSet.setNumber,
                            remainingSeconds = sectionRemainingSec,
                            onExitClick = { showExitDialog = true }
                        )
                    }
                    item {
                        AtelierDarkHeroCard(cornerRadius = 24.dp) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    AtelierTagPill(
                                        text = "AUDIO ONLY · NO SCRIPT",
                                        isGold = true,
                                        onDarkSurface = true
                                    )
                                    AtelierTagPill(
                                        text = "PLAYS LEFT: $playsLeft/2",
                                        isGold = false,
                                        onDarkSurface = true
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Headphones,
                                        contentDescription = null,
                                        tint = WarmGoldSoft,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = testSet.listening.title,
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontFamily = FrauncesFontFamily,
                                                fontWeight = FontWeight.SemiBold
                                            ),
                                            color = Color(0xFFFAF7ED)
                                        )
                                        Text(
                                            text = "You may play this recording up to twice. Listen closely for details.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFFD0DFDC)
                                        )
                                    }
                                }
                                AnimatedAudioWave(
                                    isActive = isPlaying,
                                    audioLevel = if (isPlaying) 0.72f else 0f,
                                    barColor = WarmGoldSoft
                                )
                                LinearProgressIndicator(
                                    progress = { if (isPlaying || isPaused) playbackSnapshot.progress else 0f },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(5.dp)
                                        .clip(CircleShape),
                                    color = WarmGold,
                                    trackColor = Color.White.copy(alpha = 0.16f)
                                )
                                Button(
                                    onClick = {
                                        when {
                                            isPlaying -> ttsSpeaker.pause()
                                            isPaused -> ttsSpeaker.resume()
                                            playsLeft > 0 -> {
                                                listeningPlaysUsed += 1
                                                ttsSpeaker.speak(
                                                    text = testSet.listening.spokenScript,
                                                    accent = ExaminerAccent.BRITISH,
                                                    speechRate = 0.96f,
                                                    key = audioKey
                                                )
                                            }
                                        }
                                    },
                                    enabled = canTriggerPlay,
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = WarmGoldSoft,
                                        contentColor = Color(0xFF0A2429)
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("epa_listening_play_btn")
                                ) {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when {
                                            isPlaying -> "Pause Audio"
                                            isPaused -> "Resume Audio"
                                            playsLeft == 2 -> "Play Listening Audio (1 of 2)"
                                            playsLeft == 1 -> "Replay Audio (Final Play 2 of 2)"
                                            else -> "Maximum 2 Plays Completed"
                                        },
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                        }
                    }
                    items(testSet.listening.questions, key = { "l_${testSet.id}_${it.number}" }) { q ->
                        EpaMcqCard(
                            question = q,
                            selectedIndex = listeningAnswers[q.number],
                            onSelect = { listeningAnswers[q.number] = it }
                        )
                    }
                    item {
                        EpaSectionNextButton(
                            label = "Continue to Part D: Writing →",
                            answeredNote = "${listeningAnswers.size}/${testSet.listening.questions.size} answered",
                            testTag = "epa_next_part_d",
                            onClick = {
                                ttsSpeaker.stop()
                                onAdvanceStage(EpaStage.PART_D_WRITING)
                            }
                        )
                    }
                }

                EpaStage.PART_D_WRITING -> {
                    val wordCount = Regex("[a-zA-Z']+").findAll(writingText).count()
                    val inWordRange = wordCount in testSet.writing.targetMinWords..testSet.writing.targetMaxWords
                    item {
                        EpaTimedHeader(
                            stage = state.stage,
                            setNumber = testSet.setNumber,
                            remainingSeconds = sectionRemainingSec,
                            onExitClick = { showExitDialog = true }
                        )
                    }
                    item {
                        AtelierCard(cornerRadius = 24.dp) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    AtelierTagPill(text = "25 MARKS · 5 MIN", isGold = true)
                                    AtelierTagPill(
                                        text = "$wordCount / ${testSet.writing.targetMinWords}–${testSet.writing.targetMaxWords} WORDS",
                                        isGold = inWordRange
                                    )
                                }
                                Text(
                                    text = testSet.writing.topicLead,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = testSet.writing.promptQuestion,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                OutlinedTextField(
                                    value = writingText,
                                    onValueChange = { writingText = it },
                                    placeholder = { Text("Write 80–120 words with clear reasons and an example...") },
                                    minLines = 7,
                                    maxLines = 14,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("epa_writing_input")
                                )
                            }
                        }
                    }
                    item {
                        EpaSectionNextButton(
                            label = "Continue to Part E: Speaking →",
                            answeredNote = "$wordCount words written",
                            testTag = "epa_next_part_e",
                            onClick = { onAdvanceStage(EpaStage.PART_E_SPEAKING) }
                        )
                    }
                }

                EpaStage.PART_E_SPEAKING -> {
                    item {
                        EpaTimedHeader(
                            stage = state.stage,
                            setNumber = testSet.setNumber,
                            remainingSeconds = sectionRemainingSec,
                            onExitClick = { showExitDialog = true }
                        )
                    }
                    item {
                        AtelierCard(cornerRadius = 24.dp) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                AtelierTagPill(text = "45–60 SECONDS · 25 MARKS", isGold = true)
                                Text(
                                    text = testSet.speaking.topic,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                testSet.speaking.bulletPrompts.forEach { cue ->
                                    Text(
                                        text = "• $cue",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Text(
                                    text = "Accent-fair grading: scored on clarity, fluency & intelligibility — regional accents are never penalized.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                    item {
                        MicPermissionStatusCard(permissionState = micPermission)
                    }
                    item {
                        AtelierDarkHeroCard(cornerRadius = 24.dp) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isRecordingSpeaking) "RECORDING VOICE..." else "VOICE RECORDING",
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            letterSpacing = 1.sp
                                        ),
                                        color = if (isRecordingSpeaking) Color(0xFFFFB4A2) else WarmGoldSoft
                                    )
                                    Text(
                                        text = String.format("00:%02d / 01:00", speakingElapsedSec),
                                        style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = Color(0xFFFAF7ED)
                                    )
                                }
                                AnimatedAudioWave(
                                    isActive = isRecordingSpeaking,
                                    audioLevel = speakingAudioLevel,
                                    barColor = if (isRecordingSpeaking) TerracottaAccent else WarmGoldSoft
                                )
                                Button(
                                    onClick = {
                                        if (isRecordingSpeaking) {
                                            stopSpeakingCapture()
                                        } else {
                                            if (!micPermission.isGranted) {
                                                micPermission.requestPermission()
                                                return@Button
                                            }
                                            speakingStatusMsg = null
                                            speakingElapsedSec = 0
                                            if (voiceController.isAvailable()) {
                                                usingRawAudioFallback = false
                                                isRecordingSpeaking = true
                                                voiceController.startListening(
                                                    accent = ExaminerAccent.BRITISH,
                                                    continuous = true
                                                )
                                            } else {
                                                val started = audioClipRecorder.startRecording()
                                                started.onSuccess {
                                                    usingRawAudioFallback = true
                                                    isRecordingSpeaking = true
                                                    speakingStatusMsg = "Recording raw audio on-device for fluency & clarity analysis."
                                                }.onFailure {
                                                    speakingStatusMsg = "Microphone unavailable — you can type your spoken answer below."
                                                }
                                            }
                                        }
                                    },
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isRecordingSpeaking) TerracottaAccent else WarmGoldSoft,
                                        contentColor = if (isRecordingSpeaking) Color.White else Color(0xFF0A2429)
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("epa_speaking_record_btn")
                                ) {
                                    Icon(
                                        imageVector = if (isRecordingSpeaking) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isRecordingSpeaking) "Stop Recording" else if (hasAudioRecording) "Re-record Voice Answer" else "Start 1-Minute Recording",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                                if (isRecordingSpeaking && speakingPartial.isNotBlank()) {
                                    LiveSpeechCaptionPill(
                                        statusLabel = "Live on-device caption",
                                        partialText = speakingPartial,
                                        isTranscribing = false
                                    )
                                }
                                if (speakingStatusMsg != null) {
                                    Text(
                                        text = speakingStatusMsg.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFDDEAE7)
                                    )
                                }
                            }
                        }
                    }
                    item {
                        AtelierCard(cornerRadius = 22.dp) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Spoken Transcript (Auto-captured or Editable)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                OutlinedTextField(
                                    value = speakingTranscript,
                                    onValueChange = { speakingTranscript = it },
                                    placeholder = { Text("Your recorded speech appears here. If your device has no mic, type what you would say.") },
                                    minLines = 3,
                                    maxLines = 7,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("epa_speaking_transcript_input")
                                )
                            }
                        }
                    }
                    item {
                        Button(
                            onClick = { submitFullAssessment() },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("epa_submit_assessment_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Finish & Grade Assessment", style = MaterialTheme.typography.titleSmall)
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(88.dp)) }
        }
    }
}

@Composable
private fun EpaLobbyContent(
    completedSetCount: Int,
    onStart: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        AtelierDarkHeroCard(cornerRadius = 26.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AtelierTagPill(text = "OPTIONAL · CEFR A1–C1", isGold = true, onDarkSurface = true)
                    AtelierTagPill(
                        text = if (completedSetCount > 0) "$completedSetCount/10 SETS TAKEN" else "10-SET DECK",
                        isGold = false,
                        onDarkSurface = true
                    )
                }
                Text(
                    text = "English Proficiency Assessment",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontFamily = FrauncesFontFamily,
                        fontWeight = FontWeight.SemiBold
                    ),
                    color = Color(0xFFFAF7ED)
                )
                Text(
                    text = "15 minutes · 4 language skills + Grammar & Vocabulary · 100 points. Draws a fresh random test set each time.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFD0DFDC)
                )
            }
        }

        // Exact Test Structure Table
        AtelierCard(cornerRadius = 24.dp) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "TEST STRUCTURE",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 1.1.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                val rows = listOf(
                    Triple("Grammar & Vocab", "10 MCQs", "3 min · 20"),
                    Triple("Reading", "1 passage + 5 Qs", "3 min · 15"),
                    Triple("Listening", "1 audio + 5 Qs", "3 min · 15"),
                    Triple("Writing", "80–120 words", "5 min · 25"),
                    Triple("Speaking", "45–60s voice", "1 min · 25")
                )
                rows.forEachIndexed { idx, (name, desc, meta) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(name, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(
                            text = meta,
                            style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (idx < rows.lastIndex) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                    Text(
                        text = "15 min · 100 marks",
                        style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Exact Test Instructions
        AtelierCard(cornerRadius = 24.dp) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "INSTRUCTIONS",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 1.1.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                listOf(
                    "Complete the test without a dictionary, translator, or AI assistance.",
                    "Answer independently.",
                    "Do not spend too long on one question.",
                    "Listening audio can be played twice.",
                    "Complete the writing and speaking tasks within their time limits."
                ).forEach { rule ->
                    Text(
                        text = "• $rule",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Button(
            onClick = onStart,
            shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("epa_start_test_btn")
        ) {
            Text("Start 15-Minute Placement Test", style = MaterialTheme.typography.titleSmall)
        }
    }
}

@Composable
private fun EpaTimedHeader(
    stage: EpaStage,
    setNumber: Int,
    remainingSeconds: Int,
    onExitClick: () -> Unit
) {
    val mins = remainingSeconds / 60
    val secs = remainingSeconds % 60
    val isUrgent = remainingSeconds <= 30

    AtelierCard(cornerRadius = 22.dp) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "SET $setNumber · SECTION ${stage.stepIndex} OF 5",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stage.label,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (isUrgent) TerracottaAccent.copy(alpha = 0.16f) else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        border = BorderStroke(
                            1.dp,
                            if (isUrgent) TerracottaAccent.copy(alpha = 0.6f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = if (isUrgent) TerracottaAccent else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = String.format("%02d:%02d", mins, secs),
                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                color = if (isUrgent) TerracottaAccent else MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    TextButton(
                        onClick = onExitClick,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("epa_exit_btn")
                    ) {
                        Text("Exit", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
            LinearProgressIndicator(
                progress = { stage.stepIndex / 5f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
            )
        }
    }
}

@Composable
private fun EpaPartIntroBanner(
    badge: String,
    headline: String,
    instruction: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        AtelierTagPill(text = badge, isGold = true)
        Text(
            text = headline,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontFamily = FrauncesFontFamily,
                fontWeight = FontWeight.SemiBold
            ),
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = instruction,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun EpaMcqCard(
    question: EpaMcqQuestion,
    selectedIndex: Int?,
    onSelect: (Int) -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    val letters = listOf("A", "B", "C", "D")

    AtelierCard(cornerRadius = 22.dp) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "${question.number}. ${question.prompt}",
                style = MaterialTheme.typography.titleSmall.copy(lineHeight = 21.sp),
                color = MaterialTheme.colorScheme.onSurface
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.options.forEachIndexed { idx, option ->
                    val chosen = selectedIndex == idx
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = when {
                            chosen && isDark -> OxfordTeal.copy(alpha = 0.42f)
                            chosen -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f)
                            isDark -> Color.White.copy(alpha = 0.05f)
                            else -> Color.White.copy(alpha = 0.55f)
                        },
                        border = BorderStroke(
                            width = if (chosen) 1.4.dp else 0.9.dp,
                            color = if (chosen) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelect(idx) }
                            .testTag("epa_q_${question.number}_opt_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (chosen) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = letters.getOrElse(idx) { "${idx + 1}" },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = if (chosen) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EpaSectionNextButton(
    label: String,
    answeredNote: String,
    testTag: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = answeredNote,
            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(
            onClick = onClick,
            shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag(testTag)
        ) {
            Text(label, style = MaterialTheme.typography.titleSmall)
        }
    }
}
