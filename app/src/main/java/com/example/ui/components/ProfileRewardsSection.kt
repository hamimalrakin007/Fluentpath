package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.WorkspacePremium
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.BadgeCategory
import com.example.data.model.ProfileRewardsSummary
import com.example.data.model.RewardBadge
import com.example.data.model.RewardMilestone
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.WarmGold
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private val RewardsNavyDeep = Color(0xFF0E1B36)
private val RewardsNavyMid = Color(0xFF1A315E)
private val RewardsCyanGlow = Color(0xFF38E8FF)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileRewardsSection(
    summary: ProfileRewardsSummary,
    onNavigateRoute: (String) -> Unit = {}
) {
    var selectedCategory by remember { mutableStateOf(BadgeCategory.ALL) }
    var inspectedBadge by remember { mutableStateOf<RewardBadge?>(null) }
    var lumiTapCount by remember { mutableIntStateOf(0) }

    val lumiMood = remember(summary.goalSnapshot.overallPercent) {
        moodForGoalPercentage(summary.goalSnapshot.overallPercent)
    }

    val filteredBadges = remember(summary.badges, selectedCategory) {
        when (selectedCategory) {
            BadgeCategory.ALL -> summary.badges
            BadgeCategory.EARNED -> summary.badges.filter { it.isUnlocked }
            else -> summary.badges.filter { it.category == selectedCategory }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // 1. Hero Trophy, Rank & Goal-Driven Lumi Card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("profile_rewards_hero"),
            shape = RoundedCornerShape(26.dp),
            color = RewardsNavyDeep,
            border = BorderStroke(1.3.dp, lumiMood.primaryGlow.copy(alpha = 0.55f)),
            shadowElevation = 6.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(RewardsNavyDeep, RewardsNavyMid)))
                    .padding(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        LumiAnimatedMascot(
                            mood = lumiMood,
                            size = 86.dp,
                            showMoodBadge = true,
                            reactionTrigger = lumiTapCount,
                            onTap = { lumiTapCount++ },
                            modifier = Modifier.testTag("profile_rewards_lumi")
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.WorkspacePremium,
                                    contentDescription = null,
                                    tint = WarmGold,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "IELTS HONORS RANK",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFE5B4),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = summary.currentRankTitle,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Lumi is ${lumiMood.label} at ${summary.goalSnapshot.overallPercent}% goals completed",
                                style = MaterialTheme.typography.bodySmall,
                                color = lumiMood.primaryGlow
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RewardStatPill(
                            label = "Badges",
                            value = "${summary.earnedBadgeCount}/${summary.badges.size}",
                            accent = WarmGold,
                            modifier = Modifier.weight(1f)
                        )
                        RewardStatPill(
                            label = "Mocks",
                            value = "${summary.goalSnapshot.mockTestsCompleted}",
                            accent = RewardsCyanGlow,
                            modifier = Modifier.weight(1f)
                        )
                        RewardStatPill(
                            label = "Total XP",
                            value = "${summary.totalXp}",
                            accent = MasteryEmerald,
                            modifier = Modifier.weight(1f)
                        )
                        RewardStatPill(
                            label = "Goals",
                            value = "${summary.goalSnapshot.overallPercent}%",
                            accent = lumiMood.primaryGlow,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // 2. Earned & Unlockable Badge Medallions Vault
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            EditorialSectionHeader(
                title = "Achievement Badges",
                subtitle = "Tap any medallion to inspect unlock progress & XP"
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                BadgeCategory.entries.forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = {
                            val count = when (cat) {
                                BadgeCategory.ALL -> summary.badges.size
                                BadgeCategory.EARNED -> summary.earnedBadgeCount
                                else -> summary.badges.count { it.category == cat }
                            }
                            Text("${cat.label} ($count)")
                        },
                        modifier = Modifier.testTag("badge_filter_${cat.name.lowercase()}")
                    )
                }
            }

            if (filteredBadges.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(
                        text = "Complete your first Speaking Mock Test or practice session to unlock badges in this filter.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                filteredBadges.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { badge ->
                            BadgeMedallionCard(
                                badge = badge,
                                onClick = { inspectedBadge = badge },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // 3. IELTS Career Milestones Track
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            EditorialSectionHeader(
                title = "IELTS Milestones",
                subtitle = summary.nextMilestoneTitle?.let { "Next milestone: $it" } ?: "All milestones mastered!"
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    summary.milestones.forEachIndexed { idx, milestone ->
                        MilestoneTimelineRow(
                            milestone = milestone,
                            isLast = idx == summary.milestones.lastIndex
                        )
                    }
                }
            }
        }
    }

    // Badge Inspection Dialog
    inspectedBadge?.let { badge ->
        AlertDialog(
            onDismissRequest = { inspectedBadge = null },
            icon = {
                HexBadgeCrest(
                    badge = badge,
                    size = 76.dp
                )
            },
            title = {
                Text(
                    text = badge.title,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = badge.tier.primaryColor.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = "${badge.tier.label.uppercase()} TIER · +${badge.tier.xpReward} XP",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = badge.tier.primaryColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = badge.criteriaText,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                    LinearProgressIndicator(
                        progress = { badge.progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = if (badge.isUnlocked) MasteryEmerald else badge.tier.primaryColor
                    )
                    Text(
                        text = if (badge.isUnlocked) {
                            "Unlocked! Earned on your IELTS journey."
                        } else {
                            "Progress: ${badge.progressLabel}"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = if (badge.isUnlocked) MasteryEmerald else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.SemiBold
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
                        Text("Awesome")
                    }
                }
            },
            dismissButton = {
                if (!badge.isUnlocked && badge.category == BadgeCategory.MOCK_TESTS) {
                    TextButton(onClick = { inspectedBadge = null }) {
                        Text("Close")
                    }
                }
            }
        )
    }
}

@Composable
private fun RewardStatPill(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = Color.White.copy(alpha = 0.10f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = accent,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.80f),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun BadgeMedallionCard(
    badge: RewardBadge,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (badge.isUnlocked) {
        badge.tier.primaryColor.copy(alpha = 0.55f)
    } else {
        MaterialTheme.colorScheme.outlineVariant
    }

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("badge_card_${badge.id}"),
        shape = RoundedCornerShape(20.dp),
        color = if (badge.isUnlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(if (badge.isUnlocked) 1.4.dp else 1.dp, borderColor),
        shadowElevation = if (badge.isUnlocked) 3.dp else 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HexBadgeCrest(badge = badge, size = 58.dp)

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = badge.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (badge.isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = badge.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
            }

            if (badge.isUnlocked) {
                Surface(
                    shape = CircleShape,
                    color = badge.tier.primaryColor.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = "+${badge.tier.xpReward} XP · EARNED",
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = badge.tier.primaryColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    LinearProgressIndicator(
                        progress = { badge.progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(CircleShape),
                        color = badge.tier.primaryColor.copy(alpha = 0.75f),
                        trackColor = MaterialTheme.colorScheme.outlineVariant
                    )
                    Text(
                        text = badge.progressLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun HexBadgeCrest(
    badge: RewardBadge,
    size: Dp
) {
    val lockedFill = MaterialTheme.colorScheme.surfaceContainerHigh
    val lockedStroke = MaterialTheme.colorScheme.outline

    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = this.size.width / 2f
            val cy = this.size.height / 2f
            val r = this.size.minDimension * 0.45f

            if (badge.isUnlocked) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            badge.tier.primaryColor.copy(alpha = 0.36f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = r * 1.25f
                    ),
                    radius = r * 1.25f,
                    center = Offset(cx, cy)
                )
            }

            val hexPath = Path().apply {
                for (i in 0 until 6) {
                    val angle = (-90.0 + i * 60.0) * (PI / 180.0)
                    val x = cx + (cos(angle) * r).toFloat()
                    val y = cy + (sin(angle) * r).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }

            if (badge.isUnlocked) {
                drawPath(
                    path = hexPath,
                    brush = Brush.linearGradient(
                        colors = listOf(badge.tier.primaryColor, badge.tier.secondaryColor),
                        start = Offset(0f, 0f),
                        end = Offset(this.size.width, this.size.height)
                    )
                )
                drawPath(
                    path = hexPath,
                    color = Color.White.copy(alpha = 0.55f),
                    style = Stroke(width = 2.dp.toPx())
                )
            } else {
                drawPath(path = hexPath, color = lockedFill)
                drawPath(
                    path = hexPath,
                    color = lockedStroke.copy(alpha = 0.65f),
                    style = Stroke(width = 1.5.dp.toPx())
                )
            }
        }

        Icon(
            imageVector = if (badge.isUnlocked) badge.icon else Icons.Rounded.Lock,
            contentDescription = badge.title,
            tint = if (badge.isUnlocked) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(size * 0.42f)
        )

        if (badge.isUnlocked) {
            Surface(
                shape = CircleShape,
                color = MasteryEmerald,
                border = BorderStroke(1.5.dp, Color.White),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(size * 0.32f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = "Earned",
                        tint = Color.White,
                        modifier = Modifier.size(size * 0.20f)
                    )
                }
            }
        }
    }
}

@Composable
private fun MilestoneTimelineRow(
    milestone: RewardMilestone,
    isLast: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                shape = CircleShape,
                color = if (milestone.isCompleted) milestone.accentColor else MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(
                    1.5.dp,
                    if (milestone.isCompleted) milestone.accentColor else MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (milestone.isCompleted) Icons.Rounded.CheckCircle else milestone.icon,
                        contentDescription = milestone.title,
                        tint = if (milestone.isCompleted) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .width(2.5.dp)
                        .height(34.dp)
                        .clip(CircleShape)
                        .background(
                            if (milestone.isCompleted) milestone.accentColor.copy(alpha = 0.7f)
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                )
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "TIER ${milestone.level}",
                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = milestone.accentColor,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = milestone.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (milestone.isCompleted) {
                    Icon(
                        imageVector = Icons.Rounded.MilitaryTech,
                        contentDescription = "Milestone Completed",
                        tint = WarmGold,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Text(
                text = milestone.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LinearProgressIndicator(
                progress = { milestone.progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = if (milestone.isCompleted) MasteryEmerald else milestone.accentColor
            )
            Text(
                text = milestone.requirementLabel,
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = if (milestone.isCompleted) MasteryEmerald else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
