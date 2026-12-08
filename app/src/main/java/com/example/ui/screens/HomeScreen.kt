package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.material.icons.rounded.Adjust
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.ai.DailyWordCatalog
import com.example.data.ai.DailyWordEntry
import com.example.data.ai.todayDisplayDate
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.AdaptiveEngine
import com.example.data.model.RewardsEngine
import com.example.data.model.TeachingMode
import com.example.ui.components.AtelierBrandHeader
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.AudioPlayPauseIconButton
import com.example.ui.components.BreathingStreakPill
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.EditorialStaggeredReveal
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.PopIconBadge
import com.example.ui.components.TeachingModeSelector
import com.example.ui.components.liquidGlassBorder
import com.example.ui.components.liquidGlassHeroSheen
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealLight
import com.example.ui.theme.OxfordTealSoft
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.TerracottaLight
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmGoldSoft
import com.example.ui.theme.WarmSandContainer
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import kotlin.math.roundToInt

@Composable
fun HomeScreen(
    profile: LearnerProfileEntity,
    vocabCards: List<VocabCardEntity>,
    weaknesses: List<WeaknessRecordEntity>,
    recentSessions: List<PracticeSessionEntity> = emptyList(),
    dailyWord: DailyWordEntry = DailyWordCatalog.defaultWordForDate(),
    isDarkMode: Boolean = false,
    onToggleTheme: () -> Unit = {},
    onResetBandGoal: (Double) -> Unit = {},
    onSelectTeachingMode: (TeachingMode) -> Unit,
    onOpenCompanionGuide: () -> Unit = {},
    onNavigateRoute: (String) -> Unit
) {
    val rewardsSummary = remember(profile, recentSessions, vocabCards, weaknesses) {
        RewardsEngine.evaluateProfileRewards(
            profile = profile,
            sessions = recentSessions,
            vocabCards = vocabCards,
            weaknesses = weaknesses
        )
    }
    val topWeakness = weaknesses.firstOrNull()
    val adaptiveRec = remember(profile.recentSuccessRate, topWeakness?.category) {
        AdaptiveEngine.evaluatePerformance(profile.recentSuccessRate, topWeakness?.category)
    }
    val currentMode = remember(profile.teachingMode) { TeachingMode.fromName(profile.teachingMode) }
    var showResetGoalDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val ttsSpeaker = remember { TtsSpeaker(context) }
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }
    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()

    val weekNumber = ((recentSessions.size / 2) + 1).coerceIn(1, 12)
    val bandProgress = ((profile.estimatedOverallBand - 4.0) / (profile.targetOverallBand - 4.0).coerceAtLeast(1.0))
        .toFloat()
        .coerceIn(0.15f, 1f)

    if (showResetGoalDialog) {
        ResetBandGoalDialog(
            currentTarget = profile.targetOverallBand,
            onDismiss = { showResetGoalDialog = false },
            onSaveTarget = { newTarget ->
                onResetBandGoal(newTarget)
                showResetGoalDialog = false
            }
        )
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
            // 1. Atelier Brand Header with Theme Toggle + More action
            item {
                EditorialStaggeredReveal(delayMillis = 0) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        AtelierBrandHeader(
                            title = "FluentPath AI",
                            subtitle = "Your daily learning companion",
                            trailingContent = {
                                ThemeModeToggleIcon(
                                    isDarkMode = isDarkMode,
                                    onToggle = onToggleTheme
                                )
                                IconButton(
                                    onClick = onOpenCompanionGuide,
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.MoreHoriz,
                                        contentDescription = "Open Lumi study assistant",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (profile.name.isBlank() || profile.name == "Learner") {
                                    "Welcome back,"
                                } else {
                                    "Welcome back, ${profile.name},"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Your next step is ready.",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 28.sp,
                                    lineHeight = 33.sp
                                ),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }

                        // Streak Pill + XP Pill + Reset Band Goal pill cleanly below streak
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                BreathingStreakPill(streakDays = profile.currentStreakDays)

                                Surface(
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { onNavigateRoute("rewards") }
                                        .testTag("home_xp_pill"),
                                    shape = CircleShape,
                                    color = if (isDarkMode) DarkSlateContainer.copy(alpha = 0.80f) else WarmSandContainer.copy(alpha = 0.82f),
                                    border = liquidGlassBorder(width = 0.85.dp)
                                ) {
                                    Text(
                                        text = "${rewardsSummary.totalXp} XP",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = FontWeight.SemiBold
                                        ),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                                    )
                                }
                            }

                            ResetBandGoalPill(
                                targetBand = profile.targetOverallBand,
                                onClick = { showResetGoalDialog = true }
                            )
                        }
                    }
                }
            }

            // 2. Midnight Forest "YOUR IELTS PATH" Hero Card with Notebook Study Art
            item {
                EditorialStaggeredReveal(delayMillis = 50) {
                    AtelierDarkHeroCard(
                        onClick = { onNavigateRoute("progress") },
                        modifier = Modifier.testTag("home_band_estimate_card")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1.08f),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "YOUR IELTS PATH",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 1.1.sp,
                                        fontSize = 10.sp
                                    ),
                                    color = Color(0xFFB5C8C4)
                                )
                                Text(
                                    text = String.format("Band %.1f", profile.estimatedOverallBand),
                                    style = MaterialTheme.typography.headlineLarge.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 30.sp
                                    ),
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = String.format("Target %.1f", profile.targetOverallBand),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFDCE6E3)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF284D52))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(bandProgress)
                                            .fillMaxHeight()
                                            .clip(CircleShape)
                                            .background(WarmGold)
                                    )
                                }
                                Text(
                                    text = "WEEK $weekNumber OF 12",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.8.sp,
                                        fontSize = 10.sp
                                    ),
                                    color = Color(0xFFB5C8C4)
                                )
                            }

                            Image(
                                painter = painterResource(id = R.drawable.img_hero_study),
                                contentDescription = stringResource(R.string.cd_hero_banner),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .width(126.dp)
                                    .height(124.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                        }
                    }
                }
            }

            // 3. PRIORITY FOCUS Card
            item {
                EditorialStaggeredReveal(delayMillis = 90) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        EditorialSectionHeader(
                            title = "PRIORITY FOCUS",
                            actionLabel = "View plan",
                            onActionClick = { onNavigateRoute("labs") }
                        )
                        AtelierCard(
                            onClick = { onNavigateRoute(adaptiveRec.targetRoute) },
                            modifier = Modifier.testTag("home_priority_card")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isDarkMode) Color(0xFF332D19) else WarmGoldSoft,
                                    modifier = Modifier.size(46.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Adjust,
                                            contentDescription = null,
                                            tint = if (isDarkMode) WarmGold else OxfordTeal,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = if (adaptiveRec.targetRoute == "speaking_lab") "Speaking Part 2" else adaptiveRec.actionTitle,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontFamily = FrauncesFontFamily,
                                            fontWeight = FontWeight.Medium
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (adaptiveRec.targetRoute == "speaking_lab") {
                                            "Begin a 2-minute long turn"
                                        } else {
                                            adaptiveRec.actionRationale
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Button(
                                    onClick = { onNavigateRoute(adaptiveRec.targetRoute) },
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("home_adaptive_cta")
                                ) {
                                    Text(
                                        text = "CONTINUE",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = FontWeight.SemiBold,
                                            letterSpacing = 0.6.sp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. QUICK PRACTICE 2x2 Grid
            item {
                EditorialStaggeredReveal(delayMillis = 120) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "QUICK PRACTICE",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 1.1.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "All labs",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onNavigateRoute("labs") }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                                    .testTag("home_all_labs_pill")
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            QuickPracticeTile(
                                icon = Icons.Rounded.Mic,
                                title = "Speaking",
                                subtitle = "Voice practice",
                                accentColor = WarmGold,
                                secondaryColor = TerracottaAccent,
                                testTag = "home_quick_speaking",
                                modifier = Modifier.weight(1f)
                            ) { onNavigateRoute("speaking_lab") }

                            QuickPracticeTile(
                                icon = Icons.Rounded.EditNote,
                                title = "Writing",
                                subtitle = "Essay studio",
                                accentColor = Color(0xFF4F5BD5),
                                secondaryColor = OxfordTeal,
                                testTag = "home_quick_writing",
                                modifier = Modifier.weight(1f)
                            ) { onNavigateRoute("writing_studio") }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            QuickPracticeTile(
                                icon = Icons.Rounded.MenuBook,
                                title = "Reading",
                                subtitle = "Passage drills",
                                accentColor = TerracottaAccent,
                                secondaryColor = WarmGold,
                                testTag = "home_quick_reading",
                                modifier = Modifier.weight(1f)
                            ) { onNavigateRoute("reading_lab") }

                            QuickPracticeTile(
                                icon = Icons.Rounded.MusicNote,
                                title = "Listening",
                                subtitle = "Audio drills",
                                accentColor = OxfordTeal,
                                secondaryColor = MasteryEmerald,
                                testTag = "home_quick_listening",
                                modifier = Modifier.weight(1f)
                            ) { onNavigateRoute("listening_lab") }
                        }
                    }
                }
            }

            // 5. Previous Rich WORD OF THE DAY Segment
            item {
                val homeWordKey = "home_daily_word_${dailyWord.word}"
                val collocations = remember(dailyWord.collocationsCsv) {
                    dailyWord.collocationsCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }
                }
                AtelierDarkHeroCard(
                    onClick = { onNavigateRoute("memory") },
                    cornerRadius = 22.dp,
                    modifier = Modifier.testTag("home_word_of_day_banner")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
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
                                AtelierTagPill(
                                    text = "WORD OF THE DAY",
                                    isGold = true,
                                    onDarkSurface = true
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = dailyWord.bandLevel,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontSize = 10.sp
                                        ),
                                        color = WarmGoldSoft,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            AudioPlayPauseIconButton(
                                isPlaying = playbackSnap.isPlayingKey(homeWordKey),
                                isPaused = playbackSnap.isPausedKey(homeWordKey),
                                onClick = {
                                    ttsSpeaker.togglePlayPause(
                                        key = homeWordKey,
                                        text = "${dailyWord.word}. ${dailyWord.definition}",
                                        accent = ExaminerAccent.BRITISH
                                    )
                                },
                                containerColor = Color.White.copy(alpha = 0.14f),
                                activeContainerColor = Color.White.copy(alpha = 0.26f),
                                contentTint = Color.White,
                                activeContentTint = WarmGoldSoft,
                                buttonSize = 38.dp,
                                iconSize = 18.dp,
                                testTagValue = "home_daily_word_speak_button"
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = dailyWord.word,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 27.sp
                                ),
                                color = Color(0xFFFAF7ED)
                            )
                            Text(
                                text = "${dailyWord.ipa} · ${dailyWord.partOfSpeech} · ${dailyWord.category} · ${todayDisplayDate()}",
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = Color(0xFFB5C8C6)
                            )
                        }

                        Text(
                            text = dailyWord.definition,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFECE8DC)
                        )

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White.copy(alpha = 0.08f),
                            border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.14f))
                        ) {
                            Text(
                                text = "“${dailyWord.contextExample}”",
                                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                color = Color(0xFFD8EBE7),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 9.dp)
                            )
                        }

                        if (collocations.isNotEmpty()) {
                            @OptIn(ExperimentalLayoutApi::class)
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                collocations.take(3).forEach { collocation ->
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0xFF194B4E)
                                    ) {
                                        Text(
                                            text = collocation,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = JetBrainsMonoFamily,
                                                fontSize = 10.sp
                                            ),
                                            color = Color(0xFFD8EBE7),
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Practise word forms, tips & save to SRS",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFB5C8C6)
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Open Vocabulary Memory Lab",
                                tint = WarmGoldSoft,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // 6. Quick Launch Strip for Mock Interview, AI Tutor, Roleplay & Grammar
            item {
                EditorialSectionHeader(
                    title = "EXAM TOOLS & COMPANIONS",
                    subtitle = "${rewardsSummary.goalSnapshot.dueVocabCount} vocab due · On-device AI ready"
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ToolMiniChip(
                        icon = Icons.Rounded.Gavel,
                        label = "IELTS Mock",
                        accentColor = WarmGold,
                        testTag = "home_card_examiner_simulator",
                        modifier = Modifier.weight(1f)
                    ) { onNavigateRoute("examiner_simulator") }
                    ToolMiniChip(
                        icon = Icons.Rounded.AutoAwesome,
                        label = "AI Tutor",
                        accentColor = Color(0xFF4F5BD5),
                        testTag = "home_card_tutor",
                        modifier = Modifier.weight(1f)
                    ) { onNavigateRoute("personal_tutor") }
                    ToolMiniChip(
                        icon = Icons.Rounded.Headphones,
                        label = "Roleplay",
                        accentColor = OxfordTeal,
                        testTag = "home_card_roleplay",
                        modifier = Modifier.weight(1f)
                    ) { onNavigateRoute("roleplay") }
                }
            }

            item {
                AtelierCard(
                    onClick = { onNavigateRoute("epa_placement") },
                    cornerRadius = 22.dp,
                    modifier = Modifier.testTag("home_card_epa_placement")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        com.example.ui.components.PopIconBadge(
                            icon = Icons.Rounded.Quiz,
                            accentColor = OxfordTeal,
                            secondaryColor = MasteryEmerald,
                            size = 44.dp,
                            iconSize = 21.dp
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "15-Min English Placement Test",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Optional · 4 skills + Grammar · CEFR A1–C1",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "TAKE →",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // 7. Coaching Mode Selector
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "COACHING MODE",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 1.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun QuickPracticeTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accentColor: Color,
    secondaryColor: Color,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    AtelierCard(
        modifier = modifier.testTag(testTag),
        cornerRadius = 20.dp,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            com.example.ui.components.PopIconBadge(
                icon = icon,
                accentColor = accentColor,
                secondaryColor = secondaryColor,
                size = 44.dp,
                iconSize = 22.dp,
                cornerRadius = 15.dp
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontFamily = FrauncesFontFamily,
                        fontWeight = FontWeight.Medium
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun ToolMiniChip(
    icon: ImageVector,
    label: String,
    accentColor: Color,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    AtelierCard(
        modifier = modifier.testTag(testTag),
        cornerRadius = 16.dp,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 9.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            com.example.ui.components.PopIconBadge(
                icon = icon,
                accentColor = accentColor,
                size = 28.dp,
                iconSize = 15.dp,
                cornerRadius = 10.dp
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ThemeModeToggleIcon(
    isDarkMode: Boolean,
    onToggle: () -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    FrostedGlassSurface(
        shape = CircleShape,
        blurRadius = 14.dp,
        accentTint = MaterialTheme.colorScheme.primary,
        surfaceAlpha = if (isDark) 0.62f else 0.72f,
        borderWidth = 0.9.dp,
        elevation = 4.dp,
        modifier = Modifier.size(38.dp)
    ) {
        IconButton(
            onClick = onToggle,
            modifier = Modifier
                .fillMaxSize()
                .testTag("theme_mode_toggle_button")
        ) {
            AnimatedContent(
                targetState = isDarkMode,
                transitionSpec = {
                    (fadeIn() + scaleIn(initialScale = 0.8f))
                        .togetherWith(fadeOut() + scaleOut(targetScale = 0.8f))
                },
                label = "themeToggleIcon"
            ) { dark ->
                Icon(
                    imageVector = if (dark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                    contentDescription = stringResource(R.string.cd_theme_toggle),
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(19.dp)
                )
            }
        }
    }
}

@Composable
private fun ResetBandGoalPill(
    targetBand: Double,
    onClick: () -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    FrostedGlassSurface(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("reset_band_goal_button"),
        shape = CircleShape,
        blurRadius = 14.dp,
        accentTint = MaterialTheme.colorScheme.primary,
        surfaceAlpha = if (isDark) 0.62f else 0.72f,
        borderWidth = 0.9.dp,
        elevation = 4.dp,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.RestartAlt,
                contentDescription = "Reset IELTS band goal",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = "Reset Goal (${String.format("%.1f", targetBand)})",
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ResetBandGoalDialog(
    currentTarget: Double,
    onDismiss: () -> Unit,
    onSaveTarget: (Double) -> Unit
) {
    var draftBand by remember(currentTarget) { mutableDoubleStateOf(currentTarget.coerceIn(5.0, 9.0)) }
    val presetBands = listOf(5.5, 6.0, 6.5, 7.0, 7.5, 8.0, 8.5, 9.0)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Reset IELTS Band Goal",
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Current goal: Band ${String.format("%.1f", currentTarget)}. Select a new overall target band.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "New Target Band",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = String.format("%.1f", draftBand),
                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFamily),
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    presetBands.forEach { band ->
                        val selected = kotlin.math.abs(draftBand - band) < 0.05
                        FilterChip(
                            selected = selected,
                            onClick = { draftBand = band },
                            label = {
                                Text(
                                    text = String.format("%.1f", band),
                                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily)
                                )
                            }
                        )
                    }
                }
                Slider(
                    value = draftBand.toFloat(),
                    onValueChange = { draftBand = (it * 2f).roundToInt() / 2.0 },
                    valueRange = 5.0f..9.0f,
                    steps = 7
                )
                TextButton(
                    onClick = { draftBand = 7.5 },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Reset to Default (7.5)")
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSaveTarget(draftBand) },
                modifier = Modifier.testTag("confirm_reset_band_goal")
            ) {
                Text("Save Goal")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
