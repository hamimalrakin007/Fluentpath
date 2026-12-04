package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.TutorUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.components.MicPermissionStatusCard
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.TerracottaAccent
import com.example.util.AudioClipRecorder
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PersonalTutorScreen(
    state: TutorUiState,
    onAskTutor: (String) -> Unit,
    onTranscribeVoiceQuestion: (ByteArray, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var input by remember { mutableStateOf("") }
    var isListening by remember { mutableStateOf(false) }
    var livePartial by remember { mutableStateOf("") }
    var voiceNotice by remember { mutableStateOf<String?>(null) }
    var pendingVoiceStart by remember { mutableStateOf(false) }

    val latestOnAskTutor by rememberUpdatedState(onAskTutor)
    val ttsSpeaker = remember { TtsSpeaker(context) }
    val audioClipRecorder = remember { AudioClipRecorder(context) }
    val voiceController = remember {
        VoiceCaptureController(
            context = context,
            onPartialText = { partial -> livePartial = partial },
            onFinalText = { spoken ->
                livePartial = ""
                if (spoken.isNotBlank()) {
                    latestOnAskTutor(spoken)
                }
            },
            onListeningChanged = { active -> isListening = active },
            onErrorMessage = { msg -> voiceNotice = msg }
        )
    }
    val useLiveStt = remember { voiceController.isAvailable() }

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

    val quickPrompts = listOf(
        "How should I structure a Band 7.5 Task 2 essay?",
        "I get nervous during IELTS Speaking Part 2",
        "Build my 20-minute daily revision plan",
        "How do I master academic vocabulary faster?"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.lab_tutor_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("tutor_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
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

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    quickPrompts.forEach { q ->
                        AssistChip(
                            onClick = { if (!state.isResponding && !state.isTranscribingAudio) onAskTutor(q) },
                            label = { Text(q, style = MaterialTheme.typography.bodySmall) }
                        )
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
                                Column(modifier = Modifier.padding(14.dp)) {
                                    if (!msg.isUser) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "FLUENTPATH TUTOR",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                            IconButton(
                                                onClick = { ttsSpeaker.speak(msg.text, ExaminerAccent.BRITISH) },
                                                modifier = Modifier.size(28.dp)
                                            ) {
                                                Icon(
                                                    Icons.AutoMirrored.Rounded.VolumeUp,
                                                    contentDescription = stringResource(R.string.cd_play_audio),
                                                    modifier = Modifier.size(16.dp),
                                                    tint = MaterialTheme.colorScheme.primary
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
                        }
                    }

                    if (state.streamingReply.isNotEmpty()) {
                        item {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.Start
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                                    modifier = Modifier.widthIn(max = 320.dp)
                                ) {
                                    Text(
                                        text = state.streamingReply,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(14.dp)
                                    )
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
                                Text("Personal Tutor is thinking...", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                AnimatedVisibility(visible = isListening || state.isTranscribingAudio) {
                    LiveSpeechCaptionPill(
                        statusLabel = when {
                            state.isTranscribingAudio -> "Processing on-device voice input..."
                            useLiveStt -> "Ask aloud — live Speech-to-Text active"
                            else -> "Recording voice question — tap Stop to ask"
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
                            enabled = !state.isResponding && !state.isTranscribingAudio,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("tutor_mic_button")
                        ) {
                            Icon(
                                imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                contentDescription = stringResource(R.string.cd_mic_record),
                                tint = if (isListening) Color.White else MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        placeholder = { Text("Ask aloud or type to your tutor...") },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("tutor_input")
                    )
                    IconButton(
                        onClick = {
                            if (input.isNotBlank()) {
                                onAskTutor(input)
                                input = ""
                            }
                        },
                        enabled = !state.isResponding && !state.isTranscribingAudio && input.isNotBlank(),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("tutor_send_button")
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
