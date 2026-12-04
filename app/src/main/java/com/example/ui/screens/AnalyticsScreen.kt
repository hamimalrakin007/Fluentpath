package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.IeltsTrack
import com.example.data.model.RewardsEngine
import com.example.ui.components.BandArcGauge
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.ProfileRewardsSection
import com.example.ui.components.RubricCriterionRow
import com.example.ui.components.SkillRadarChart
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnalyticsScreen(
    profile: LearnerProfileEntity,
    sessions: List<PracticeSessionEntity>,
    vocabCards: List<VocabCardEntity> = emptyList(),
    weaknesses: List<WeaknessRecordEntity>,
    onUpdateConfidence: (Int) -> Unit,
    onSaveStudySettings: (IeltsTrack, Double, Int, String, String) -> Unit,
    onNavigateRoute: (String) -> Unit = {}
) {
    var editTrack by remember(profile.ieltsTrack) { mutableStateOf(IeltsTrack.fromName(profile.ieltsTrack)) }
    var editTarget by remember(profile.targetOverallBand) { mutableDoubleStateOf(profile.targetOverallBand) }
    var editMinutes by remember(profile.dailyStudyMinutes) { mutableIntStateOf(profile.dailyStudyMinutes) }
    var editExamDate by remember(profile.examDateLabel) { mutableStateOf(profile.examDateLabel) }
    var editLang by remember(profile.explanationLanguage) { mutableStateOf("English") }
    var savedBanner by remember { mutableStateOf(false) }

    val rewardsSummary = remember(profile, sessions, vocabCards, weaknesses) {
        RewardsEngine.evaluateProfileRewards(
            profile = profile,
            sessions = sessions,
            vocabCards = vocabCards,
            weaknesses = weaknesses
        )
    }

    val confidenceLabels = listOf(
        1 to "Anxious",
        2 to "Cautious",
        3 to "Steady",
        4 to "Confident",
        5 to "Exam-Ready"
    )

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
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                EditorialSectionHeader(
                    title = "Profile, Badges & Progress",
                    subtitle = "${profile.totalMinutesStudied} total study mins · ${sessions.size} logged sessions"
                )
            }

            // Visual Rewards Showcase: Rank, Badges Vault & Milestones Roadmap
            item {
                ProfileRewardsSection(
                    summary = rewardsSummary,
                    onNavigateRoute = onNavigateRoute
                )
            }

            // 4-Skill Visual Radar + Overall Radial Band Gauge Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)),
                    shadowElevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("OVERALL TRAJECTORY", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "IELTS Profile",
                                    style = MaterialTheme.typography.headlineSmall
                                )
                                Text(
                                    text = stringResource(R.string.not_official_ielts_score),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            BandArcGauge(
                                currentBand = profile.estimatedOverallBand,
                                targetBand = profile.targetOverallBand,
                                size = 104.dp,
                                onDarkSurface = false
                            )
                        }

                        SkillRadarChart(
                            speaking = profile.estSpeakingBand,
                            writing = profile.estWritingBand,
                            reading = profile.estReadingBand,
                            listening = profile.estListeningBand,
                            targetBand = profile.targetOverallBand
                        )

                        RubricCriterionRow("Speaking", profile.estSpeakingBand)
                        RubricCriterionRow("Writing", profile.estWritingBand)
                        RubricCriterionRow("Reading", profile.estReadingBand)
                        RubricCriterionRow("Listening", profile.estListeningBand)
                    }
                }
            }

            // Metacognition: Confidence Reflection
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
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("METACOGNITION CHECK-IN", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                        Text("Speaking & Exam Confidence", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Tracking how confident you feel helps FluentPath balance scaffolding and exam pressure.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            confidenceLabels.forEach { (level, label) ->
                                FilterChip(
                                    selected = profile.confidenceRating == level,
                                    onClick = { onUpdateConfidence(level) },
                                    label = { Text("$level · $label") },
                                    modifier = Modifier.testTag("confidence_chip_$level")
                                )
                            }
                        }
                    }
                }
            }

            // Persistent Weaknesses Snapshot
            item {
                EditorialSectionHeader(
                    title = "Tracked Weakness Patterns",
                    subtitle = "Automatically extracted across Speaking, Writing & Reading"
                )
            }
            items(weaknesses.take(4), key = { it.id }) { w ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shadowElevation = 1.dp
                ) {
                    Row(
                        modifier = Modifier.padding(15.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(w.category, style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = "${w.skillDomain} · Observed ${w.occurrences}×",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "${w.masteryPercent}%",
                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            // Recent Activity History
            item {
                EditorialSectionHeader(title = "Recent Study Sessions")
            }
            items(sessions.take(6), key = { it.id }) { s ->
                val modColor = when (s.module) {
                    "Speaking" -> TerracottaAccent
                    "Writing" -> SlateIndigo
                    "Reading" -> MasteryEmerald
                    "Listening" -> WarmGold
                    else -> MaterialTheme.colorScheme.primary
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shadowElevation = 1.dp
                ) {
                    Row(
                        modifier = Modifier.padding(15.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${s.module.uppercase()} · ${s.durationMinutes} MIN", style = MaterialTheme.typography.labelSmall, color = modColor)
                            Text(s.title, style = MaterialTheme.typography.titleSmall)
                            Text(s.summaryNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = modColor.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = s.estimatedBand?.let { String.format("%.1f", it) } ?: "${s.accuracyPercent}%",
                                style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = modColor,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            // Profile & Study Settings
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Learner Profile Settings", style = MaterialTheme.typography.titleMedium)

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            IeltsTrack.entries.forEach { t ->
                                FilterChip(
                                    selected = editTrack == t,
                                    onClick = { editTrack = t; savedBanner = false },
                                    label = { Text(t.displayName) }
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Target Overall Band", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                text = String.format("%.1f", editTarget),
                                style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Slider(
                            value = editTarget.toFloat(),
                            onValueChange = {
                                editTarget = (it * 2f).roundToInt() / 2.0
                                savedBanner = false
                            },
                            valueRange = 5.0f..9.0f,
                            steps = 7
                        )

                        Text("Daily Study Time", style = MaterialTheme.typography.bodyMedium)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(15, 25, 30, 45, 60).forEach { m ->
                                FilterChip(
                                    selected = editMinutes == m,
                                    onClick = { editMinutes = m; savedBanner = false },
                                    label = { Text("${m}m") }
                                )
                            }
                        }

                        Text("Explanation Language", style = MaterialTheme.typography.bodyMedium)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("English").forEach { lang ->
                                FilterChip(
                                    selected = editLang == lang,
                                    onClick = { editLang = lang; savedBanner = false },
                                    label = { Text(lang) }
                                )
                            }
                        }

                        Button(
                            onClick = {
                                onSaveStudySettings(editTrack, editTarget, editMinutes, editExamDate, editLang)
                                savedBanner = true
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("settings_save_button")
                        ) {
                            Text(if (savedBanner) "Profile Saved" else "Save Profile Changes")
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(78.dp)) }
        }
    }
}
