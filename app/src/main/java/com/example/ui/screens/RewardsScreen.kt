package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.BadgeCategory
import com.example.data.model.RewardBadge
import com.example.data.model.RewardsEngine
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.OxfordTealLight
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.TerracottaLight
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmGoldSoft
import com.example.ui.theme.WarmSandContainer

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RewardsScreen(
    profile: LearnerProfileEntity,
    sessions: List<PracticeSessionEntity>,
    vocabCards: List<VocabCardEntity>,
    weaknesses: List<WeaknessRecordEntity>,
    onNavigateRoute: (String) -> Unit,
    onBack: () -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    val summary = remember(profile, sessions, vocabCards, weaknesses) {
        RewardsEngine.evaluateProfileRewards(
            profile = profile,
            sessions = sessions,
            vocabCards = vocabCards,
            weaknesses = weaknesses
        )
    }

    var showAllBadges by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf(BadgeCategory.ALL) }
    var inspectedBadge by remember { mutableStateOf<RewardBadge?>(null) }

    val displayedBadges = remember(summary.badges, showAllBadges, selectedCategory) {
        val base = when (selectedCategory) {
            BadgeCategory.ALL -> summary.badges
            BadgeCategory.EARNED -> summary.badges.filter { it.isUnlocked }
            else -> summary.badges.filter { it.category == selectedCategory }
        }
        if (showAllBadges) base else base.take(3)
    }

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
            item {
                AtelierSubpageHeader(
                    title = "IELTS Honors Rank",
                    subtitle = "Your achievements",
                    onBack = onBack
                )
            }

            // Hero Notebook Card ("PROUD OF YOU")
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(174.dp)
                        .testTag("profile_rewards_hero"),
                    shape = RoundedCornerShape(24.dp),
                    color = OxfordTealDeep,
                    shadowElevation = 5.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_study),
                            contentDescription = stringResource(R.string.cd_hero_banner),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            OxfordTealDeep.copy(alpha = 0.78f),
                                            OxfordTealDeep.copy(alpha = 0.25f),
                                            Color.Transparent
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            AtelierTagPill(
                                text = "IELTS HONORS RANK",
                                isGold = true,
                                onDarkSurface = true
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "PROUD OF YOU",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = "${summary.currentRankTitle} · ${summary.earnedBadgeCount}/${summary.badges.size} badges earned",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFF3EFE4)
                                )
                            }
                        }
                    }
                }
            }

            // ACHIEVEMENT BADGES Card
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialSectionHeader(
                        title = "ACHIEVEMENT BADGES",
                        actionLabel = if (showAllBadges) "Show top 3" else "View all",
                        onActionClick = { showAllBadges = !showAllBadges }
                    )

                    if (showAllBadges) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            BadgeCategory.entries.forEach { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(cat.label) },
                                    modifier = Modifier.testTag("badge_filter_${cat.name.lowercase()}")
                                )
                            }
                        }
                    }

                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            displayedBadges.chunked(3).forEach { rowBadges ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    rowBadges.forEachIndexed { idx, badge ->
                                        val circleColor = when (idx % 3) {
                                            0 -> if (isDark) Color(0xFF332D19) else WarmGoldSoft
                                            1 -> if (isDark) Color(0xFF1A342C) else OxfordTealLight
                                            else -> if (isDark) Color(0xFF36221A) else TerracottaLight
                                        }
                                        val tint = when (idx % 3) {
                                            0 -> if (isDark) WarmGold else Color(0xFFB58A3E)
                                            1 -> if (isDark) Color(0xFF7BE0CA) else OxfordTeal
                                            else -> TerracottaAccent
                                        }
                                        val glyph = when (idx % 3) {
                                            0 -> Icons.Rounded.AutoAwesome
                                            1 -> Icons.Rounded.Check
                                            else -> Icons.AutoMirrored.Rounded.TrendingUp
                                        }
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(14.dp))
                                                .clickable { inspectedBadge = badge }
                                                .padding(vertical = 4.dp)
                                                .testTag("badge_card_${badge.id}"),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = if (badge.isUnlocked) circleColor else WarmSandContainer.copy(alpha = 0.55f),
                                                modifier = Modifier.size(64.dp)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    Icon(
                                                        imageVector = glyph,
                                                        contentDescription = badge.title,
                                                        tint = if (badge.isUnlocked) tint else MaterialTheme.colorScheme.onSurfaceVariant,
                                                        modifier = Modifier.size(24.dp)
                                                    )
                                                }
                                            }
                                            Text(
                                                text = badge.title,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                textAlign = TextAlign.Center,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                    repeat((3 - rowBadges.size).coerceAtLeast(0)) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // MILESTONE TIMELINE Card
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialSectionHeader(title = "MILESTONE TIMELINE")

                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            val firstPendingIdx = summary.milestones.indexOfFirst { !it.isCompleted }
                            summary.milestones.forEachIndexed { idx, milestone ->
                                val isCompleted = milestone.isCompleted
                                val isActive = idx == firstPendingIdx
                                val dotColor = when {
                                    isCompleted -> MaterialTheme.colorScheme.primary
                                    isActive -> WarmGold
                                    else -> if (isDark) Color(0xFF284045) else WarmSandContainer
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Surface(
                                            shape = CircleShape,
                                            color = dotColor,
                                            border = if (!isCompleted && !isActive) {
                                                BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                            } else null,
                                            modifier = Modifier.size(20.dp)
                                        ) {}
                                        if (idx < summary.milestones.lastIndex) {
                                            Box(
                                                modifier = Modifier
                                                    .width(2.dp)
                                                    .height(34.dp)
                                                    .background(MaterialTheme.colorScheme.outlineVariant)
                                            )
                                        }
                                    }

                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(bottom = if (idx < summary.milestones.lastIndex) 12.dp else 0.dp),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Text(
                                            text = milestone.title,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontFamily = FrauncesFontFamily,
                                                fontWeight = FontWeight.Medium
                                            ),
                                            color = if (isCompleted || isActive) {
                                                MaterialTheme.colorScheme.onSurface
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            }
                                        )
                                        Text(
                                            text = when {
                                                isCompleted -> "Unlocked · Tier ${milestone.level}"
                                                isActive -> "Next milestone · ${milestone.requirementLabel}"
                                                else -> "Coming up · ${milestone.requirementLabel}"
                                            },
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isActive) WarmGold else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Midnight Forest XP & Next Milestone Hero Card
            item {
                AtelierDarkHeroCard {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "TOTAL XP",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 0.9.sp,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFB5C8C4)
                            )
                            Text(
                                text = "${summary.totalXp}",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = Color(0xFFFAF7ED)
                            )
                        }
                        Column(
                            horizontalAlignment = Alignment.Start,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "NEXT MILESTONE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 0.9.sp,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFB5C8C4)
                            )
                            Text(
                                text = summary.nextMilestoneTitle ?: "All Mastered",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFFFAF7ED)
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }

    inspectedBadge?.let { badge ->
        AlertDialog(
            onDismissRequest = { inspectedBadge = null },
            title = { Text(badge.title, fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AtelierTagPill(text = "${badge.tier.label} · +${badge.tier.xpReward} XP")
                    Text(
                        text = badge.criteriaText,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                    LinearProgressIndicator(
                        progress = { badge.progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(CircleShape),
                        color = if (badge.isUnlocked) MasteryEmerald else MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (badge.isUnlocked) "Unlocked!" else "Progress: ${badge.progressLabel}",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (badge.isUnlocked) MasteryEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                if (!badge.isUnlocked && badge.category == BadgeCategory.MOCK_TESTS) {
                    Button(
                        onClick = {
                            inspectedBadge = null
                            onNavigateRoute("examiner_simulator")
                        }
                    ) {
                        Text("Start Mock Test")
                    }
                } else {
                    TextButton(onClick = { inspectedBadge = null }) {
                        Text("Close")
                    }
                }
            }
        )
    }
}
