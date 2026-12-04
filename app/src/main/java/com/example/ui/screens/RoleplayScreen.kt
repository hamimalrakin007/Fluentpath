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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.RoleplayScenario
import com.example.data.model.RoleplayScenarioBank
import com.example.ui.RoleplayUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.OxfordTealDark
import com.example.ui.theme.TerracottaAccent
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RoleplayScreen(
    state: RoleplayUiState,
    onStartScenario: (RoleplayScenario) -> Unit,
    onSendMessage: (String) -> Unit,
    onTranscribeVoiceTurn: (ByteArray, String) -> Unit,
    onExitScenario: () -> Unit,
    onOpenPersonalTutor: () -> Unit
) {
    val context = LocalContext.current
    val ttsSpeaker = remember { TtsSpeaker(context) }
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }

    val active = state.activeScenario
    if (active == null) {
        var searchQuery by remember { mutableStateOf("") }
        var selectedCategory by remember { mutableStateOf("All") }
        val categories = listOf("All", "Everyday", "Travel", "Academic", "Professional", "Practical")

        val filteredScenarios = remember(searchQuery, selectedCategory) {
            RoleplayScenarioBank.filter { scenario ->
                val matchesCat = selectedCategory == "All" ||
                    scenario.difficultyTag.startsWith(selectedCategory, ignoreCase = true) ||
                    (selectedCategory == "Travel" && (scenario.environment.contains("Airport", true) || scenario.environment.contains("Travel", true)))
                val q = searchQuery.trim()
                val matchesQuery = q.isBlank() ||
                    scenario.environment.contains(q, ignoreCase = true) ||
                    scenario.title.contains(q, ignoreCase = true) ||
                    scenario.userGoal.contains(q, ignoreCase = true)
                matchesCat && matchesQuery
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .editorialBackdrop(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(145.dp)
                            .clip(RoundedCornerShape(24.dp))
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
                                        listOf(Color.Transparent, OxfordTealDark.copy(alpha = 0.85f))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            Text("REAL-WORLD ENGLISH SIMULATOR", style = MaterialTheme.typography.labelSmall, color = Color(0xFFF3D5B5))
                            Text("Speak beyond the exam", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                        }
                    }
                }

                item {
                    EditorialSectionHeader(
                        title = "${RoleplayScenarioBank.size} Real-Life Environments",
                        subtitle = "Voice-ready dialogue across everyday, travel, work & study",
                        actionLabel = "AI Tutor",
                        onActionClick = onOpenPersonalTutor
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search bank, airport, interview, hotel...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = if (searchQuery.isNotBlank()) {
                                {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Rounded.Clear, contentDescription = "Clear search")
                                    }
                                }
                            } else null,
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("roleplay_search_input")
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(categories) { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(cat) },
                                    modifier = Modifier.testTag("roleplay_cat_${cat.lowercase()}")
                                )
                            }
                        }
                    }
                }

                items(filteredScenarios, key = { it.id }) { scenario ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onStartScenario(scenario) }
                            .testTag("roleplay_card_${scenario.id}"),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = scenario.environment.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = scenario.difficultyTag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(scenario.title, style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Goal: ${scenario.userGoal}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(72.dp)) }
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
                    if (spoken.isNotBlank()) {
                        latestOnSend(spoken)
                    }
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

        // Automatically speak new AI character turns when auto-speak is enabled
        LaunchedEffect(state.messages.size, autoSpeakReplies) {
            val latest = state.messages.lastOrNull()
            if (autoSpeakReplies && latest != null && !latest.isUser && latest.id != lastSpokenMessageId) {
                lastSpokenMessageId = latest.id
                ttsSpeaker.speak(latest.text, ExaminerAccent.BRITISH)
            }
        }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(active.title, style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "${active.environment} · Role: ${active.aiRoleName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                if (isListening) stopVoiceTurn()
                                onExitScenario()
                            },
                            modifier = Modifier.testTag("roleplay_back_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                        }
                    },
                    actions = {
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
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .editorialBackdrop()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 720.dp)
                ) {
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

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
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
                                    modifier = Modifier.widthIn(max = 310.dp)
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
                                                color = if (msg.isUser) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f) else MaterialTheme.colorScheme.secondary
                                            )
                                            if (!msg.isUser) {
                                                IconButton(
                                                    onClick = { ttsSpeaker.speak(msg.text, ExaminerAccent.BRITISH) },
                                                    modifier = Modifier.size(28.dp)
                                                ) {
                                                    Icon(
                                                        Icons.AutoMirrored.Rounded.VolumeUp,
                                                        contentDescription = stringResource(R.string.cd_play_audio),
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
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

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (isListening) TerracottaAccent else MaterialTheme.colorScheme.primaryContainer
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
                                    .minimumInteractiveComponentSize()
                                    .testTag("roleplay_mic_button")
                            ) {
                                Icon(
                                    imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                    contentDescription = stringResource(R.string.cd_mic_record),
                                    tint = if (isListening) Color.White else MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        OutlinedTextField(
                            value = draft,
                            onValueChange = { draft = it },
                            placeholder = { Text("Speak or type naturally...") },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("roleplay_input")
                        )
                        IconButton(
                            onClick = {
                                if (draft.isNotBlank()) {
                                    onSendMessage(draft)
                                    draft = ""
                                }
                            },
                            enabled = !state.isSending && !state.isTranscribingAudio && draft.isNotBlank(),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("roleplay_send_button")
                        ) {
                            Icon(
                                Icons.AutoMirrored.Rounded.Send,
                                contentDescription = stringResource(R.string.cd_send_message),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
