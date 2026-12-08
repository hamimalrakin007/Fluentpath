package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.local.WritingDraftEntity
import com.example.data.model.CurriculumSkillTree
import com.example.data.model.RewardsEngine
import com.example.ui.components.AtelierBrandHeader
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.BandArcGauge
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.RubricCriterionRow
import com.example.ui.components.SkillRadarChart
import com.example.ui.components.TaskCompletionVisualizationCard
import com.example.ui.components.computeRealtimeCatalogProgress
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.WarmGold
import java.util.Calendar
import java.util.Locale
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnalyticsScreen(
    profile: LearnerProfileEntity,
    sessions: List<PracticeSessionEntity>,
    writingDrafts: List<WritingDraftEntity> = emptyList(),
    vocabCards: List<VocabCardEntity> = emptyList(),
    weaknesses: List<WeaknessRecordEntity>,
    onUpdateConfidence: (Int) -> Unit,
    onNavigateRoute: (String) -> Unit = {}
) {
    val rewardsSummary = remember(profile, sessions, vocabCards, weaknesses) {
        RewardsEngine.evaluateProfileRewards(
            profile = profile,
            sessions = sessions,
            vocabCards = vocabCards,
            weaknesses = weaknesses
        )
    }

    var trackFilter by rememberSaveable { mutableIntStateOf(0) } // 0 = All (180), 1 = Academic (90), 2 = General (90)
    var selectedSkillId by rememberSaveable { mutableStateOf("listening") }

    val catalogProgress = remember(sessions, writingDrafts) {
        computeRealtimeCatalogProgress(
            sessions = sessions,
            writingDrafts = writingDrafts
        )
    }
    val filteredDone = catalogProgress.skills.sumOf { it.completedForFilter(trackFilter) }
    val filteredTotal = catalogProgress.skills.sumOf { it.totalForFilter(trackFilter) }.coerceAtLeast(1)
    val completionPctExact = (filteredDone.toFloat() / filteredTotal.toFloat()) * 100f
    val formattedCompletionPct = when {
        filteredDone == 0 -> "0%"
        completionPctExact < 10f -> String.format(Locale.US, "%.1f%%", completionPctExact)
        else -> "${completionPctExact.roundToInt()}%"
    }
    val recommendedNextSkill = remember(catalogProgress, trackFilter) {
        catalogProgress.skills.minByOrNull { it.rateForFilter(trackFilter) } ?: catalogProgress.skills.first()
    }

    // Aggregate actual study minutes per weekday (Mon..Sun) over the last 7 days
    val weeklyActivity = remember(sessions, profile.dailyStudyMinutes) {
        val labels = listOf("M", "T", "W", "T", "F", "S", "S")
        val buckets = IntArray(7)
        val weekAgo = System.currentTimeMillis() - 7L * 86_400_000L
        val cal = Calendar.getInstance()
        sessions.filter { it.timestampMs >= weekAgo }.forEach { s ->
            cal.timeInMillis = s.timestampMs
            val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK) // Sun=1, Mon=2..Sat=7
            val idx = (dayOfWeek + 5) % 7
            buckets[idx] += s.durationMinutes.coerceAtLeast(1)
        }
        val activeDays = buckets.count { it > 0 }
        val maxVal = (buckets.maxOrNull() ?: 1).coerceAtLeast(profile.dailyStudyMinutes.coerceAtLeast(20))
        val fractions = buckets.map { mins ->
            if (mins == 0) 0.06f else (mins.toFloat() / maxVal.toFloat()).coerceIn(0.20f, 1f)
        }
        labels.zip(fractions) to activeDays
    }

    val confidenceLabels = listOf(
        1 to "Anxious",
        2 to "Cautious",
        3 to "Steady",
        4 to "Confident",
        5 to "Exam-Ready"
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // 1. Header matching Mockup 17
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AtelierBrandHeader(
                        title = "Progress",
                        subtitle = "Your learning analytics",
                        trailingContent = {
                            IconButton(
                                onClick = { onNavigateRoute("rewards") },
                                modifier = Modifier.testTag("progress_open_rewards")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MoreHoriz,
                                    contentDescription = "View IELTS Honors Rank & badges",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Your progress",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 28.sp
                            ),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Small sessions add up to real momentum.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 2. Dark Hero Card ("OVERALL GOAL COMPLETION") integrated with real-time completion analytics
            item {
                val targetFill = if (filteredDone == 0) 0f else (filteredDone.toFloat() / filteredTotal.toFloat()).coerceIn(0.025f, 1f)
                val animatedGoalFill by animateFloatAsState(
                    targetValue = targetFill,
                    animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
                    label = "heroGoalBar"
                )
                val activeDays = weeklyActivity.second
                val remainingTodayMins = (profile.dailyStudyMinutes - catalogProgress.totalMinutesToday).coerceAtLeast(0)
                val heroTitle = when (trackFilter) {
                    1 -> "ACADEMIC GOAL COMPLETION"
                    2 -> "GENERAL GOAL COMPLETION"
                    else -> "OVERALL GOAL COMPLETION"
                }

                AtelierDarkHeroCard(
                    onClick = { onNavigateRoute("rewards") },
                    modifier = Modifier.testTag("progress_goal_hero")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = heroTitle,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 1.1.sp,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFB5C8C4)
                            )
                            Text(
                                text = "$filteredDone/$filteredTotal TASKS",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFF3DE9A)
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = formattedCompletionPct,
                                style = MaterialTheme.typography.displayMedium.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 42.sp
                                ),
                                color = Color(0xFFFAF7ED)
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "$activeDays of 7 days · ${catalogProgress.completedTodayCount} today",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = if (remainingTodayMins == 0) {
                                        "Daily ${profile.dailyStudyMinutes}m goal reached (${catalogProgress.totalMinutesToday}m today)"
                                    } else {
                                        "Today: ${catalogProgress.totalMinutesToday}/${profile.dailyStudyMinutes} min · ${remainingTodayMins}m left"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (remainingTodayMins == 0) Color(0xFF86EFAC) else Color(0xFFB5C8C4)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF284D52))
                        ) {
                            if (animatedGoalFill > 0f) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(animatedGoalFill)
                                        .fillMaxHeight()
                                        .clip(CircleShape)
                                        .background(WarmGold)
                                )
                            }
                        }

                        // Real-time 3-skill mini split synced with the live chart below
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            catalogProgress.skills.forEach { skill ->
                                val isSkillSelected = skill.id == selectedSkillId
                                val done = skill.completedForFilter(trackFilter)
                                val total = skill.totalForFilter(trackFilter)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (isSkillSelected) Color(0xFF234B50) else Color(0xFF173539),
                                    border = BorderStroke(
                                        width = if (isSkillSelected) 1.dp else 0.7.dp,
                                        color = if (isSkillSelected) Color(0xFFF3DE9A).copy(alpha = 0.65f) else Color.White.copy(alpha = 0.14f)
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { selectedSkillId = skill.id }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = skill.label,
                                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                            color = Color(0xFFB5C8C4),
                                            maxLines = 1
                                        )
                                        Text(
                                            text = "$done/$total",
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontFamily = JetBrainsMonoFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.5.sp
                                            ),
                                            color = if (done > 0) Color(0xFFF3DE9A) else Color(0xFFFAF7ED)
                                        )
                                    }
                                }
                            }
                        }

                        // Practical Next-Action CTA + Honors Shortcut
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = WarmGold,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onNavigateRoute(recommendedNextSkill.route) }
                                    .testTag("progress_hero_next_cta")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Text(
                                        text = "Next: ${recommendedNextSkill.label} (${recommendedNextSkill.completedForFilter(trackFilter)}/${recommendedNextSkill.totalForFilter(trackFilter)})",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        ),
                                        color = Color(0xFF102A2E)
                                    )
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        tint = Color(0xFF102A2E),
                                        modifier = Modifier.size(13.dp)
                                    )
                                }
                            }

                            Text(
                                text = "Honors & XP →",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFB5C8C4)
                            )
                        }
                    }
                }
            }

            // 2b. Dynamic Real-Time Completion Visualization Chart (Listening 60 · Writing 60 · Speaking 60)
            item {
                TaskCompletionVisualizationCard(
                    snapshot = catalogProgress,
                    onNavigateRoute = onNavigateRoute,
                    trackFilter = trackFilter,
                    onTrackFilterChange = { trackFilter = it },
                    selectedSkillId = selectedSkillId,
                    onSelectSkillId = { selectedSkillId = it }
                )
            }

            // 3. TOTAL XP & TOTAL STUDY MINS Two-Column Cards
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AtelierCard(
                        modifier = Modifier
                            .weight(1f)
                            .testTag("progress_total_xp_card"),
                        onClick = { onNavigateRoute("rewards") }
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "TOTAL XP",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 0.9.sp,
                                    fontSize = 10.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${rewardsSummary.totalXp}",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    AtelierCard(
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "TOTAL STUDY MINS",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 0.9.sp,
                                    fontSize = 10.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${profile.totalMinutesStudied}",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // 4. STUDY ACTIVITY 7-Day Bar Card ("See details" -> RewardsScreen)
            item {
                val isDark = LocalFluentPathDarkTheme.current
                val sageMuted = if (isDark) Color(0xFF426A5B) else Color(0xFF496A5C)
                val primaryEmerald = if (isDark) Color(0xFF7BE0CA) else OxfordTeal
                val barPalette = listOf(primaryEmerald, WarmGold, sageMuted, primaryEmerald, primaryEmerald, WarmGold, sageMuted)

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialSectionHeader(
                        title = "STUDY ACTIVITY",
                        actionLabel = "See details",
                        onActionClick = { onNavigateRoute("rewards") }
                    )

                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(118.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                weeklyActivity.first.forEachIndexed { idx, (_, frac) ->
                                    Box(
                                        modifier = Modifier
                                            .width(24.dp)
                                            .fillMaxHeight(frac)
                                            .clip(CircleShape)
                                            .background(barPalette[idx % barPalette.size])
                                    )
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                weeklyActivity.first.forEach { (dayLabel, _) ->
                                    Text(
                                        text = dayLabel,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontSize = 10.sp
                                        ),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5. RECENT SESSIONS + Tracked Weakness Patterns Card
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialSectionHeader(
                        title = "RECENT SESSIONS",
                        actionLabel = "Mock Report",
                        onActionClick = { onNavigateRoute("examiner_simulator") }
                    )

                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            val visibleSessions = sessions.take(3)
                            if (visibleSessions.isEmpty()) {
                                Text(
                                    text = "Complete a practice session in any lab to populate your activity log.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else {
                                visibleSessions.forEach { s ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = s.title,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontFamily = FrauncesFontFamily,
                                                fontWeight = FontWeight.Medium
                                            ),
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "${s.durationMinutes} min",
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontFamily = JetBrainsMonoFamily
                                            ),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }

                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(CircleShape)
                                    .clickable { onNavigateRoute("grammar_engine") }
                                    .padding(vertical = 2.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Tracked Weakness Patterns (${weaknesses.size})",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "VIEW →",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }

            // 6. 4-Skill Visual Radar & Rubric Trajectory
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "BAND TRAJECTORY",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = "4-Skill IELTS Profile",
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontFamily = FrauncesFontFamily
                                    )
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
                                size = 96.dp,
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

            // 7. Connected 5-Level Skill Tree
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    EditorialSectionHeader(
                        title = "CONNECTED SKILL TREE",
                        subtitle = "Mastery progression from foundations to exam readiness"
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.testTag("progress_connected_skill_tree")
                    ) {
                        items(CurriculumSkillTree, key = { it.level }) { node ->
                            val isCompleted = node.level < profile.skillTreeLevel
                            val isCurrent = node.level == profile.skillTreeLevel
                            AtelierCard(
                                modifier = Modifier
                                    .width(220.dp)
                                    .testTag("skill_tree_level_${node.level}"),
                                cornerRadius = 20.dp
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainer
                                        ) {
                                            Text(
                                                text = "LVL ${node.level}",
                                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                                color = if (isCurrent) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                            )
                                        }
                                        if (isCompleted) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = "Completed",
                                                tint = MasteryEmerald,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        } else if (isCurrent) {
                                            Text(
                                                text = "IN PROGRESS",
                                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                                color = WarmGold
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = node.title,
                                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = FrauncesFontFamily)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = node.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = node.keyFocus,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 8. Confidence Check-In
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "METACOGNITION CHECK-IN",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp
                            ),
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "Speaking & Exam Confidence",
                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = FrauncesFontFamily)
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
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

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
