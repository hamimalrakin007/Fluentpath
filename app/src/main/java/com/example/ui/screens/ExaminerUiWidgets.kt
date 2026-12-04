package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ai.ExaminerStage
import com.example.data.ai.ExaminerTopicPack
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold

@Composable
fun ExaminerStageStepper(
    stage: ExaminerStage,
    completedTurns: Int,
    modifier: Modifier = Modifier
) {
    val activePart = when (stage) {
        ExaminerStage.PART_1_Q1, ExaminerStage.PART_1_Q2 -> 0
        ExaminerStage.PART_2_PREP, ExaminerStage.PART_2_SPEAKING -> 1
        ExaminerStage.PART_3_Q1, ExaminerStage.PART_3_Q2 -> 2
        ExaminerStage.FINAL_REPORT -> 3
        ExaminerStage.LOBBY -> -1
    }
    val labels = listOf("Part 1", "Part 2", "Part 3", "Report")

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stage.label.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "Turn ${(completedTurns + 1).coerceAtMost(5)} / 5",
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                labels.forEachIndexed { idx, label ->
                    val isDone = idx < activePart
                    val isActive = idx == activePart
                    val nodeColor = when {
                        isDone -> MasteryEmerald
                        isActive -> OxfordTeal
                        else -> MaterialTheme.colorScheme.surfaceContainerHigh
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(nodeColor),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isDone) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "$label completed",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            } else {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = if (isActive) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                            color = when {
                                isDone -> MasteryEmerald
                                isActive -> MaterialTheme.colorScheme.primary
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }

                    if (idx < labels.lastIndex) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 6.dp)
                                .padding(bottom = 16.dp)
                                .height(3.dp)
                                .clip(CircleShape)
                                .background(
                                    if (idx < activePart) MasteryEmerald
                                    else MaterialTheme.colorScheme.outlineVariant
                                )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CountdownRingTimer(
    secondsRemaining: Int,
    totalSeconds: Int,
    isRecording: Boolean,
    isPrep: Boolean,
    modifier: Modifier = Modifier
) {
    val safeTotal = totalSeconds.coerceAtLeast(1)
    val targetFraction = (secondsRemaining.toFloat() / safeTotal).coerceIn(0f, 1f)
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = 350),
        label = "timer_ring"
    )

    val ringColor = when {
        secondsRemaining <= 10 -> TerracottaAccent
        secondsRemaining <= 20 && isRecording -> WarmGold
        isPrep -> WarmGold
        isRecording -> TerracottaAccent
        else -> OxfordTeal
    }
    val trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
    val mins = secondsRemaining / 60
    val secs = secondsRemaining % 60

    Box(
        modifier = modifier.size(152.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val strokePx = 10.dp.toPx()
            val inset = strokePx / 2f
            val arcSize = Size(size.width - strokePx, size.height - strokePx)
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
            drawArc(
                color = ringColor,
                startAngle = -90f,
                sweepAngle = 360f * animatedFraction,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Timer,
                    contentDescription = null,
                    tint = ringColor,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = when {
                        isPrep -> "PREP"
                        isRecording -> "LIVE"
                        else -> "READY"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = ringColor,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = String.format("%02d:%02d", mins, secs),
                style = MaterialTheme.typography.headlineLarge.copy(fontFamily = JetBrainsMonoFamily),
                color = ringColor,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "of ${String.format("%02d:%02d", safeTotal / 60, safeTotal % 60)}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun Part2PacingChip(elapsedSeconds: Int) {
    val reachedGoal = elapsedSeconds >= 60
    val accent = if (reachedGoal) MasteryEmerald else WarmGold
    Surface(
        shape = CircleShape,
        color = accent.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = if (reachedGoal) Icons.Rounded.CheckCircle else Icons.Rounded.Timer,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(15.dp)
            )
            Text(
                text = if (reachedGoal) {
                    "1-Min Minimum Reached (${elapsedSeconds}s) — Keep Elaborating!"
                } else {
                    "Part 2 Goal: Speak at least 60s (${elapsedSeconds}s / 60s)"
                },
                style = MaterialTheme.typography.labelSmall,
                color = accent,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

fun sampleAnswerForStage(stage: ExaminerStage, topic: ExaminerTopicPack): String {
    return when (stage) {
        ExaminerStage.PART_1_Q1 ->
            "I live in a lively residential neighbourhood with lots of small cafes and leafy avenues. What I appreciate most is the balance between peaceful morning walks and convenient public transport, although several modern apartment blocks have gradually replaced the older corner shops over the past few years."
        ExaminerStage.PART_1_Q2 ->
            "On a typical day I try to carve out thirty minutes in the evening to unwind outdoors or catch up with friends. It genuinely helps me switch off after hours of screen time and keeps my routine sustainable."
        ExaminerStage.PART_2_SPEAKING ->
            "I would like to talk about ${topic.part2CueTitle.removePrefix("Describe ").trimEnd('.')}. This happened about two years ago and turned out to be far more transformative than I initially expected. At first I felt slightly overwhelmed because everything was unfamiliar, yet taking small deliberate steps helped me adapt quickly. Looking back, the most valuable lesson was realising how much confidence comes from embracing uncertainty rather than waiting for ideal conditions, which is why the experience still shapes how I approach new challenges today."
        ExaminerStage.PART_3_Q1 ->
            "On a broader societal level, I think the biggest shift involves balancing convenience with long-term sustainability. While rapid innovation undoubtedly raises productivity and connects communities, governments and educators still need clear frameworks so that traditional skills and local wellbeing are not overlooked."
        ExaminerStage.PART_3_Q2 ->
            "Looking ten years ahead, younger generations will probably value adaptability far more than rigid specialisation. Consequently, public institutions should invest in critical thinking and collaborative problem-solving rather than relying exclusively on rote memorisation."
        else -> ""
    }
}
