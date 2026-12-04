package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.GrammarTrack
import com.example.data.model.GrammarTrackCatalog
import com.example.ui.GrammarLabUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.LiveSpeechCaptionPill
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker
import com.example.util.VoiceCaptureController
import com.example.util.rememberMicrophonePermissionState

private fun masteryAccentColor(percent: Int): Color = when {
    percent >= 75 -> MasteryEmerald
    percent >= 50 -> OxfordTeal
    else -> CautionAmber
}

private fun masteryTierLabel(percent: Int): String = when {
    percent >= 80 -> "Strong Mastery"
    percent >= 55 -> "Building Consistency"
    else -> "Priority Focus"
}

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
    var selectedTrack by remember { mutableStateOf(GrammarTrack.ALL) }
    val trackCounts = remember(weaknesses) {
        buildMap {
            put(GrammarTrack.ALL, weaknesses.size)
            GrammarTrack.entries.filter { it != GrammarTrack.ALL }.forEach { track ->
                put(track, weaknesses.count { GrammarTrackCatalog.trackFor(it) == track })
            }
        }
    }
    val visibleWeaknesses = remember(weaknesses, selectedTrack) {
        if (selectedTrack == GrammarTrack.ALL) weaknesses
        else weaknesses.filter { GrammarTrackCatalog.trackFor(it) == selectedTrack }
    }
    val activeWeakness = visibleWeaknesses.firstOrNull { it.id == grammarState.selectedWeaknessId }
        ?: visibleWeaknesses.firstOrNull()
        ?: weaknesses.firstOrNull()
    val avgMastery = if (weaknesses.isEmpty()) 0 else weaknesses.map { it.masteryPercent }.average().toInt()
    val priorityWeakness = weaknesses.minByOrNull { it.masteryPercent }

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

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // 1. High-Contrast Editorial Hero Summary Banner
        item {
            GrammarMasteryHeroCard(
                avgMasteryPercent = avgMastery,
                trackedCount = weaknesses.size,
                priorityLabel = priorityWeakness?.category
            )
        }

        if (weaknesses.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MasteryEmerald,
                            modifier = Modifier.size(36.dp)
                        )
                        Text("No Grammar Weaknesses Logged Yet", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Complete a Speaking or Writing practice session and FluentPath AI will automatically track recurring patterns here.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            // 2. Practical Grammar Track Filter Strip
            item {
                GrammarTrackFilterStrip(
                    selectedTrack = selectedTrack,
                    trackCounts = trackCounts,
                    onSelectTrack = { track ->
                        selectedTrack = track
                        val nextInTrack = if (track == GrammarTrack.ALL) {
                            weaknesses.firstOrNull()
                        } else {
                            weaknesses.firstOrNull { GrammarTrackCatalog.trackFor(it) == track }
                        }
                        if (nextInTrack != null) {
                            voiceHint = null
                            onSelectWeakness(nextInTrack)
                        }
                    }
                )
            }

            // 3. Quick-Switch Pattern Selector Strip (filtered by practical track)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "SELECT FOCUS PATTERN",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${visibleWeaknesses.size} in ${selectedTrack.shortLabel}",
                            style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(end = 6.dp)
                    ) {
                        items(visibleWeaknesses, key = { "chip_${it.id}" }) { item ->
                            val selected = activeWeakness?.id == item.id
                            val tierColor = masteryAccentColor(item.masteryPercent)
                            val guide = remember(item.category, item.skillDomain) { GrammarTrackCatalog.guideFor(item) }

                            Surface(
                                modifier = Modifier
                                    .widthIn(min = 178.dp, max = 240.dp)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable {
                                        voiceHint = null
                                        onSelectWeakness(item)
                                    }
                                    .testTag("grammar_selector_${item.id}"),
                                shape = RoundedCornerShape(18.dp),
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    if (selected) 0.dp else 1.dp,
                                    if (selected) Color.Transparent else MaterialTheme.colorScheme.outlineVariant
                                ),
                                shadowElevation = if (selected) 5.dp else 1.dp
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = guide.track.shortLabel.uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (selected) Color(0xFFFFE5B4) else MaterialTheme.colorScheme.secondary
                                        )
                                        Surface(
                                            shape = CircleShape,
                                            color = if (selected) Color.White.copy(alpha = 0.2f) else tierColor.copy(alpha = 0.14f)
                                        ) {
                                            Text(
                                                text = "${item.masteryPercent}%",
                                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                                color = if (selected) Color.White else tierColor,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = item.category,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = guide.impactBadge,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (selected) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. Spotlight Active Grammar Studio (High-Contrast Before/After + Rule + Gemini Drill)
            if (activeWeakness != null) {
                item(key = "spotlight_${activeWeakness.id}") {
                    ActiveGrammarSpotlightCard(
                        weakness = activeWeakness,
                        grammarState = grammarState,
                        isDictating = isDictating,
                        livePartial = livePartial,
                        voiceHint = voiceHint,
                        canUseVoice = voiceController.isAvailable(),
                        onPlayAudio = { text -> ttsSpeaker.speak(text, ExaminerAccent.BRITISH) },
                        onToggleMic = {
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
                        onAttemptChange = onGrammarAttemptChange,
                        onSubmit = { onSubmitGrammarAttempt(activeWeakness) }
                    )
                }
            }

            // 4. Filtered Practical Grammar Ledger (High-Contrast Overview Cards with Top Tip Preview)
            item {
                Text(
                    text = if (selectedTrack == GrammarTrack.ALL) {
                        "ALL PRACTICAL GRAMMAR TRACKS (${visibleWeaknesses.size})"
                    } else {
                        "${selectedTrack.label.uppercase()} TRACK (${visibleWeaknesses.size})"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            items(visibleWeaknesses, key = { it.id }) { item ->
                val selected = activeWeakness?.id == item.id
                val tierColor = masteryAccentColor(item.masteryPercent)
                val guide = remember(item.category, item.skillDomain) { GrammarTrackCatalog.guideFor(item) }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onSelectWeakness(item) }
                        .testTag("weakness_card_${item.id}"),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        if (selected) 2.dp else 1.dp,
                        if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                    ),
                    shadowElevation = if (selected) 4.dp else 1.dp
                ) {
                    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                        // High-visibility mastery accent bar on left edge
                        Box(
                            modifier = Modifier
                                .width(6.dp)
                                .fillMaxHeight()
                                .background(if (selected) MaterialTheme.colorScheme.primary else tierColor)
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerHigh
                                    ) {
                                        Text(
                                            text = guide.track.shortLabel.uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Text(
                                        text = guide.impactBadge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Text(
                                        text = if (selected) "Active Focus" else "Practice",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = item.category,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${item.masteryPercent}%",
                                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                                    color = tierColor,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            // Crisp mastery bar
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth((item.masteryPercent / 100f).coerceIn(0.05f, 1f))
                                        .height(8.dp)
                                        .clip(CircleShape)
                                        .background(tierColor)
                                )
                            }

                            // Compact high-contrast preview of top practical tip
                            guide.tips.firstOrNull()?.let { topTip ->
                                Text(
                                    text = "Tip: $topTip",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
private fun GrammarMasteryHeroCard(
    avgMasteryPercent: Int,
    trackedCount: Int,
    priorityLabel: String?
) {
    val animatedFraction by animateFloatAsState(
        targetValue = (avgMasteryPercent / 100f).coerceIn(0.05f, 1f),
        animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing),
        label = "grammarHeroMastery"
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 6.dp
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
                    Text(
                        text = "ADAPTIVE GRAMMAR ENGINE",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFE5B4)
                    )
                    Text(
                        text = "Fix Recurring Mistakes",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White
                    )
                    Text(
                        text = if (priorityLabel != null) {
                            "Priority focus: $priorityLabel"
                        } else {
                            "Personalized from your speaking & writing"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.TrendingUp,
                                contentDescription = null,
                                tint = Color(0xFFFFE5B4),
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "$trackedCount Active Patterns",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Circular Overall Mastery Ring
                Box(
                    modifier = Modifier.size(86.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(4.dp)) {
                        val strokePx = 8.dp.toPx()
                        drawArc(
                            color = Color.White.copy(alpha = 0.18f),
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = strokePx, cap = StrokeCap.Round),
                            size = Size(size.width, size.height)
                        )
                        drawArc(
                            brush = Brush.sweepGradient(
                                listOf(Color(0xFF56E0C2), WarmGold, Color(0xFF56E0C2))
                            ),
                            startAngle = -90f,
                            sweepAngle = 360f * animatedFraction,
                            useCenter = false,
                            style = Stroke(width = strokePx, cap = StrokeCap.Round),
                            size = Size(size.width, size.height)
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$avgMasteryPercent%",
                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFamily),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "MASTERY",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                            color = Color(0xFFFFE5B4)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ActiveGrammarSpotlightCard(
    weakness: WeaknessRecordEntity,
    grammarState: GrammarLabUiState,
    isDictating: Boolean,
    livePartial: String,
    voiceHint: String?,
    canUseVoice: Boolean,
    onPlayAudio: (String) -> Unit,
    onToggleMic: () -> Unit,
    onAttemptChange: (String) -> Unit,
    onSubmit: () -> Unit
) {
    val tierColor = masteryAccentColor(weakness.masteryPercent)
    val guide = remember(weakness.category, weakness.skillDomain) { GrammarTrackCatalog.guideFor(weakness) }
    val animatedProgress by animateFloatAsState(
        targetValue = (weakness.masteryPercent / 100f).coerceIn(0.06f, 1f),
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "activeGrammarMastery"
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
        shadowElevation = 5.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Pattern Title & Metadata Badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = weakness.skillDomain.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "OBSERVED ${weakness.occurrences}×",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
                Text(
                    text = masteryTierLabel(weakness.masteryPercent),
                    style = MaterialTheme.typography.labelMedium,
                    color = tierColor,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Text(
                text = weakness.category,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Prominent Mastery Progress Gauge
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Current Pattern Mastery",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "${weakness.masteryPercent}%",
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                        color = tierColor,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedProgress)
                            .height(10.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(tierColor.copy(alpha = 0.85f), tierColor)
                                )
                            )
                    )
                }
            }

            // Monospace Quick Formula Strip
            GrammarQuickFormulaBanner(guide = guide)

            // High-Contrast AVOID vs TARGET Comparison Cards
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // AVOID (Observed Error)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = GentleRose.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, GentleRose.copy(alpha = 0.28f))
                ) {
                    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                        Box(
                            modifier = Modifier
                                .width(5.dp)
                                .fillMaxHeight()
                                .background(GentleRose)
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Cancel,
                                    contentDescription = null,
                                    tint = GentleRose,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "AVOID · OBSERVED MISTAKE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = GentleRose,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "\"${weakness.exampleMistake}\"",
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    textDecoration = TextDecoration.LineThrough
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // TARGET (Natural Band 7.5+ Correction with Audio Playback)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MasteryEmerald.copy(alpha = 0.09f),
                    border = BorderStroke(1.dp, MasteryEmerald.copy(alpha = 0.35f))
                ) {
                    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                        Box(
                            modifier = Modifier
                                .width(5.dp)
                                .fillMaxHeight()
                                .background(MasteryEmerald)
                        )
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 14.dp, end = 8.dp, top = 12.dp, bottom = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = MasteryEmerald,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "TARGET · NATURAL STRUCTURE",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MasteryEmerald,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "\"${weakness.correction}\"",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = MasteryEmerald.copy(alpha = 0.16f)
                            ) {
                                IconButton(
                                    onClick = { onPlayAudio(weakness.correction) },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("grammar_listen_target")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = stringResource(R.string.cd_play_audio),
                                        tint = MasteryEmerald
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Clear Rule Breakdown Callout
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = WarmGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = "GRAMMAR RULE",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = weakness.ruleExplanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Actionable Practical Tips & Quick Hacks
            GrammarPracticalTipsCard(tips = guide.tips)

            // Active Recall Drill Input + Quick Starters + Voice Dictation + Live Check CTA
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ACTIVE RECALL DRILL",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedButton(
                        onClick = { onAttemptChange(weakness.correction) },
                        shape = CircleShape,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp),
                        modifier = Modifier.testTag("grammar_try_example_button")
                    ) {
                        Text("Try Example", style = MaterialTheme.typography.labelSmall)
                    }
                }

                GrammarStarterChipsRow(
                    starters = guide.starterPrompts,
                    onPickStarter = { starter -> onAttemptChange(starter) }
                )

                AnimatedVisibility(visible = isDictating) {
                    LiveSpeechCaptionPill(
                        statusLabel = "Listening — speak your corrected sentence...",
                        partialText = livePartial,
                        isTranscribing = false
                    )
                }

                voiceHint?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = grammarState.userSentence,
                        onValueChange = onAttemptChange,
                        label = { Text("Write or speak a corrected sentence") },
                        placeholder = { Text("Apply '${weakness.category}' in your own sentence...") },
                        minLines = 2,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("grammar_drill_input")
                    )
                    if (canUseVoice) {
                        Surface(
                            shape = CircleShape,
                            color = if (isDictating) TerracottaAccent else MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.padding(top = 6.dp)
                        ) {
                            IconButton(
                                onClick = onToggleMic,
                                enabled = !grammarState.isChecking,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("grammar_drill_mic_button")
                            ) {
                                Icon(
                                    imageVector = if (isDictating) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                    contentDescription = stringResource(R.string.cd_mic_record),
                                    tint = if (isDictating) Color.White else MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }

                Button(
                    onClick = onSubmit,
                    enabled = !grammarState.isChecking && grammarState.userSentence.isNotBlank(),
                    shape = RoundedCornerShape(16.dp),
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
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Checking your sentence...")
                    } else {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Check My Sentence", style = MaterialTheme.typography.titleSmall)
                    }
                }

                grammarState.errorMessage?.let { err ->
                    AiErrorBanner(message = err)
                }

                // High-Contrast Gemini Feedback Card
                grammarState.feedback?.let { fb ->
                    val statusColor = if (fb.isCorrect) MasteryEmerald else GentleRose
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = statusColor.copy(alpha = 0.09f),
                        border = BorderStroke(1.2.dp, statusColor.copy(alpha = 0.4f))
                    ) {
                        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                            Box(
                                modifier = Modifier
                                    .width(5.dp)
                                    .fillMaxHeight()
                                    .background(statusColor)
                            )
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = if (fb.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                        contentDescription = null,
                                        tint = statusColor,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = if (fb.isCorrect) "Rule Mastered! (+14% Mastery)" else "Needs Refinement (+4% Practice)",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surface
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(start = 12.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "POLISHED SENTENCE",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = fb.correctedSentence,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                        IconButton(
                                            onClick = { onPlayAudio(fb.correctedSentence) },
                                            modifier = Modifier.size(36.dp)
                                        ) {
                                            Icon(
                                                Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = stringResource(R.string.cd_play_audio),
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = fb.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
