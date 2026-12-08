package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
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
import com.example.data.model.RoleplayScenario
import com.example.data.model.RoleplayScenarioBank
import com.example.ui.RoleplayUiState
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
import com.example.ui.theme.OxfordTealDark
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGoldSoft
import com.example.ui.theme.WarmSandContainer
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RoleplayScreen(
    state: RoleplayUiState,
    onStartScenario: (RoleplayScenario) -> Unit,
    onSendMessage: (String) -> Unit,
    onTranscribeVoiceTurn: (ByteArray, String) -> Unit,
    onExitScenario: () -> Unit,
    onOpenPersonalTutor: () -> Unit,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val isDark = LocalFluentPathDarkTheme.current
    val ttsSpeaker = remember { TtsSpeaker(context) }
    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }

    val active = state.activeScenario
    if (active == null) {
        var searchQuery by remember { mutableStateOf("") }
        var selectedTopic by remember { mutableStateOf("All") }
        val topicChips = listOf("All", "Airport", "Bank", "Interview", "Hotel", "Restaurant", "Shopping", "Travel")

        val filteredScenarios = remember(searchQuery, selectedTopic) {
            RoleplayScenarioBank.filter { scenario ->
                val matchesTopic = selectedTopic == "All" ||
                    scenario.title.contains(selectedTopic, ignoreCase = true) ||
                    scenario.environment.contains(selectedTopic, ignoreCase = true) ||
                    scenario.difficultyTag.contains(selectedTopic, ignoreCase = true) ||
                    (selectedTopic == "Travel" && (scenario.environment.contains("Airport", true) || scenario.environment.contains("Hotel", true)))
                val q = searchQuery.trim()
                val matchesQuery = q.isBlank() ||
                    scenario.environment.contains(q, ignoreCase = true) ||
                    scenario.title.contains(q, ignoreCase = true) ||
                    scenario.userGoal.contains(q, ignoreCase = true)
                matchesTopic && matchesQuery
            }
        }
        val defaultInterview = remember {
            RoleplayScenarioBank.firstOrNull { it.title.contains("Interview", ignoreCase = true) }
                ?: RoleplayScenarioBank.first()
        }
        val featuredScenario = filteredScenarios.firstOrNull {
            if (selectedTopic == "All") it.id == defaultInterview.id else true
        } ?: filteredScenarios.firstOrNull() ?: defaultInterview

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
                // 1. Subpage Header (Mockup 14)
                item {
                    AtelierSubpageHeader(
                        title = "Roleplay",
                        subtitle = "Real-life English simulator",
                        onBack = onBack,
                        backTestTag = "roleplay_lobby_back"
                    )
                }

                // 2. Illustrated Hero Banner "Real-world English." (Mockup 14)
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        shadowElevation = 5.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(164.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_roleplay_world),
                                contentDescription = stringResource(R.string.cd_roleplay_banner),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(
                                                OxfordTealDeep.copy(alpha = 0.25f),
                                                OxfordTealDark.copy(alpha = 0.86f)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                AtelierTagPill(
                                    text = "${RoleplayScenarioBank.size} REAL-LIFE SCENES",
                                    onDarkSurface = true
                                )
                                Text(
                                    text = "Real-world English.",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = "Speak naturally in everyday situations.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE5ECEA)
                                )
                            }
                        }
                    }
                }

                // 3. Cream Search Input (Mockup 14)
                item {
                    AtelierCard(cornerRadius = 18.dp) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            Box(modifier = Modifier.weight(1f)) {
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        text = "Search bank, airport, interview, hotel...",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                BasicTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
                                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("roleplay_search_input")
                                )
                            }
                            if (searchQuery.isNotBlank()) {
                                IconButton(onClick = { searchQuery = "" }, modifier = Modifier.size(28.dp)) {
                                    Icon(Icons.Rounded.Clear, contentDescription = "Clear search", modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }

                // 4. CHOOSE A TOPIC Wrapped Pill Grid (Mockup 14)
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "CHOOSE A TOPIC",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 1.0.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            topicChips.forEach { topic ->
                                val selected = selectedTopic == topic
                                Surface(
                                    shape = CircleShape,
                                    color = if (selected) MaterialTheme.colorScheme.primary else if (isDark) DarkSlateContainer else WarmSandContainer,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { selectedTopic = topic }
                                        .testTag("roleplay_cat_${topic.lowercase()}")
                                ) {
                                    Text(
                                        text = topic,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily
                                        ),
                                        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // 5. FEATURED SCENE Card + Start session CTA + Dark Prompt Bar (Mockup 14)
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        AtelierCard(
                            onClick = { onStartScenario(featuredScenario) }
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "FEATURED SCENE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp,
                                        fontSize = 10.sp
                                    ),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = featuredScenario.title,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${featuredScenario.environment} · Role: ${featuredScenario.aiRoleName}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                Text(
                                    text = "YOUR GOAL",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp,
                                        fontSize = 10.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = featuredScenario.userGoal,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Button(
                            onClick = { onStartScenario(featuredScenario) },
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("roleplay_start_featured")
                        ) {
                            Text("Start session", style = MaterialTheme.typography.titleSmall)
                        }

                        AtelierDarkHeroCard(
                            cornerRadius = 20.dp,
                            onClick = { onStartScenario(featuredScenario) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 18.dp, vertical = 16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Speak or type naturally...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFD5E1DE)
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFF194B4E),
                                    border = BorderStroke(1.5.dp, WarmGoldSoft),
                                    modifier = Modifier.size(30.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Mic,
                                            contentDescription = "Start voice roleplay",
                                            tint = WarmGoldSoft,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 6. Full Matching Real-Life Environments Catalog
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ALL SCENES (${filteredScenarios.size})",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "AI Tutor →",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable(onClick = onOpenPersonalTutor)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                items(filteredScenarios, key = { it.id }) { scenario ->
                    AtelierCard(
                        onClick = { onStartScenario(scenario) },
                        modifier = Modifier.testTag("roleplay_card_${scenario.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = scenario.environment.uppercase(),
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = scenario.difficultyTag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = scenario.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = FrauncesFontFamily)
                            )
                            Text(
                                text = "Goal: ${scenario.userGoal}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    } else {
        BackHandler { onExitScenario() }
        var draft by remember { mutableStateOf("") }
        var isListening by remember { mutableStateOf(false) }
        var livePartial by remember { mutableStateOf("") }
        var voiceNotice by remember { mutableStateOf<String?>(null) }
        var autoSpeakReplies by remember { mutableStateOf(true) }
        var pendingVoiceStart by remember { mutableStateOf(false) }
        var lastSpokenMessageId by remember(active.id) { mutableStateOf<Long?>(null) }

        val latestOnSend by rememberUpdatedState(onSendMessage)
        val audioClipRecorder = remember { AudioClipRecorder(context) }
        val voiceController = remember {
            VoiceCaptureController(
                context = context,
                onPartialText = { partial -> livePartial = partial },
                onFinalText = { spoken ->
                    livePartial = ""
                    if (spoken.isNotBlank()) latestOnSend(spoken)
                },
                onListeningChanged = { listening -> isListening = listening },
                onErrorMessage = { msg -> voiceNotice = msg }
            )
        }
        val useLiveStt = remember { voiceController.isAvailable() }

        fun startVoiceTurn() {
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
                    voiceNotice = res.exceptionOrNull()?.localizedMessage ?: "Unable to access microphone."
                }
            }
        }

        fun stopVoiceTurn() {
            if (useLiveStt) {
                voiceController.stopListening()
                if (livePartial.isNotBlank()) {
                    val spoken = livePartial
                    livePartial = ""
                    latestOnSend(spoken)
                }
            } else {
                isListening = false
                audioClipRecorder.stopAndReadBytes()
                    .onSuccess { bytes -> onTranscribeVoiceTurn(bytes, ExaminerAccent.BRITISH.locale.toLanguageTag()) }
                    .onFailure { err -> voiceNotice = err.localizedMessage ?: "Audio capture failed." }
            }
        }

        val micPermission = rememberMicrophonePermissionState { granted ->
            if (granted && pendingVoiceStart) {
                pendingVoiceStart = false
                startVoiceTurn()
            } else {
                pendingVoiceStart = false
            }
        }

        DisposableEffect(active.id) {
            onDispose {
                voiceController.stopListening()
                audioClipRecorder.stopAndDiscard()
            }
        }

        LaunchedEffect(state.messages.size, autoSpeakReplies) {
            val latest = state.messages.lastOrNull()
            if (autoSpeakReplies && latest != null && !latest.isUser && latest.id != lastSpokenMessageId) {
                lastSpokenMessageId = latest.id
                ttsSpeaker.speak(latest.text, ExaminerAccent.BRITISH, key = "roleplay_msg_${latest.id}")
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp)
            ) {
                AtelierSubpageHeader(
                    title = active.title,
                    subtitle = "${active.environment} · Role: ${active.aiRoleName}",
                    onBack = {
                        if (isListening) stopVoiceTurn()
                        onExitScenario()
                    },
                    backTestTag = "roleplay_back_button",
                    trailingContent = {
                        IconButton(
                            onClick = {
                                autoSpeakReplies = !autoSpeakReplies
                                if (!autoSpeakReplies) ttsSpeaker.stop()
                            },
                            modifier = Modifier.testTag("roleplay_autospeak_toggle")
                        ) {
                            Icon(
                                imageVector = if (autoSpeakReplies) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
                                contentDescription = if (autoSpeakReplies) "Mute auto-speak replies" else "Enable auto-speak replies",
                                tint = if (autoSpeakReplies) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    modifier = Modifier.padding(top = 10.dp, bottom = 8.dp)
                )

                if (!micPermission.isGranted) {
                    MicPermissionStatusCard(
                        permissionState = micPermission,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                state.errorMessage?.let { err ->
                    AiErrorBanner(message = err, modifier = Modifier.padding(bottom = 8.dp))
                }

                voiceNotice?.let { notice ->
                    Text(
                        text = notice,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }

                AtelierCard(cornerRadius = 16.dp) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Mission: ${active.userGoal}", style = MaterialTheme.typography.bodySmall)
                        Spacer(modifier = Modifier.height(6.dp))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            active.usefulPhrases.forEach { phrase ->
                                AssistChip(
                                    onClick = { draft = if (draft.isBlank()) phrase else "$draft $phrase" },
                                    label = { Text(phrase, style = MaterialTheme.typography.bodySmall) }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(state.messages, key = { it.id }) { msg ->
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start
                        ) {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = if (msg.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                                border = if (msg.isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.widthIn(max = 320.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = msg.senderName,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (msg.isUser) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f) else MaterialTheme.colorScheme.primary
                                        )
                                        if (!msg.isUser) {
                                            val msgAudioKey = "roleplay_msg_${msg.id}"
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
                                                testTagValue = "roleplay_audio_${msg.id}"
                                            )
                                        }
                                    }
                                    Text(
                                        text = msg.text,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (msg.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            msg.naturalUpgradeHint?.let { hint ->
                                Spacer(modifier = Modifier.height(4.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                                    modifier = Modifier.widthIn(max = 300.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(8.dp),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                                        Text(hint, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }

                    if (state.isSending) {
                        item {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                Text("${active.aiRoleName} is replying...", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                AnimatedVisibility(visible = isListening || state.isTranscribingAudio) {
                    LiveSpeechCaptionPill(
                        statusLabel = when {
                            state.isTranscribingAudio -> "Processing on-device voice turn..."
                            useLiveStt -> "Speak naturally — live Speech-to-Text active"
                            else -> "Recording voice turn — tap Stop to send"
                        },
                        partialText = livePartial,
                        isTranscribing = state.isTranscribingAudio,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }

                AtelierCard(
                    cornerRadius = 22.dp,
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = {
                                if (isListening) {
                                    stopVoiceTurn()
                                } else if (micPermission.isGranted) {
                                    startVoiceTurn()
                                } else if (micPermission.wasDeniedPermanently) {
                                    micPermission.openAppSettings()
                                } else {
                                    pendingVoiceStart = true
                                    micPermission.requestPermission()
                                }
                            },
                            enabled = !state.isSending && !state.isTranscribingAudio,
                            modifier = Modifier
                                .size(40.dp)
                                .testTag("roleplay_mic_button")
                        ) {
                            Icon(
                                imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                contentDescription = stringResource(R.string.cd_mic_record),
                                tint = if (isListening) TerracottaAccent else MaterialTheme.colorScheme.primary
                            )
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            if (draft.isEmpty()) {
                                Text("Speak or type naturally...", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            BasicTextField(
                                value = draft,
                                onValueChange = { draft = it },
                                textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
                                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("roleplay_input")
                            )
                        }
                        val canSend = !state.isSending && !state.isTranscribingAudio && draft.isNotBlank()
                        Surface(
                            shape = CircleShape,
                            color = if (canSend) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                        ) {
                            IconButton(
                                onClick = {
                                    if (canSend) {
                                        onSendMessage(draft)
                                        draft = ""
                                    }
                                },
                                enabled = canSend,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("roleplay_send_button")
                            ) {
                                Icon(
                                    Icons.Rounded.ArrowUpward,
                                    contentDescription = stringResource(R.string.cd_send_message),
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
