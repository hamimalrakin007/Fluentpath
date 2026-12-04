package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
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
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ListeningExerciseBank
import com.example.ui.components.AnimatedAudioWave
import com.example.ui.theme.GentleRose
import com.example.ui.theme.MasteryEmerald
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ListeningLabScreen(
    onRecordResult: (title: String, isCorrect: Boolean, isExamMode: Boolean) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var exerciseIdx by remember { mutableIntStateOf(0) }
    val exercise = ListeningExerciseBank[exerciseIdx]

    var isExamOnePlayMode by remember { mutableStateOf(false) }
    var accent by remember { mutableStateOf(ExaminerAccent.BRITISH) }
    var speechRate by remember { mutableFloatStateOf(1.0f) }
    var isPlaying by remember { mutableStateOf(false) }
    var playCount by remember(exercise.id, isExamOnePlayMode) { mutableIntStateOf(0) }
    var showTranscript by remember(exercise.id) { mutableStateOf(false) }
    var selectedOption by remember(exercise.id) { mutableStateOf<String?>(null) }
    var typedAnswer by remember(exercise.id) { mutableStateOf("") }
    var checked by remember(exercise.id) { mutableStateOf(false) }

    val ttsSpeaker = remember {
        TtsSpeaker(context) { speaking -> isPlaying = speaking }
    }
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }

    val canPlay = !isExamOnePlayMode || playCount == 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.lab_listening_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("listening_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Exercise Picker
                item {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ListeningExerciseBank.forEachIndexed { idx, item ->
                            FilterChip(
                                selected = exerciseIdx == idx,
                                onClick = {
                                    ttsSpeaker.stop()
                                    exerciseIdx = idx
                                },
                                label = { Text(item.typeLabel) },
                                modifier = Modifier.testTag("listening_ex_$idx")
                            )
                        }
                    }
                }

                // Teaching Mode vs IELTS One-Play Exam Rule Toggle
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Exam Mode (Strict 1-Play Rule)", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = if (isExamOnePlayMode) "Recording plays once only; speed fixed at 1.0x and transcript hidden."
                                    else "Teaching Mode: replay freely, adjust speed, and inspect transcripts.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = isExamOnePlayMode,
                                onCheckedChange = {
                                    isExamOnePlayMode = it
                                    if (it) {
                                        speechRate = 1.0f
                                        showTranscript = false
                                    }
                                },
                                modifier = Modifier.testTag("listening_exam_mode_switch")
                            )
                        }
                    }
                }

                // Audio Player Deck
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(exercise.typeLabel.uppercase(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            Text(exercise.title, style = MaterialTheme.typography.headlineSmall)

                            AnimatedAudioWave(
                                isActive = isPlaying,
                                barColor = MaterialTheme.colorScheme.primary
                            )

                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                ExaminerAccent.entries.forEach { acc ->
                                    FilterChip(
                                        selected = accent == acc,
                                        onClick = { accent = acc },
                                        label = { Text(acc.label) }
                                    )
                                }
                            }

                            if (!isExamOnePlayMode) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf(0.75f to "0.75x Slow", 1.0f to "1.0x Normal", 1.15f to "1.15x Fast").forEach { (rate, label) ->
                                        FilterChip(
                                            selected = speechRate == rate,
                                            onClick = { speechRate = rate },
                                            label = { Text(label) }
                                        )
                                    }
                                }
                            }

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = {
                                        if (isPlaying) {
                                            ttsSpeaker.stop()
                                        } else if (canPlay) {
                                            playCount += 1
                                            ttsSpeaker.speak(exercise.speakerScript, accent, if (isExamOnePlayMode) 1.0f else speechRate)
                                        }
                                    },
                                    enabled = isPlaying || canPlay,
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("listening_play_button")
                                ) {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                        contentDescription = stringResource(R.string.cd_play_audio)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        when {
                                            isPlaying -> "Stop Audio"
                                            !canPlay -> "1-Play Used"
                                            else -> "Play Recording"
                                        }
                                    )
                                }

                                if (!isExamOnePlayMode || checked) {
                                    OutlinedButton(
                                        onClick = { showTranscript = !showTranscript },
                                        shape = CircleShape,
                                        modifier = Modifier.testTag("listening_transcript_toggle")
                                    ) {
                                        Text(if (showTranscript) "Hide Transcript" else "Transcript")
                                    }
                                }
                            }

                            if (showTranscript) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainer
                                ) {
                                    Text(
                                        text = exercise.speakerScript,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Active Recall Answer Input
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(exercise.questionPrompt, style = MaterialTheme.typography.titleMedium)

                            if (exercise.options.isNotEmpty()) {
                                exercise.options.forEachIndexed { idx, opt ->
                                    val isSelected = selectedOption == opt
                                    val isExpected = opt.equals(exercise.expectedAnswer, ignoreCase = true)
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable(enabled = !checked) { selectedOption = opt }
                                            .testTag("listening_opt_$idx"),
                                        shape = RoundedCornerShape(12.dp),
                                        color = when {
                                            checked && isExpected -> MasteryEmerald.copy(alpha = 0.16f)
                                            checked && isSelected && !isExpected -> GentleRose.copy(alpha = 0.15f)
                                            isSelected -> MaterialTheme.colorScheme.primaryContainer
                                            else -> MaterialTheme.colorScheme.surfaceContainerLow
                                        },
                                        border = BorderStroke(
                                            1.dp,
                                            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                        )
                                    ) {
                                        Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(14.dp))
                                    }
                                }
                            } else {
                                OutlinedTextField(
                                    value = typedAnswer,
                                    onValueChange = { typedAnswer = it },
                                    enabled = !checked,
                                    label = { Text("Your answer") },
                                    minLines = 2,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("listening_text_input")
                                )
                            }

                            if (!checked) {
                                val ready = if (exercise.options.isNotEmpty()) selectedOption != null else typedAnswer.isNotBlank()
                                Button(
                                    onClick = {
                                        checked = true
                                        val userAns = (selectedOption ?: typedAnswer).trim()
                                        val isCorrect = userAns.equals(exercise.expectedAnswer, ignoreCase = true) ||
                                            (exercise.options.isEmpty() && exercise.expectedAnswer.lowercase().contains(userAns.lowercase()) && userAns.length >= exercise.expectedAnswer.length * 0.7)
                                        onRecordResult(exercise.title, isCorrect, isExamOnePlayMode)
                                    },
                                    enabled = ready,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .minimumInteractiveComponentSize()
                                        .testTag("listening_check_button")
                                ) {
                                    Text("Verify Listening Answer")
                                }
                            } else {
                                val userAns = (selectedOption ?: typedAnswer).trim()
                                val isCorrect = userAns.equals(exercise.expectedAnswer, ignoreCase = true) ||
                                    (exercise.options.isEmpty() && exercise.expectedAnswer.lowercase().contains(userAns.lowercase()) && userAns.length >= exercise.expectedAnswer.length * 0.7)
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (isCorrect) MasteryEmerald.copy(alpha = 0.14f) else GentleRose.copy(alpha = 0.12f)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = if (isCorrect) "Accurate! You caught the key detail." else "Not quite — Expected: ${exercise.expectedAnswer}",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (isCorrect) MasteryEmerald else GentleRose
                                        )
                                        Text(exercise.distractorHint, style = MaterialTheme.typography.bodySmall)
                                    }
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
