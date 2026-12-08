package com.example.ui.components

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.GoalCompletionSnapshot
import com.example.data.model.RewardsEngine
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold

private val MascotNavyDeep = Color(0xFF0F2426)
private val MascotNavyMid = Color(0xFF163835)
private val MascotCyanGlow = Color(0xFF4ADE80)
private val MascotCyanSoft = Color(0xFFD1F5E3)

private val ReminderTimeSlots = listOf("8:00 AM", "1:00 PM", "7:30 PM", "9:00 PM")

data class CompanionReminderSettings(
    val dailyEnabled: Boolean = true,
    val timeSlot: String = "7:30 PM",
    val vocabEnabled: Boolean = true,
    val grammarEnabled: Boolean = true,
    val mockTestEnabled: Boolean = true,
    val preferredMoodName: String? = null // null = Auto reactive mood
)

private object CompanionReminderStore {
    private const val PREFS = "fluentpath_companion_reminders"

    fun load(context: Context): CompanionReminderSettings {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return CompanionReminderSettings(
            dailyEnabled = sp.getBoolean("daily_enabled", true),
            timeSlot = sp.getString("time_slot", "7:30 PM") ?: "7:30 PM",
            vocabEnabled = sp.getBoolean("vocab_enabled", true),
            grammarEnabled = sp.getBoolean("grammar_enabled", true),
            mockTestEnabled = sp.getBoolean("mock_enabled", true),
            preferredMoodName = sp.getString("preferred_mood", null)
        )
    }

    fun save(context: Context, s: CompanionReminderSettings) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putBoolean("daily_enabled", s.dailyEnabled)
            .putString("time_slot", s.timeSlot)
            .putBoolean("vocab_enabled", s.vocabEnabled)
            .putBoolean("grammar_enabled", s.grammarEnabled)
            .putBoolean("mock_enabled", s.mockTestEnabled)
            .putString("preferred_mood", s.preferredMoodName)
            .apply()
    }
}

private data class CompanionNavShortcut(
    val route: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val accent: Color
)

private val CompanionShortcuts = listOf(
    CompanionNavShortcut("examiner_simulator", "Examiner Mock", "Timed Parts 1–3", Icons.Rounded.Gavel, TerracottaAccent),
    CompanionNavShortcut("speaking_lab", "Speaking Lab", "Voice + Band", Icons.Rounded.Mic, OxfordTeal),
    CompanionNavShortcut("roleplay", "30 Real-Life", "Live scenes", Icons.Rounded.Forum, MasteryEmerald),
    CompanionNavShortcut("grammar_engine", "Grammar Lab", "Fix weaknesses", Icons.Rounded.School, WarmGold),
    CompanionNavShortcut("memory", "Vocab SRS", "Spaced recall", Icons.Rounded.Bolt, SlateIndigo),
    CompanionNavShortcut("writing_studio", "Writing Studio", "Tasks 1 & 2", Icons.Rounded.EditNote, SlateIndigo),
    CompanionNavShortcut("reading_lab", "Reading Lab", "Evidence drills", Icons.Rounded.MenuBook, MasteryEmerald),
    CompanionNavShortcut("listening_lab", "Listening Lab", "Accent clips", Icons.Rounded.Headphones, WarmGold),
    CompanionNavShortcut("personal_tutor", "AI Tutor", "Ask anything", Icons.Rounded.AutoAwesome, OxfordTeal),
    CompanionNavShortcut("progress", "Progress", "Goals & stats", Icons.Rounded.AutoGraph, TerracottaAccent)
)

@Composable
fun HomeMascotGoalCard(
    profile: LearnerProfileEntity,
    goalSnapshot: GoalCompletionSnapshot,
    topWeaknessCategory: String?,
    onOpenGuide: () -> Unit,
    onStartMockTest: () -> Unit
) {
    val context = LocalContext.current
    val settings = remember { CompanionReminderStore.load(context) }
    var tapCount by remember { mutableIntStateOf(0) }
    val remainingMinutes = (goalSnapshot.dailyTargetMinutes - goalSnapshot.todayMinutes).coerceAtLeast(0)
    val progress = (goalSnapshot.overallPercent / 100f).coerceIn(0f, 1f)

    val autoMood = moodForGoalPercentage(goalSnapshot.overallPercent)
    val activeMood = settings.preferredMoodName?.let { name ->
        LumiMood.entries.firstOrNull { it.name == name }
    } ?: autoMood

    val message = when {
        goalSnapshot.overallPercent >= 100 ->
            "100% of goals complete! You earned Lumi's Thrilled mood — celebrate with a Mock Test!"
        remainingMinutes > 0 && goalSnapshot.dueVocabCount > 0 ->
            "${goalSnapshot.overallPercent}% goals done · $remainingMinutes min study & ${goalSnapshot.dueVocabCount} vocab cards boost Lumi's mood!"
        remainingMinutes > 0 && topWeaknessCategory != null ->
            "${goalSnapshot.overallPercent}% goals done · Practice $topWeaknessCategory for $remainingMinutes min to level up Lumi!"
        else ->
            activeMood.sampleReactionLine
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .liquidGlassHeroSheen(cornerRadius = 24.dp, accentColor = activeMood.primaryGlow)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onOpenGuide)
            .testTag("home_mascot_goal_card"),
        shape = RoundedCornerShape(24.dp),
        color = MascotNavyDeep,
        border = BorderStroke(1.3.dp, activeMood.primaryGlow.copy(alpha = 0.55f)),
        shadowElevation = 8.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(MascotNavyDeep, MascotNavyMid)))
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LumiAnimatedMascot(
                        mood = activeMood,
                        size = 86.dp,
                        showMoodBadge = true,
                        reactionTrigger = tapCount,
                        onTap = { tapCount++ },
                        modifier = Modifier.testTag("home_mascot_avatar_tap")
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "LUMI",
                                style = MaterialTheme.typography.labelSmall,
                                color = MascotCyanGlow,
                                fontWeight = FontWeight.Bold
                            )
                            Surface(
                                shape = CircleShape,
                                color = activeMood.primaryGlow.copy(alpha = 0.20f),
                                border = BorderStroke(1.dp, activeMood.primaryGlow.copy(alpha = 0.55f))
                            ) {
                                Text(
                                    text = activeMood.badgeTitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = activeMood.primaryGlow,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                            if (settings.dailyEnabled) {
                                Text(
                                    text = settings.timeSlot,
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MascotCyanSoft.copy(alpha = 0.85f)
                                )
                            }
                        }
                        Text(
                            text = message,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.94f),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Goal completion · drives Lumi's mood",
                            style = MaterialTheme.typography.labelSmall,
                            color = MascotCyanSoft.copy(alpha = 0.85f)
                        )
                        Text(
                            text = "${goalSnapshot.overallPercent}% · ${goalSnapshot.todayMinutes}/${goalSnapshot.dailyTargetMinutes}m",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = activeMood.primaryGlow,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(CircleShape),
                        color = activeMood.primaryGlow,
                        trackColor = Color.White.copy(alpha = 0.16f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onOpenGuide,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = activeMood.primaryGlow,
                            contentColor = MascotNavyDeep
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_mascot_open_guide_btn")
                    ) {
                        Icon(Icons.Rounded.Explore, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("Navigate & Moods", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onStartMockTest,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, activeMood.primaryGlow.copy(alpha = 0.65f)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("home_mascot_mock_btn")
                    ) {
                        Text("Mock Test", style = MaterialTheme.typography.labelMedium, color = Color.White)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MascotGuideOverlay(
    currentRoute: String,
    showFloatingDock: Boolean,
    hasBottomNavBar: Boolean,
    profile: LearnerProfileEntity,
    vocabCards: List<VocabCardEntity>,
    weaknesses: List<WeaknessRecordEntity>,
    recentSessions: List<PracticeSessionEntity>,
    isSheetOpen: Boolean,
    onSetSheetOpen: (Boolean) -> Unit,
    onNavigateRoute: (String) -> Unit
) {
    val context = LocalContext.current
    var settings by remember { mutableStateOf(CompanionReminderStore.load(context)) }
    var dismissedBubbleForRoute by remember { mutableStateOf<String?>(null) }
    var dockReactionCount by remember { mutableIntStateOf(0) }
    var sheetReactionCount by remember { mutableIntStateOf(0) }

    val goalSnapshot = remember(profile, recentSessions, vocabCards, weaknesses) {
        RewardsEngine.computeGoalSnapshot(
            profile = profile,
            sessions = recentSessions,
            vocabCards = vocabCards,
            weaknesses = weaknesses
        )
    }
    val dueVocabCount = goalSnapshot.dueVocabCount
    val todayMinutes = goalSnapshot.todayMinutes
    val remainingMinutes = (goalSnapshot.dailyTargetMinutes - todayMinutes).coerceAtLeast(0)
    val topWeakness = weaknesses.minByOrNull { it.masteryPercent }

    val autoMood = remember(goalSnapshot.overallPercent) {
        moodForGoalPercentage(goalSnapshot.overallPercent)
    }
    val activeMood = remember(settings.preferredMoodName, autoMood) {
        settings.preferredMoodName?.let { name ->
            LumiMood.entries.firstOrNull { it.name == name }
        } ?: autoMood
    }

    val activeReminderCount = remember(remainingMinutes, dueVocabCount, topWeakness, settings) {
        var count = 0
        if (remainingMinutes > 0) count++
        if (settings.vocabEnabled && dueVocabCount > 0) count++
        if (settings.grammarEnabled && topWeakness != null && topWeakness.masteryPercent < 80) count++
        if (settings.mockTestEnabled) count++
        count
    }

    val routeTip = remember(currentRoute, dueVocabCount, remainingMinutes, topWeakness, profile.targetOverallBand, activeMood) {
        when (currentRoute) {
            "home" -> if (dueVocabCount > 0) "$dueVocabCount vocab cards due · Tap me!" else "Band ${String.format("%.1f", profile.targetOverallBand)} goal · $remainingMinutes min left"
            "labs" -> "Ready to focus? Try the timed Mock Test!"
            "memory" -> if (dueVocabCount > 0) "Finish $dueVocabCount due SRS cards to lock memory" else "All caught up! Try Grammar Lab next"
            "grammar_engine" -> topWeakness?.let { "Focus: ${it.category} (${it.masteryPercent}%)" } ?: "Master Band 7.5+ grammar structures"
            "roleplay" -> "30 real-life scenes ready — speak aloud!"
            "progress" -> "You're doing great! Check goals & reminders"
            "examiner_simulator" -> "Speak naturally for 1–2 min in Part 2!"
            else -> activeMood.sampleReactionLine
        }
    }

    if (showFloatingDock) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .padding(
                    end = 12.dp,
                    bottom = if (hasBottomNavBar) 84.dp else 16.dp
                ),
            contentAlignment = Alignment.BottomEnd
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                AnimatedVisibility(
                    visible = dismissedBubbleForRoute != currentRoute,
                    enter = fadeIn() + slideInHorizontally { it / 2 },
                    exit = fadeOut() + slideOutHorizontally { it / 2 }
                ) {
                    FrostedGlassSurface(
                        shape = RoundedCornerShape(18.dp),
                        blurRadius = 18.dp,
                        accentTint = Color(0xFF44A876),
                        surfaceColorOverride = MascotNavyDeep,
                        surfaceAlpha = 0.78f,
                        borderWidth = 1.1.dp,
                        elevation = 8.dp,
                        forceDarkSurface = true,
                        onClick = {
                            dockReactionCount++
                            onSetSheetOpen(true)
                        },
                        modifier = Modifier
                            .widthIn(max = 216.dp)
                            .testTag("mascot_tip_bubble")
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 11.dp, top = 7.dp, bottom = 7.dp, end = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f, fill = false)) {
                                Text(
                                    text = "${activeMood.badgeTitle} · ${goalSnapshot.overallPercent}%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = activeMood.primaryGlow,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = routeTip,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            IconButton(
                                onClick = { dismissedBubbleForRoute = currentRoute },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Dismiss tip",
                                    tint = MascotCyanSoft,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }

                // Full-body transparent lively Lumi floating freely with dynamic aura & shadow!
                Box {
                    LumiAnimatedMascot(
                        mood = activeMood,
                        size = 76.dp,
                        showMoodBadge = true,
                        reactionTrigger = dockReactionCount,
                        onTap = {
                            dockReactionCount++
                            onSetSheetOpen(true)
                        },
                        modifier = Modifier.testTag("mascot_guide_fab")
                    )
                    if (activeReminderCount > 0) {
                        Surface(
                            shape = CircleShape,
                            color = TerracottaAccent,
                            border = BorderStroke(1.5.dp, Color.White),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(top = 2.dp, end = 2.dp)
                                .size(22.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = activeReminderCount.toString(),
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (isSheetOpen) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { onSetSheetOpen(false) },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                contentPadding = PaddingValues(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. Lumi Animated Hero Banner (tap Lumi to play & react!)
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        color = MascotNavyDeep,
                        border = BorderStroke(1.2.dp, activeMood.primaryGlow.copy(alpha = 0.55f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Brush.linearGradient(listOf(MascotNavyDeep, MascotNavyMid)))
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            LumiAnimatedMascot(
                                mood = activeMood,
                                size = 96.dp,
                                showMoodBadge = true,
                                reactionTrigger = sheetReactionCount,
                                onTap = { sheetReactionCount++ },
                                modifier = Modifier.testTag("mascot_sheet_hero_tap")
                            )
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "LUMI",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MascotCyanGlow,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Surface(
                                        shape = CircleShape,
                                        color = activeMood.primaryGlow.copy(alpha = 0.22f)
                                    ) {
                                        Text(
                                            text = activeMood.badgeTitle,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = activeMood.primaryGlow,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "Hi ${profile.name}! Goal: Band ${String.format("%.1f", profile.targetOverallBand)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = activeMood.sampleReactionLine,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MascotCyanSoft
                                )
                                Text(
                                    text = "Tap Lumi to cheer or pick a mood below",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.65f)
                                )
                            }
                        }
                    }
                }

                // 1b. Goal Completion -> Lumi Mood Meter & Optional Mood Preview
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("GOAL-DRIVEN MOOD (${goalSnapshot.overallPercent}%)", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                text = if (settings.preferredMoodName == null) "Auto · ${autoMood.label}" else "Preview · ${activeMood.label}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        // Visual 6-step mood progression strip tied to goal %
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            LumiMood.entries.forEach { tier ->
                                val isCurrentTier = activeMood == tier
                                Surface(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (isCurrentTier) tier.primaryGlow.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surfaceContainerLow,
                                    border = BorderStroke(
                                        if (isCurrentTier) 1.5.dp else 1.dp,
                                        if (isCurrentTier) tier.primaryGlow else MaterialTheme.colorScheme.outlineVariant
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier.padding(vertical = 5.dp, horizontal = 2.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(
                                            imageVector = tier.icon,
                                            contentDescription = tier.label,
                                            tint = if (isCurrentTier) tier.primaryGlow else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = tier.goalRangeLabel,
                                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                            color = if (isCurrentTier) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FilterChip(
                                selected = settings.preferredMoodName == null,
                                onClick = {
                                    settings = settings.copy(preferredMoodName = null)
                                    CompanionReminderStore.save(context, settings)
                                    sheetReactionCount++
                                },
                                label = { Text("Auto (${goalSnapshot.overallPercent}%)") },
                                modifier = Modifier.testTag("mascot_mood_auto")
                            )
                            LumiMood.entries.forEach { mood ->
                                FilterChip(
                                    selected = settings.preferredMoodName == mood.name,
                                    onClick = {
                                        settings = settings.copy(preferredMoodName = mood.name)
                                        CompanionReminderStore.save(context, settings)
                                        sheetReactionCount++
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = mood.icon,
                                            contentDescription = null,
                                            tint = mood.primaryGlow,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    label = { Text("${mood.label} (${mood.goalRangeLabel})") },
                                    modifier = Modifier.testTag("mascot_mood_${mood.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                // 2. Overall & Daily Goal Progress Breakdown
                item {
                    val goalProgress = (goalSnapshot.overallPercent / 100f).coerceIn(0f, 1f)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("OVERALL GOAL COMPLETION", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(
                                    text = "${goalSnapshot.overallPercent}%",
                                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                    color = activeMood.primaryGlow,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            LinearProgressIndicator(
                                progress = { goalProgress },
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                                color = if (goalSnapshot.overallPercent >= 100) MasteryEmerald else OxfordTeal
                            )
                            Text(
                                text = "Time ${goalSnapshot.dailyTimePercent}% (${todayMinutes}/${goalSnapshot.dailyTargetMinutes}m) · Vocab ${goalSnapshot.vocabGoalPercent}% · Band ${goalSnapshot.bandReadinessPercent}%",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // 3. Actionable Goal Reminders
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("GOAL REMINDERS FOR TODAY", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        if (settings.vocabEnabled) {
                            ReminderActionTile(
                                icon = Icons.Rounded.Bolt,
                                accent = WarmGold,
                                title = if (dueVocabCount > 0) "Review $dueVocabCount Due Vocabulary Cards" else "Vocabulary SRS Caught Up",
                                subtitle = "Spaced repetition keeps Band 7.5+ academic lexis active",
                                testTag = "mascot_reminder_vocab"
                            ) {
                                onSetSheetOpen(false)
                                onNavigateRoute("memory")
                            }
                        }
                        if (settings.grammarEnabled && topWeakness != null) {
                            ReminderActionTile(
                                icon = Icons.Rounded.School,
                                accent = TerracottaAccent,
                                title = "Sharpen ${topWeakness.category}",
                                subtitle = "Current mastery ${topWeakness.masteryPercent}% · 3-minute adaptive fix",
                                testTag = "mascot_reminder_grammar"
                            ) {
                                onSetSheetOpen(false)
                                onNavigateRoute("grammar_engine")
                            }
                        }
                        if (settings.mockTestEnabled) {
                            ReminderActionTile(
                                icon = Icons.Rounded.Gavel,
                                accent = OxfordTeal,
                                title = "Timed IELTS Speaking Mock Test",
                                subtitle = "Parts 1–3 with on-device voice & acoustic evaluation",
                                testTag = "mascot_reminder_mock"
                            ) {
                                onSetSheetOpen(false)
                                onNavigateRoute("examiner_simulator")
                            }
                        }
                    }
                }

                // 4. Reminder Schedule Controls
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = OxfordTeal, modifier = Modifier.size(20.dp))
                                    Column {
                                        Text("Daily Goal Reminders", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(
                                            text = if (settings.dailyEnabled) "Scheduled daily at ${settings.timeSlot}" else "Reminders paused",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Switch(
                                    checked = settings.dailyEnabled,
                                    onCheckedChange = { enabled ->
                                        settings = settings.copy(dailyEnabled = enabled)
                                        CompanionReminderStore.save(context, settings)
                                    },
                                    modifier = Modifier.testTag("mascot_reminder_toggle")
                                )
                            }

                            if (settings.dailyEnabled) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    ReminderTimeSlots.forEach { slot ->
                                        FilterChip(
                                            selected = settings.timeSlot == slot,
                                            onClick = {
                                                settings = settings.copy(timeSlot = slot)
                                                CompanionReminderStore.save(context, settings)
                                            },
                                            leadingIcon = {
                                                Icon(Icons.Rounded.Schedule, contentDescription = null, modifier = Modifier.size(15.dp))
                                            },
                                            label = { Text(slot) }
                                        )
                                    }
                                }
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    FilterChip(
                                        selected = settings.vocabEnabled,
                                        onClick = {
                                            settings = settings.copy(vocabEnabled = !settings.vocabEnabled)
                                            CompanionReminderStore.save(context, settings)
                                        },
                                        label = { Text("Vocab Due") }
                                    )
                                    FilterChip(
                                        selected = settings.grammarEnabled,
                                        onClick = {
                                            settings = settings.copy(grammarEnabled = !settings.grammarEnabled)
                                            CompanionReminderStore.save(context, settings)
                                        },
                                        label = { Text("Grammar Focus") }
                                    )
                                    FilterChip(
                                        selected = settings.mockTestEnabled,
                                        onClick = {
                                            settings = settings.copy(mockTestEnabled = !settings.mockTestEnabled)
                                            CompanionReminderStore.save(context, settings)
                                        },
                                        label = { Text("IELTS Mock") }
                                    )
                                }
                            }
                        }
                    }
                }

                // 5. Quick App Navigator
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("NAVIGATE ANYWHERE", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        CompanionShortcuts.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                pair.forEach { shortcut ->
                                    val isCurrent = currentRoute == shortcut.route
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable {
                                                onSetSheetOpen(false)
                                                onNavigateRoute(shortcut.route)
                                            }
                                            .testTag("mascot_nav_${shortcut.route}"),
                                        shape = RoundedCornerShape(16.dp),
                                        color = if (isCurrent) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                                        border = BorderStroke(
                                            1.dp,
                                            if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                        )
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = shortcut.accent.copy(alpha = 0.14f)
                                            ) {
                                                Icon(
                                                    imageVector = shortcut.icon,
                                                    contentDescription = null,
                                                    tint = shortcut.accent,
                                                    modifier = Modifier.padding(7.dp).size(18.dp)
                                                )
                                            }
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(shortcut.title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                                Text(shortcut.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                            }
                                        }
                                    }
                                }
                                if (pair.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ReminderActionTile(
    icon: ImageVector,
    accent: Color,
    title: String,
    subtitle: String,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(shape = RoundedCornerShape(10.dp), color = accent.copy(alpha = 0.14f)) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.padding(8.dp).size(18.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
        }
    }
}
