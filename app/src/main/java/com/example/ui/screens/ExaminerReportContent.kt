package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ai.ExaminerFinalReport
import com.example.data.ai.ExaminerTopicPack
import com.example.data.ai.ExaminerTurnRecord
import com.example.data.local.LearnerProfileEntity
import com.example.ui.components.BandArcGauge
import com.example.ui.components.RubricCriterionRow
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold

@Composable
fun ExaminerReportContent(
    profile: LearnerProfileEntity,
    topicPack: ExaminerTopicPack,
    report: ExaminerFinalReport,
    turns: List<ExaminerTurnRecord>,
    onStartNextActivity: (String) -> Unit,
    onRetakeExam: () -> Unit
) {
    val totalFillers = turns.sumOf { it.evaluation.fillerCount }
    val audioTurnsCount = turns.count { it.usedDirectAudio }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Official-Style Hero Band Score Card
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                shadowElevation = 7.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(OxfordTealDeep, OxfordTeal, OxfordTealBright)
                            )
                        )
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = WarmGold.copy(alpha = 0.22f),
                                border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.5f))
                            ) {
                                Text(
                                    text = "IELTS MOCK REPORT",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFE5B4),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = topicPack.theme,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White
                            )
                            Text(
                                text = "${turns.size} timed turns · $audioTurnsCount direct audio · $totalFillers fillers",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFB7ECE1)
                            )
                            Text(
                                text = stringResource(R.string.not_official_ielts_score),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.78f)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        BandArcGauge(
                            currentBand = report.overallBand,
                            targetBand = profile.targetSpeakingBand,
                            size = 114.dp,
                            onDarkSurface = true
                        )
                    }
                }
            }
        }

        // 1b. Target Band Gap & Part-by-Part Performance Strip
        item {
            val diff = report.overallBand - profile.targetSpeakingBand
            val hitGoal = diff >= 0.0
            val gapColor = if (hitGoal) MasteryEmerald else CautionAmber

            val part1Avg = turns
                .filter { it.stage.name.startsWith("PART_1") }
                .map { (it.evaluation.fluencyBand + it.evaluation.lexicalBand + it.evaluation.grammarBand + it.evaluation.pronunciationBand) / 4.0 }
                .takeIf { it.isNotEmpty() }?.average()
            val part2Avg = turns
                .filter { it.stage.name.startsWith("PART_2") }
                .map { (it.evaluation.fluencyBand + it.evaluation.lexicalBand + it.evaluation.grammarBand + it.evaluation.pronunciationBand) / 4.0 }
                .takeIf { it.isNotEmpty() }?.average()
            val part3Avg = turns
                .filter { it.stage.name.startsWith("PART_3") }
                .map { (it.evaluation.fluencyBand + it.evaluation.lexicalBand + it.evaluation.grammarBand + it.evaluation.pronunciationBand) / 4.0 }
                .takeIf { it.isNotEmpty() }?.average()

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = gapColor.copy(alpha = 0.10f),
                    border = BorderStroke(1.dp, gapColor.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (hitGoal) Icons.Rounded.CheckCircle else Icons.Rounded.TrendingUp,
                            contentDescription = null,
                            tint = gapColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (hitGoal) {
                                "Goal reached! You scored ${String.format("%.1f", report.overallBand)} against your Band ${String.format("%.1f", profile.targetSpeakingBand)} Speaking target."
                            } else {
                                "${String.format("%.1f", -diff)} Band away from your Band ${String.format("%.1f", profile.targetSpeakingBand)} Speaking target — apply the upgrades below."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PartSummaryTile("Part 1", "Interview", part1Avg, Modifier.weight(1f))
                    PartSummaryTile("Part 2", "Long Turn", part2Avg, Modifier.weight(1f))
                    PartSummaryTile("Part 3", "Discussion", part3Avg, Modifier.weight(1f))
                }

                // Reward & Badge Progress Banner for completing IELTS Speaking Mock Test
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = WarmGold.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WorkspacePremium,
                            contentDescription = "Reward Earned",
                            tint = WarmGold,
                            modifier = Modifier.size(24.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (report.overallBand >= 7.0) {
                                    "Mock Test & Band 7.0+ Milestone Logged! (+120 XP)"
                                } else {
                                    "IELTS Speaking Mock Milestone Logged! (+120 XP)"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Your Speaking Mock badge & goal completion % have been updated on your profile.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        OutlinedButton(
                            onClick = { onStartNextActivity("progress") },
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("examiner_report_view_badges")
                        ) {
                            Text("Badges", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        // 2. Official 4-Criterion Breakdown
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "OFFICIAL 4-CRITERION SCORES",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    RubricCriterionRow("Fluency & Coherence", report.fluencyCoherence)
                    RubricCriterionRow("Lexical Resource", report.lexicalResource)
                    RubricCriterionRow("Grammatical Range & Accuracy", report.grammaticalRange)
                    RubricCriterionRow("Pronunciation & Intelligibility", report.pronunciation)
                }
            }
        }

        // 3. Real-Time Audio & Pronunciation Profile
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.GraphicEq,
                            contentDescription = null,
                            tint = TerracottaAccent,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "ACOUSTIC DELIVERY & EXAMINER VERDICT",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = report.audioDeliverySummary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Text(
                            text = report.examinerVerdict,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        // 4. Key Strengths & Priority Upgrades
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = MasteryEmerald.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, MasteryEmerald.copy(alpha = 0.3f))
                ) {
                    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                        Box(
                            modifier = Modifier
                                .width(5.dp)
                                .fillMaxHeight()
                                .background(MasteryEmerald)
                        )
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MasteryEmerald, modifier = Modifier.size(18.dp))
                                Text("KEY STRENGTHS", style = MaterialTheme.typography.labelMedium, color = MasteryEmerald, fontWeight = FontWeight.Bold)
                            }
                            report.topStrengths.forEach { itemText ->
                                Text("• $itemText", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = CautionAmber.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, CautionAmber.copy(alpha = 0.35f))
                ) {
                    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                        Box(
                            modifier = Modifier
                                .width(5.dp)
                                .fillMaxHeight()
                                .background(CautionAmber)
                        )
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.TrendingUp, contentDescription = null, tint = CautionAmber, modifier = Modifier.size(18.dp))
                                Text("BAND-BOOSTING UPGRADES", style = MaterialTheme.typography.labelMedium, color = CautionAmber, fontWeight = FontWeight.Bold)
                            }
                            report.priorityUpgrades.forEach { itemText ->
                                Text("• $itemText", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }
        }

        // 5. Turn-by-Turn Exam Transcript & Real-Time Audio Log
        item {
            Text(
                text = "TURN-BY-TURN AUDIO TRANSCRIPT LOG",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(turns) { rec ->
            val avgTurn = (rec.evaluation.fluencyBand + rec.evaluation.lexicalBand + rec.evaluation.grammarBand + rec.evaluation.pronunciationBand) / 4.0
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = rec.stage.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            if (rec.usedDirectAudio) {
                                Icon(
                                    imageVector = Icons.Rounded.Mic,
                                    contentDescription = "Direct audio evaluated",
                                    tint = TerracottaAccent,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = String.format("Est %.1f · %ds", avgTurn, rec.durationSeconds),
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = "\"${rec.evaluation.transcript}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TurnCriterionMiniBadge("F", rec.evaluation.fluencyBand)
                        TurnCriterionMiniBadge("L", rec.evaluation.lexicalBand)
                        TurnCriterionMiniBadge("G", rec.evaluation.grammarBand)
                        TurnCriterionMiniBadge("P", rec.evaluation.pronunciationBand)
                        Spacer(modifier = Modifier.weight(1f))
                        Surface(
                            shape = CircleShape,
                            color = if (rec.evaluation.fillerCount <= 2) MasteryEmerald.copy(alpha = 0.12f) else CautionAmber.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "${rec.evaluation.fillerCount} fillers",
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = if (rec.evaluation.fillerCount <= 2) MasteryEmerald else CautionAmber,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = "Audio & delivery: ${rec.evaluation.acousticPronunciationNotes}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // 6. Post-Exam Actions
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = { onStartNextActivity(report.recommendedNextRoute) },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("examiner_report_next_cta")
                ) {
                    Text("Next: ${report.recommendedNextTitle}")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
                OutlinedButton(
                    onClick = onRetakeExam,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("examiner_retake_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Start Another Mock Test")
                }
            }
        }

        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
private fun PartSummaryTile(
    title: String,
    subtitle: String,
    averageBand: Double?,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(title, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(
                text = averageBand?.let { String.format("%.1f", it) } ?: "—",
                style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun TurnCriterionMiniBadge(letter: String, score: Double) {
    val color = when {
        score >= 7.0 -> MasteryEmerald
        score >= 6.0 -> OxfordTeal
        else -> CautionAmber
    }
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.12f)
    ) {
        Text(
            text = "$letter ${String.format("%.1f", score)}",
            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
            color = color,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}
