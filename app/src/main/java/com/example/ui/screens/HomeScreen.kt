package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.AdaptiveEngine
import com.example.data.model.CurriculumSkillTree
import com.example.data.model.IeltsTrack
import com.example.data.model.RewardsEngine
import com.example.data.model.TeachingMode
import com.example.ui.components.BandArcGauge
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.HomeMascotGoalCard
import com.example.ui.components.TeachingModeSelector
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold

@Composable
fun HomeScreen(
    profile: LearnerProfileEntity,
    vocabCards: List<VocabCardEntity>,
    weaknesses: List<WeaknessRecordEntity>,
    recentSessions: List<PracticeSessionEntity> = emptyList(),
    onSelectTeachingMode: (TeachingMode) -> Unit,
    onOpenCompanionGuide: () -> Unit = {},
    onNavigateRoute: (String) -> Unit
) {
    val goalSnapshot = RewardsEngine.computeGoalSnapshot(
        profile = profile,
        sessions = recentSessions,
        vocabCards = vocabCards,
        weaknesses = weaknesses
    )
    val dueVocabCount = goalSnapshot.dueVocabCount
    val topWeakness = weaknesses.firstOrNull()
    val adaptiveRec = AdaptiveEngine.evaluatePerformance(profile.recentSuccessRate, topWeakness?.category)
    val currentMode = TeachingMode.fromName(profile.teachingMode)
    val track = IeltsTrack.fromName(profile.ieltsTrack)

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
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // 1. Editorial Greeting Header & Streak Pill
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${track.displayName.uppercase()} · ${profile.examDateLabel.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Welcome back, ${profile.name}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, TerracottaAccent.copy(alpha = 0.35f)),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = TerracottaAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "${profile.currentStreakDays}d streak",
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // 2. Signature Band Readiness Hero Card with Animated Radial BandArcGauge
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    color = OxfordTealDeep,
                    shadowElevation = 8.dp
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_study),
                            contentDescription = stringResource(R.string.cd_hero_banner),
                            contentScale = ContentScale.Crop,
                            alpha = 0.24f,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            OxfordTealDeep.copy(alpha = 0.94f),
                                            OxfordTeal.copy(alpha = 0.84f),
                                            OxfordTealBright.copy(alpha = 0.72f)
                                        )
                                    )
                                )
                        )
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Surface(
                                        shape = CircleShape,
                                        color = WarmGold.copy(alpha = 0.20f),
                                        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.45f))
                                    ) {
                                        Text(
                                            text = "LEVEL ${profile.skillTreeLevel} · ${profile.dailyStudyMinutes}M / DAY",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFFFFE5B4),
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "IELTS Readiness",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = Color.White
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Aiming for Band ${String.format("%.1f", profile.targetOverallBand)} across all 4 modules.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.82f)
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = stringResource(R.string.not_official_ielts_score),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFB5E6DC)
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                BandArcGauge(
                                    currentBand = profile.estimatedOverallBand,
                                    targetBand = profile.targetOverallBand,
                                    size = 118.dp,
                                    onDarkSurface = true
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                MiniBandChip("Speak", profile.estSpeakingBand, Modifier.weight(1f))
                                MiniBandChip("Write", profile.estWritingBand, Modifier.weight(1f))
                                MiniBandChip("Read", profile.estReadingBand, Modifier.weight(1f))
                                MiniBandChip("Listen", profile.estListeningBand, Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // 2b. Lumi Study Companion — Goal-Driven Mood, Navigation & Reminders Card
            item {
                HomeMascotGoalCard(
                    profile = profile,
                    goalSnapshot = goalSnapshot,
                    topWeaknessCategory = topWeakness?.category,
                    onOpenGuide = onOpenCompanionGuide,
                    onStartMockTest = { onNavigateRoute("examiner_simulator") }
                )
            }

            // 3. Psychological Coaching Mode Selector
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Coaching Mode",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = currentMode.displayName,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    TeachingModeSelector(
                        selectedMode = currentMode,
                        onSelect = onSelectTeachingMode
                    )
                    Text(
                        text = currentMode.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 4. Adaptive Optimal Difficulty Card (Section 2.3)
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)),
                    shadowElevation = 3.dp
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        Brush.linearGradient(
                                            listOf(OxfordTeal, OxfordTealBright)
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Psychology,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = adaptiveRec.zoneLabel.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = adaptiveRec.actionTitle,
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = adaptiveRec.actionRationale,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Button(
                            onClick = { onNavigateRoute(adaptiveRec.targetRoute) },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("home_adaptive_cta")
                        ) {
                            Text("Start Recommended Session")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            // 5. Core IELTS Labs 2x2 Signature Grid
            item {
                EditorialSectionHeader(
                    title = "IELTS Core Labs",
                    subtitle = "Tap any skill to launch interactive practice",
                    actionLabel = "All Labs",
                    onActionClick = { onNavigateRoute("labs") }
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        QuickLabTile(
                            icon = Icons.Rounded.Mic,
                            title = "Speaking",
                            subtitle = "Parts 1–3 · Live AI",
                            accentColor = TerracottaAccent,
                            bandText = String.format("%.1f", profile.estSpeakingBand),
                            testTag = "home_quick_speaking",
                            modifier = Modifier.weight(1f)
                        ) { onNavigateRoute("speaking_lab") }

                        QuickLabTile(
                            icon = Icons.Rounded.EditNote,
                            title = "Writing",
                            subtitle = "Tasks 1 & 2 · Revision",
                            accentColor = SlateIndigo,
                            bandText = String.format("%.1f", profile.estWritingBand),
                            testTag = "home_quick_writing",
                            modifier = Modifier.weight(1f)
                        ) { onNavigateRoute("writing_studio") }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        QuickLabTile(
                            icon = Icons.Rounded.MenuBook,
                            title = "Reading",
                            subtitle = "TFNG & Evidence",
                            accentColor = MasteryEmerald,
                            bandText = String.format("%.1f", profile.estReadingBand),
                            testTag = "home_quick_reading",
                            modifier = Modifier.weight(1f)
                        ) { onNavigateRoute("reading_lab") }

                        QuickLabTile(
                            icon = Icons.Rounded.Headphones,
                            title = "Listening",
                            subtitle = "Accents & Drills",
                            accentColor = WarmGold,
                            bandText = String.format("%.1f", profile.estListeningBand),
                            testTag = "home_quick_listening",
                            modifier = Modifier.weight(1f)
                        ) { onNavigateRoute("listening_lab") }
                    }
                }
            }

            // 6. Today's Interleaved Practice Queue
            item {
                EditorialSectionHeader(
                    title = "Today's Interleaved Focus",
                    subtitle = "Memory spacing, weakness drills & live tutor"
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ActionQueueCard(
                        icon = Icons.Rounded.Gavel,
                        accent = TerracottaAccent,
                        badge = "TIMED MOCK · LIVE AUDIO",
                        title = "IELTS Examiner Simulator",
                        subtitle = "Timed Parts 1–3 interview with on-device voice & acoustic evaluation",
                        testTag = "home_card_examiner_simulator",
                        onClick = { onNavigateRoute("examiner_simulator") }
                    )
                    ActionQueueCard(
                        icon = Icons.Rounded.Bolt,
                        accent = WarmGold,
                        badge = "$dueVocabCount DUE NOW",
                        title = "Spaced Repetition Memory Lab",
                        subtitle = "Active recall across Day 1 · 3 · 7 · 14 · 30 intervals",
                        testTag = "home_card_memory",
                        onClick = { onNavigateRoute("memory") }
                    )
                    if (topWeakness != null) {
                        ActionQueueCard(
                            icon = Icons.Rounded.School,
                            accent = TerracottaAccent,
                            badge = "${topWeakness.masteryPercent}% MASTERY",
                            title = "Fix Weakness: ${topWeakness.category}",
                            subtitle = "Observed ${topWeakness.occurrences}× · \"${topWeakness.exampleMistake}\"",
                            testTag = "home_card_weakness",
                            onClick = { onNavigateRoute("grammar_engine") }
                        )
                    }
                    ActionQueueCard(
                        icon = Icons.Rounded.AutoAwesome,
                        accent = OxfordTeal,
                        badge = "LIVE COACH",
                        title = "Ask Personal AI Tutor",
                        subtitle = "Streaming strategy & feedback tailored to your profile",
                        testTag = "home_card_tutor",
                        onClick = { onNavigateRoute("personal_tutor") }
                    )
                    ActionQueueCard(
                        icon = Icons.Rounded.MenuBook,
                        accent = WarmGold,
                        badge = "WIKTIONARY · বাংলা · OFFLINE",
                        title = "Smart Dictionary",
                        subtitle = "Look up IPA audio, synonyms, Bengali meaning & IELTS practice",
                        testTag = "home_card_dictionary",
                        onClick = { onNavigateRoute("smart_dictionary") }
                    )
                }
            }

            // 7. Connected 5-Level Skill Tree
            item {
                EditorialSectionHeader(
                    title = "Connected Skill Tree",
                    subtitle = "Mastery progression from foundations to exam readiness"
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(CurriculumSkillTree) { node ->
                        val isCompleted = node.level < profile.skillTreeLevel
                        val isCurrent = node.level == profile.skillTreeLevel
                        Surface(
                            modifier = Modifier.width(220.dp),
                            shape = RoundedCornerShape(22.dp),
                            color = if (isCurrent) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                if (isCurrent) 1.5.dp else 1.dp,
                                if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                            ),
                            shadowElevation = if (isCurrent) 4.dp else 1.dp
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
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isCurrent) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                        )
                                    }
                                    if (isCompleted) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Completed",
                                            tint = MasteryEmerald,
                                            modifier = Modifier.size(19.dp)
                                        )
                                    } else if (isCurrent) {
                                        Text(
                                            text = "IN PROGRESS",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TerracottaAccent
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(node.title, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = node.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(10.dp))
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

            item { Spacer(modifier = Modifier.height(78.dp)) }
        }
    }
}

@Composable
private fun MiniBandChip(label: String, score: Double, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = Color.White.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.80f)
            )
            Text(
                text = String.format("%.1f", score),
                style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ActionQueueCard(
    icon: ImageVector,
    accent: Color,
    badge: String,
    title: String,
    subtitle: String,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = accent.copy(alpha = 0.14f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.padding(11.dp).size(22.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall,
                    color = accent
                )
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun QuickLabTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accentColor: Color,
    bandText: String,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.24f)),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = accentColor.copy(alpha = 0.14f)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.padding(8.dp).size(20.dp)
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceContainer
                ) {
                    Text(
                        text = bandText,
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
