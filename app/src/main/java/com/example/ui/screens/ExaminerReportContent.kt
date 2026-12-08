package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ai.ExaminerFinalReport
import com.example.data.ai.ExaminerTopicPack
import com.example.data.ai.ExaminerTurnRecord
import com.example.data.local.LearnerProfileEntity
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.BandArcGauge
import com.example.ui.components.RubricCriterionRow
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold

@Composable
fun ExaminerReportContent(
    profile: LearnerProfileEntity,
    topicPack: ExaminerTopicPack,
    report: ExaminerFinalReport,
    turns: List<ExaminerTurnRecord>,
    onStartNextActivity: (String) -> Unit,
    onRetakeExam: () -> Unit,
    onBack: () -> Unit = onRetakeExam
) {
    val foundationTitle = when {
        report.overallBand >= 8.0 -> "Commanding fluency"
        report.overallBand >= 7.0 -> "A clear foundation"
        report.overallBand >= 6.0 -> "Steady momentum"
        else -> "Growing confidence"
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Subpage Header (Mockup 16)
        item {
            AtelierSubpageHeader(
                title = "Mock Band Report",
                subtitle = "Review your performance",
                onBack = onBack,
                backTestTag = "report_back_button"
            )
        }

        // 2. ILLUSTRATIVE AI ESTIMATE Pill + Disclaimer (Mockup 16)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                AtelierTagPill(text = "ILLUSTRATIVE AI ESTIMATE")
                Text(
                    text = stringResource(R.string.not_official_ielts_score),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 3. Midnight Forest OVERALL BAND ESTIMATE Hero Card with Gold Arc Gauge (Mockup 16)
        item {
            AtelierDarkHeroCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "OVERALL BAND ESTIMATE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 1.0.sp,
                            fontSize = 10.sp
                        ),
                        color = Color(0xFFD5C48D)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BandArcGauge(
                            currentBand = report.overallBand,
                            targetBand = 0.0,
                            size = 114.dp,
                            onDarkSurface = true
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = foundationTitle,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = Color(0xFFFAF7ED)
                            )
                            Text(
                                text = report.examinerVerdict.ifBlank {
                                    "Strong ideas and a confident pace. Focus next on precision and cohesion."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFD5E1DE)
                            )
                        }
                    }
                }
            }
        }

        // 4. OFFICIAL 4-CRITERION SCORES Card (Mockup 16)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "OFFICIAL 4-CRITERION SCORES",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 1.0.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        RubricCriterionRow("Fluency & Coherence", report.fluencyCoherence)
                        RubricCriterionRow("Lexical Resource", report.lexicalResource)
                        RubricCriterionRow("Grammatical Range", report.grammaticalRange)
                        RubricCriterionRow("Pronunciation", report.pronunciation)
                    }
                }
            }
        }

        // 5. Two-Column KEY STRENGTHS & PRIORITY FOCUS Cards (Mockup 16)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AtelierCard(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "KEY STRENGTHS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.8.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        report.topStrengths.take(3).forEach { s ->
                            Text(
                                text = s,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
                AtelierCard(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "PRIORITY FOCUS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.8.sp,
                                fontSize = 10.sp
                            ),
                            color = TerracottaAccent
                        )
                        report.priorityUpgrades.take(3).forEach { u ->
                            Text(
                                text = u,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // 6. Start Another Mock Test Primary Emerald CTA (Mockup 16)
        item {
            Button(
                onClick = onRetakeExam,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("examiner_retake_button")
            ) {
                Text("Start Another Mock Test", style = MaterialTheme.typography.titleSmall)
            }
        }

        // 7. Milestone & Next Activity + Transcript Details below the fold
        item {
            AtelierCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.WorkspacePremium, contentDescription = null, tint = WarmGold, modifier = Modifier.size(22.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("IELTS Speaking Mock Logged (+120 XP)", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = "Target: ${String.format("%.1f", profile.targetSpeakingBand)} · ${topicPack.theme}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedButton(
                        onClick = { onStartNextActivity("rewards") },
                        modifier = Modifier.testTag("examiner_report_view_badges")
                    ) {
                        Text("Rewards", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        if (turns.isNotEmpty()) {
            item {
                Text(
                    text = "TURN-BY-TURN AUDIO LOG (${turns.size})",
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            items(turns, key = { "${it.stage.name}_${it.examinerPrompt.hashCode()}" }) { rec ->
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = rec.stage.label.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "“${rec.evaluation.transcript}”",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = rec.evaluation.acousticPronunciationNotes,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            OutlinedButton(
                onClick = { onStartNextActivity(report.recommendedNextRoute) },
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("examiner_report_next_cta")
            ) {
                Text("Next: ${report.recommendedNextTitle}")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
            }
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}
