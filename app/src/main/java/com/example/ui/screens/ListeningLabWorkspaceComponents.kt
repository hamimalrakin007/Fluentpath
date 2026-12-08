package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.listening.IeltsListeningCatalog
import com.example.data.listening.ListeningDrillTest
import com.example.data.listening.ListeningQuestionItem
import com.example.data.listening.ListeningQuestionKind
import com.example.ui.components.AnimatedAudioWave
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.adaptiveCardSubtitleColor
import com.example.ui.components.adaptiveCardTitleColor
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.WarmSandContainer
import com.example.util.ExaminerAccent
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ListeningAudioControlsCard(
    drill: ListeningDrillTest,
    isPlaying: Boolean,
    isPaused: Boolean,
    canPlay: Boolean,
    elapsedSec: Int,
    estimatedDurationSec: Int,
    showTranscript: Boolean,
    checked: Boolean,
    isExamOnePlayMode: Boolean,
    accent: ExaminerAccent,
    speechRate: Float,
    onPlayPauseToggle: () -> Unit,
    onStopAudio: () -> Unit,
    onToggleTranscript: () -> Unit,
    onSelectRate: (Float) -> Unit,
    onSelectAccent: (ExaminerAccent) -> Unit,
    onToggleExamMode: (Boolean) -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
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
                Text(
                    text = "AUDIO PLAYER · ${drill.partLabel.uppercase(Locale.US)}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 0.8.sp,
                        fontSize = 10.sp
                    ),
                    color = adaptiveCardSubtitleColor()
                )
                if (!isExamOnePlayMode || checked) {
                    Text(
                        text = if (showTranscript) "Hide Script" else "Audio Script",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(CircleShape)
                            .clickable(onClick = onToggleTranscript)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .testTag("listening_transcript_toggle")
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = when {
                        isPlaying -> MaterialTheme.colorScheme.secondary
                        canPlay || isPaused -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outlineVariant
                    },
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .clickable(enabled = isPlaying || isPaused || canPlay, onClick = onPlayPauseToggle)
                        .testTag("listening_play_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = when {
                                isPlaying -> stringResource(R.string.cd_pause_audio)
                                isPaused -> stringResource(R.string.cd_resume_audio)
                                else -> stringResource(R.string.cd_play_audio)
                            },
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    AnimatedAudioWave(
                        isActive = isPlaying,
                        barColor = OxfordTeal
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = String.format(Locale.US, "%02d:%02d", elapsedSec / 60, elapsedSec % 60),
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = adaptiveCardSubtitleColor()
                        )
                        Text(
                            text = if (!canPlay && isExamOnePlayMode && !isPlaying && !isPaused) {
                                "1-Play used"
                            } else {
                                String.format(Locale.US, "%02d:%02d", estimatedDurationSec / 60, estimatedDurationSec % 60)
                            },
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = adaptiveCardSubtitleColor()
                        )
                    }
                }
            }

            if (isPlaying || isPaused) {
                OutlinedButton(
                    onClick = onStopAudio,
                    shape = CircleShape,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("listening_stop_button")
                ) {
                    Icon(Icons.Rounded.Stop, contentDescription = "Stop audio", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Stop Audio")
                }
            }

            if (!isExamOnePlayMode) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(0.8f to "0.8x Slow", 1.0f to "1.0x Exam", 1.15f to "1.15x Fast").forEach { (rate, label) ->
                        val selected = speechRate == rate
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clip(CircleShape)
                                .clickable { onSelectRate(rate) },
                            shape = CircleShape,
                            color = if (selected) MaterialTheme.colorScheme.primary else if (isDark) DarkSlateContainer else WarmSandContainer
                        ) {
                            Box(
                                modifier = Modifier.padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else adaptiveCardSubtitleColor(),
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    ExaminerAccent.entries.forEach { acc ->
                        FilterChip(
                            selected = accent == acc,
                            onClick = { onSelectAccent(acc) },
                            label = { Text(acc.label.substringBefore(" ")) }
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "1-Play",
                        style = MaterialTheme.typography.labelSmall,
                        color = adaptiveCardSubtitleColor()
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Switch(
                        checked = isExamOnePlayMode,
                        onCheckedChange = onToggleExamMode,
                        modifier = Modifier.testTag("listening_exam_mode_switch")
                    )
                }
            }

            if (showTranscript) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isDark) DarkSlateContainer.copy(alpha = 0.86f) else WarmSandContainer.copy(alpha = 0.65f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        EditorialSectionHeader(title = "AUDIOSCRIPT")
                        Text(
                            text = drill.script,
                            style = MaterialTheme.typography.bodySmall.copy(lineHeight = 20.sp),
                            color = adaptiveCardTitleColor()
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun ListeningQuestionCard(
    question: ListeningQuestionItem,
    selectedChoice: Int?,
    typedAnswer: String,
    checked: Boolean,
    onSelectChoice: (Int) -> Unit,
    onTypedAnswerChange: (String) -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    AtelierCard {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Q${question.number} · ${question.typeLabel}",
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = MaterialTheme.colorScheme.secondary
                )
                question.wordLimitHint?.let { limit ->
                    AtelierTagPill(text = limit, isGold = true)
                }
            }

            Text(
                text = question.prompt,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 22.sp
                ),
                color = adaptiveCardTitleColor()
            )

            when (question.kind) {
                ListeningQuestionKind.CHOICE -> {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        question.options.forEachIndexed { idx, opt ->
                            val isSelected = selectedChoice == idx
                            val isCorrectOpt = idx == question.correctIndex
                            val letter = ('A' + idx)
                            val pillBg = when {
                                checked && isCorrectOpt -> MasteryEmerald
                                checked && isSelected && !isCorrectOpt -> GentleRose
                                isSelected -> MaterialTheme.colorScheme.primary
                                isDark -> DarkSlateContainer
                                else -> WarmSandContainer
                            }
                            val textColor = when {
                                (checked && (isCorrectOpt || isSelected)) || isSelected -> Color(0xFFFAF7ED)
                                else -> adaptiveCardTitleColor()
                            }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable(enabled = !checked) { onSelectChoice(idx) }
                                    .testTag("listening_q${question.number}_opt$idx"),
                                shape = RoundedCornerShape(14.dp),
                                color = pillBg
                            ) {
                                Text(
                                    text = "$letter. $opt",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        lineHeight = 19.sp,
                                        fontWeight = if (isSelected || (checked && isCorrectOpt)) FontWeight.SemiBold else FontWeight.Normal
                                    ),
                                    color = textColor,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                                )
                            }
                        }
                    }
                }

                ListeningQuestionKind.TEXT_INPUT -> {
                    val isTextRight = checked && question.isTextCorrect(typedAnswer)
                    OutlinedTextField(
                        value = typedAnswer,
                        onValueChange = { if (!checked) onTypedAnswerChange(it) },
                        enabled = !checked,
                        singleLine = true,
                        placeholder = { Text("Write answer heard in audio...", style = MaterialTheme.typography.bodySmall) },
                        trailingIcon = if (checked) {
                            {
                                Icon(
                                    imageVector = if (isTextRight) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                    contentDescription = if (isTextRight) "Correct" else "Incorrect",
                                    tint = if (isTextRight) MasteryEmerald else GentleRose
                                )
                            }
                        } else null,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                            disabledBorderColor = when {
                                !checked -> MaterialTheme.colorScheme.outlineVariant
                                isTextRight -> MasteryEmerald
                                else -> GentleRose
                            },
                            disabledTextColor = adaptiveCardTitleColor()
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("listening_q${question.number}_input")
                    )

                    if (checked && !isTextRight) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MasteryEmerald.copy(alpha = if (isDark) 0.20f else 0.12f)
                        ) {
                            Text(
                                text = "Answer key: ${question.canonicalAnswer}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = MasteryEmerald,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            if (checked) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isDark) DarkSlateContainer.copy(alpha = 0.85f) else WarmSandContainer.copy(alpha = 0.65f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.GraphicEq,
                                contentDescription = "Audio cue",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Audio Cue & Distractor Trap",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = "\"${question.audioCue}\"",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = adaptiveCardTitleColor()
                        )
                        Text(
                            text = question.distractorNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = adaptiveCardSubtitleColor()
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun ListeningResultsCard(
    drill: ListeningDrillTest,
    correctCount: Int,
    hasNextDrill: Boolean,
    onRetake: () -> Unit,
    onNextDrill: () -> Unit,
    onBackToLibrary: () -> Unit
) {
    val total = drill.questions.size
    val estBand = IeltsListeningCatalog.estimateBand(correctCount, total)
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Score recorded",
                        tint = MasteryEmerald
                    )
                    Text(
                        text = "Score: $correctCount / $total",
                        style = MaterialTheme.typography.titleLarge.copy(fontFamily = FrauncesFontFamily),
                        color = adaptiveCardTitleColor()
                    )
                }
                AtelierTagPill(
                    text = String.format(Locale.US, "EST. BAND %.1f", estBand),
                    isGold = true
                )
            }

            Text(
                text = "Focus area: ${drill.distractorFocus}. Open the Audio Script above to verify any missed distractors.",
                style = MaterialTheme.typography.bodySmall,
                color = adaptiveCardSubtitleColor()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onRetake,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("listening_retake_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = "Replay drill", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Retry")
                }

                Button(
                    onClick = if (hasNextDrill) onNextDrill else onBackToLibrary,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("listening_next_drill_button")
                ) {
                    Text(if (hasNextDrill) "Next Drill" else "All Drills")
                    if (hasNextDrill) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Next listening drill",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            if (hasNextDrill) {
                OutlinedButton(
                    onClick = onBackToLibrary,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Back to 60-Drill Listening Library")
                }
            }
        }
    }
}
