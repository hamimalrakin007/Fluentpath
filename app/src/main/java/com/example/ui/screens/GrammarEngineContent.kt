package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.GrammarTrack
import com.example.data.model.GrammarTrackCatalog
import com.example.ui.GrammarLabUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.AudioPlayPauseIconButton
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmSandContainer
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GrammarEngineContent(
    weaknesses: List<WeaknessRecordEntity>,
    grammarState: GrammarLabUiState,
    ttsSpeaker: TtsSpeaker,
    onSelectWeakness: (WeaknessRecordEntity) -> Unit,
    onGrammarAttemptChange: (String) -> Unit,
    onSubmitGrammarAttempt: (WeaknessRecordEntity) -> Unit
) {
    val context = LocalContext.current
    val isDark = LocalFluentPathDarkTheme.current
    var selectedTrack by remember { mutableStateOf(GrammarTrack.ALL) }
    val visibleWeaknesses = remember(weaknesses, selectedTrack) {
        if (selectedTrack == GrammarTrack.ALL) weaknesses
        else weaknesses.filter { GrammarTrackCatalog.trackFor(it) == selectedTrack }
    }
    val activeWeakness = visibleWeaknesses.firstOrNull { it.id == grammarState.selectedWeaknessId }
        ?: visibleWeaknesses.firstOrNull()
        ?: weaknesses.firstOrNull()

    // Voice dictation support for active-recall grammar drill
    var isDictating by remember { mutableStateOf(false) }
    var livePartial by remember { mutableStateOf("") }
    var voiceHint by remember { mutableStateOf<String?>(null) }
    var pendingMicStart by remember { mutableStateOf(false) }
    val latestOnChange by rememberUpdatedState(onGrammarAttemptChange)

    val voiceController = remember {
        VoiceCaptureController(
            context = context,
            onPartialText = { partial -> livePartial = partial },
            onFinalText = { spoken ->
                livePartial = ""
                if (spoken.isNotBlank()) latestOnChange(spoken)
            },
            onListeningChanged = { active -> isDictating = active },
            onErrorMessage = { msg -> voiceHint = msg }
        )
    }
    val micPermission = rememberMicrophonePermissionState { granted ->
        if (granted && pendingMicStart) {
            pendingMicStart = false
            voiceHint = null
            voiceController.startListening(ExaminerAccent.BRITISH)
        } else {
            pendingMicStart = false
        }
    }

    DisposableEffect(Unit) {
        onDispose { voiceController.stopListening() }
    }

    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
    val guide = remember(activeWeakness?.category, activeWeakness?.skillDomain) {
        activeWeakness?.let { GrammarTrackCatalog.guideFor(it) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. ADAPTIVE GRAMMAR ENGINE Badge + Tagline (Mockup 09)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                AtelierTagPill(text = "ADAPTIVE GRAMMAR ENGINE")
                Text(
                    text = "Turn recurring mistakes into mastered patterns.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (weaknesses.isEmpty()) {
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MasteryEmerald,
                            modifier = Modifier.size(34.dp)
                        )
                        Text(
                            text = "No Grammar Weaknesses Logged Yet",
                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = FrauncesFontFamily)
                        )
                        Text(
                            text = "Complete a Speaking or Writing practice session and recurring patterns will appear here automatically.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else if (activeWeakness != null) {
            // 2. Midnight Forest GRAMMAR FOCUS Hero Card (Mockup 09)
            item {
                val animatedMastery by animateFloatAsState(
                    targetValue = (activeWeakness.masteryPercent / 100f).coerceIn(0.08f, 1f),
                    animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
                    label = "grammarFocusMastery"
                )
                AtelierDarkHeroCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "GRAMMAR FOCUS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 1.0.sp,
                                fontSize = 10.sp
                            ),
                            color = Color(0xFFD5C48D)
                        )
                        Text(
                            text = activeWeakness.category,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = Color(0xFFFAF7ED)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Current pattern mastery (${activeWeakness.masteryPercent}%)",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFB5C8C6),
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Box(
                                modifier = Modifier
                                    .width(124.dp)
                                    .height(7.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF28484B))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(animatedMastery)
                                        .height(7.dp)
                                        .clip(CircleShape)
                                        .background(WarmGold)
                                )
                            }
                        }
                    }
                }
            }

            // 3. OBSERVED MISTAKE Cream Card (Mockup 09)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "OBSERVED MISTAKE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 1.0.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = activeWeakness.exampleMistake,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = activeWeakness.ruleExplanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            val targetKey = "grammar_target_${activeWeakness.id}"
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = "NATURAL TARGET",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = MasteryEmerald
                                    )
                                    Text(
                                        text = activeWeakness.correction,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                AudioPlayPauseIconButton(
                                    isPlaying = playbackSnap.isPlayingKey(targetKey),
                                    isPaused = playbackSnap.isPausedKey(targetKey),
                                    onClick = {
                                        ttsSpeaker.togglePlayPause(
                                            key = targetKey,
                                            text = activeWeakness.correction,
                                            accent = ExaminerAccent.BRITISH
                                        )
                                    },
                                    buttonSize = 40.dp,
                                    iconSize = 20.dp,
                                    testTagValue = "grammar_listen_target"
                                )
                            }
                        }
                    }
                }
            }

            // 4. CHECK MY SENTENCE Card + CTA Button (Mockup 09)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "CHECK MY SENTENCE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 1.0.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Try Example",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { onGrammarAttemptChange(activeWeakness.correction) }
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                .testTag("grammar_try_example_button")
                        )
                    }

                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AnimatedVisibility(visible = isDictating) {
                                LiveSpeechCaptionPill(
                                    statusLabel = "Listening — speak your corrected sentence...",
                                    partialText = livePartial,
                                    isTranscribing = false
                                )
                            }
                            voiceHint?.let {
                                Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(modifier = Modifier.weight(1f)) {
                                    if (grammarState.userSentence.isEmpty()) {
                                        Text(
                                            text = "Write a sentence to practise this pattern...",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    BasicTextField(
                                        value = grammarState.userSentence,
                                        onValueChange = onGrammarAttemptChange,
                                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                                            color = MaterialTheme.colorScheme.onSurface
                                        ),
                                        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("grammar_drill_input")
                                    )
                                }
                                if (voiceController.isAvailable()) {
                                    Surface(
                                        shape = CircleShape,
                                        color = if (isDictating) TerracottaAccent else if (isDark) DarkSlateContainer else WarmSandContainer
                                    ) {
                                        IconButton(
                                            onClick = {
                                                if (isDictating) {
                                                    voiceController.stopListening()
                                                    if (livePartial.isNotBlank()) {
                                                        onGrammarAttemptChange(livePartial)
                                                        livePartial = ""
                                                    }
                                                } else if (micPermission.isGranted) {
                                                    voiceHint = null
                                                    voiceController.startListening(ExaminerAccent.BRITISH)
                                                } else if (micPermission.wasDeniedPermanently) {
                                                    micPermission.openAppSettings()
                                                } else {
                                                    pendingMicStart = true
                                                    micPermission.requestPermission()
                                                }
                                            },
                                            enabled = !grammarState.isChecking,
                                            modifier = Modifier
                                                .size(40.dp)
                                                .testTag("grammar_drill_mic_button")
                                        ) {
                                            Icon(
                                                imageVector = if (isDictating) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                                contentDescription = stringResource(R.string.cd_mic_record),
                                                tint = if (isDictating) Color.White else MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                            if (guide != null && guide.starterPrompts.isNotEmpty()) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    guide.starterPrompts.take(2).forEach { starter ->
                                        Surface(
                                            shape = CircleShape,
                                            color = if (isDark) DarkSlateContainer else WarmSandContainer,
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .clickable { onGrammarAttemptChange(starter) }
                                        ) {
                                            Text(
                                                text = starter,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Button(
                        onClick = { onSubmitGrammarAttempt(activeWeakness) },
                        enabled = !grammarState.isChecking && grammarState.userSentence.isNotBlank(),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("grammar_drill_submit")
                    ) {
                        if (grammarState.isChecking) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Checking...")
                        } else {
                            Text("Check My Sentence", style = MaterialTheme.typography.titleSmall)
                        }
                    }

                    grammarState.errorMessage?.let { err ->
                        AiErrorBanner(message = err)
                    }

                    grammarState.feedback?.let { fb ->
                        val statusColor = if (fb.isCorrect) MasteryEmerald else GentleRose
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            color = statusColor.copy(alpha = 0.08f),
                            border = BorderStroke(1.dp, statusColor.copy(alpha = 0.35f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = if (fb.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                        contentDescription = null,
                                        tint = statusColor,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = if (fb.isCorrect) "Rule Mastered (+14% Mastery)" else "Needs Refinement (+4% Practice)",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Text(
                                    text = fb.correctedSentence,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = fb.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // 5. ALL PRACTICAL GRAMMAR TRACKS Pill Selector + Fix Recurring Mistakes Card (Mockup 09)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "ALL PRACTICAL GRAMMAR TRACKS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 1.0.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(visibleWeaknesses, key = { "track_${it.id}" }) { item ->
                            val selected = activeWeakness.id == item.id
                            Surface(
                                shape = CircleShape,
                                color = if (selected) {
                                    MaterialTheme.colorScheme.primary
                                } else if (isDark) {
                                    DarkSlateContainer
                                } else {
                                    WarmSandContainer
                                },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(CircleShape)
                                    .clickable {
                                        voiceHint = null
                                        onSelectWeakness(item)
                                    }
                                    .testTag("grammar_selector_${item.id}")
                            ) {
                                Box(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = item.category,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily
                                        ),
                                        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    AtelierCard(
                        onClick = {
                            val lowest = weaknesses.minByOrNull { it.masteryPercent } ?: activeWeakness
                            onSelectWeakness(lowest)
                        },
                        modifier = Modifier.testTag("weakness_card_${activeWeakness.id}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "Fix Recurring Mistakes",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Your practice patterns shape the next drill.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Jump to priority weakness",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
