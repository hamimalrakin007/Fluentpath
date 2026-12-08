package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.listening.IeltsListeningCatalog
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.WritingDraftEntity
import com.example.data.speaking.IeltsSpeakingCatalog
import com.example.data.writing.IeltsWritingCatalog
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import java.util.Calendar
import java.util.Locale

data class SkillCompletionMetrics(
    val id: String,
    val label: String,
    val route: String,
    val icon: ImageVector,
    val primaryColor: Color,
    val secondaryColor: Color,
    val academicCompleted: Int,
    val academicTotal: Int,
    val generalCompleted: Int,
    val generalTotal: Int,
    val totalAttempts: Int,
    val avgAccuracyPercent: Int?,
    val avgBand: Double?,
    val lastCompletedTitle: String?
) {
    val combinedCompleted: Int get() = academicCompleted + generalCompleted
    val combinedTotal: Int get() = academicTotal + generalTotal

    fun completedForFilter(filterIndex: Int): Int = when (filterIndex) {
        1 -> academicCompleted
        2 -> generalCompleted
        else -> combinedCompleted
    }

    fun totalForFilter(filterIndex: Int): Int = when (filterIndex) {
        1 -> academicTotal
        2 -> generalTotal
        else -> combinedTotal
    }

    fun rateForFilter(filterIndex: Int): Float {
        val denom = totalForFilter(filterIndex).coerceAtLeast(1)
        return (completedForFilter(filterIndex).toFloat() / denom.toFloat()).coerceIn(0f, 1f)
    }
}

data class RealtimeCatalogProgressSnapshot(
    val skills: List<SkillCompletionMetrics>,
    val completedTodayCount: Int,
    val totalMinutesToday: Int
)

fun computeRealtimeCatalogProgress(
    sessions: List<PracticeSessionEntity>,
    writingDrafts: List<WritingDraftEntity>,
    nowMs: Long = System.currentTimeMillis()
): RealtimeCatalogProgressSnapshot {
    val startOfTodayMs = Calendar.getInstance().apply {
        timeInMillis = nowMs
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
    val todaySessions = sessions.filter { it.timestampMs >= startOfTodayMs }

    // 1. Listening (30 Academic + 30 General)
    val listeningSessions = sessions.filter { it.module.equals("Listening", ignoreCase = true) }
    val listeningTitles = listeningSessions.map { it.title.trim().lowercase(Locale.US) }.toSet()
    val acListenDone = IeltsListeningCatalog.academicDrills.count { drill ->
        val norm = drill.title.trim().lowercase(Locale.US)
        norm in listeningTitles || listeningTitles.any { it.contains(norm) }
    }
    val gtListenDone = IeltsListeningCatalog.generalDrills.count { drill ->
        val norm = drill.title.trim().lowercase(Locale.US)
        norm in listeningTitles || listeningTitles.any { it.contains(norm) }
    }

    // 2. Writing (30 Academic + 30 General)
    val writingSessions = sessions.filter { it.module.equals("Writing", ignoreCase = true) }
    val writingSessionTitles = writingSessions.map { it.title.trim().lowercase(Locale.US) }.toSet()
    val writingDraftIds = writingDrafts.map { it.promptId.trim().lowercase(Locale.US) }.toSet()
    val writingDraftTitles = writingDrafts.map { it.promptTitle.trim().lowercase(Locale.US) }.toSet()

    val acWriteDone = IeltsWritingCatalog.academicTasks.count { task ->
        val idNorm = task.id.trim().lowercase(Locale.US)
        val titleNorm = task.title.trim().lowercase(Locale.US)
        idNorm in writingDraftIds ||
            titleNorm in writingDraftTitles ||
            titleNorm in writingSessionTitles ||
            writingSessionTitles.any { it.contains(titleNorm) }
    }
    val gtWriteDone = IeltsWritingCatalog.generalTasks.count { task ->
        val idNorm = task.id.trim().lowercase(Locale.US)
        val titleNorm = task.title.trim().lowercase(Locale.US)
        idNorm in writingDraftIds ||
            titleNorm in writingDraftTitles ||
            titleNorm in writingSessionTitles ||
            writingSessionTitles.any { it.contains(titleNorm) }
    }

    // 3. Speaking (30 Academic + 30 General)
    val speakingSessions = sessions.filter { it.module.equals("Speaking", ignoreCase = true) }
    val speakingTitles = speakingSessions.map { it.title.trim().lowercase(Locale.US) }.toSet()

    val acSpeakDone = IeltsSpeakingCatalog.academicTasks.count { task ->
        val topicNorm = task.topic.trim().lowercase(Locale.US)
        val fullNorm = "part ${task.part}: $topicNorm"
        fullNorm in speakingTitles || speakingTitles.any { it.contains(topicNorm) }
    }
    val gtSpeakDone = IeltsSpeakingCatalog.generalTasks.count { task ->
        val topicNorm = task.topic.trim().lowercase(Locale.US)
        val fullNorm = "part ${task.part}: $topicNorm"
        fullNorm in speakingTitles || speakingTitles.any { it.contains(topicNorm) }
    }

    fun avgAccuracy(list: List<PracticeSessionEntity>): Int? =
        if (list.isEmpty()) null else list.map { it.accuracyPercent }.average().toInt()

    fun avgBand(list: List<PracticeSessionEntity>): Double? {
        val bands = list.mapNotNull { it.estimatedBand }
        return if (bands.isEmpty()) null else bands.average()
    }

    val metrics = listOf(
        SkillCompletionMetrics(
            id = "listening",
            label = "Listening",
            route = "listening_lab",
            icon = Icons.Rounded.Headphones,
            primaryColor = OxfordTeal,
            secondaryColor = MasteryEmerald,
            academicCompleted = acListenDone,
            academicTotal = IeltsListeningCatalog.academicDrills.size,
            generalCompleted = gtListenDone,
            generalTotal = IeltsListeningCatalog.generalDrills.size,
            totalAttempts = listeningSessions.size,
            avgAccuracyPercent = avgAccuracy(listeningSessions),
            avgBand = avgBand(listeningSessions),
            lastCompletedTitle = listeningSessions.firstOrNull()?.title
        ),
        SkillCompletionMetrics(
            id = "writing",
            label = "Writing",
            route = "writing_studio",
            icon = Icons.Rounded.EditNote,
            primaryColor = SlateIndigo,
            secondaryColor = Color(0xFF818CF8),
            academicCompleted = acWriteDone,
            academicTotal = IeltsWritingCatalog.academicTasks.size,
            generalCompleted = gtWriteDone,
            generalTotal = IeltsWritingCatalog.generalTasks.size,
            totalAttempts = maxOf(writingSessions.size, writingDrafts.size),
            avgAccuracyPercent = avgAccuracy(writingSessions),
            avgBand = avgBand(writingSessions),
            lastCompletedTitle = writingSessions.firstOrNull()?.title ?: writingDrafts.firstOrNull()?.promptTitle
        ),
        SkillCompletionMetrics(
            id = "speaking",
            label = "Speaking",
            route = "speaking_lab",
            icon = Icons.Rounded.Mic,
            primaryColor = TerracottaAccent,
            secondaryColor = WarmGold,
            academicCompleted = acSpeakDone,
            academicTotal = IeltsSpeakingCatalog.academicTasks.size,
            generalCompleted = gtSpeakDone,
            generalTotal = IeltsSpeakingCatalog.generalTasks.size,
            totalAttempts = speakingSessions.size,
            avgAccuracyPercent = avgAccuracy(speakingSessions),
            avgBand = avgBand(speakingSessions),
            lastCompletedTitle = speakingSessions.firstOrNull()?.title
        )
    )

    return RealtimeCatalogProgressSnapshot(
        skills = metrics,
        completedTodayCount = todaySessions.size,
        totalMinutesToday = todaySessions.sumOf { it.durationMinutes }
    )
}

/**
 * Interactive data-driven real-time progress visualization card rendered natively with Jetpack Compose Canvas.
 * Tracks completion rates across all 180 Listening, Writing, and Speaking tasks (30 Academic + 30 General each)
 * with smooth animated concentric arcs, grouped Academic/General bars, and tap-to-inspect telemetry.
 */
@Composable
fun TaskCompletionVisualizationCard(
    snapshot: RealtimeCatalogProgressSnapshot,
    onNavigateRoute: (String) -> Unit,
    modifier: Modifier = Modifier,
    trackFilter: Int? = null,
    onTrackFilterChange: ((Int) -> Unit)? = null,
    selectedSkillId: String? = null,
    onSelectSkillId: ((String) -> Unit)? = null
) {
    val isDark = LocalFluentPathDarkTheme.current
    var internalTrackFilter by rememberSaveable { mutableIntStateOf(0) } // 0 = All (180), 1 = Academic (90), 2 = General (90)
    var internalSelectedSkillId by rememberSaveable { mutableStateOf("listening") }
    val activeTrackFilter = trackFilter ?: internalTrackFilter
    val activeSelectedSkillId = selectedSkillId ?: internalSelectedSkillId
    val setTrackFilter: (Int) -> Unit = { next ->
        internalTrackFilter = next
        onTrackFilterChange?.invoke(next)
    }
    val setSelectedSkillId: (String) -> Unit = { next ->
        internalSelectedSkillId = next
        onSelectSkillId?.invoke(next)
    }

    val selectedSkill = snapshot.skills.firstOrNull { it.id == activeSelectedSkillId } ?: snapshot.skills.first()
    val totalCompleted = snapshot.skills.sumOf { it.completedForFilter(activeTrackFilter) }
    val totalTasks = snapshot.skills.sumOf { it.totalForFilter(activeTrackFilter) }.coerceAtLeast(1)
    val overallPct = ((totalCompleted.toFloat() / totalTasks.toFloat()) * 100f)

    val animatedOverallPct by animateFloatAsState(
        targetValue = overallPct,
        animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing),
        label = "overallCompletionPct"
    )

    val filterLabels = listOf(
        0 to "All (180)",
        1 to "Academic (90)",
        2 to "General (90)"
    )

    AtelierCard(
        modifier = modifier.testTag("progress_task_completion_chart"),
        cornerRadius = 24.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header + Live Real-Time Pulse Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "REAL-TIME COMPLETION ANALYTICS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 1.sp,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "Listening, Writing & Speaking",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = FrauncesFontFamily,
                            fontWeight = FontWeight.Medium
                        ),
                        color = adaptiveCardTitleColor()
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = MasteryEmerald.copy(alpha = if (isDark) 0.22f else 0.14f),
                    border = BorderStroke(1.dp, MasteryEmerald.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(MasteryEmerald)
                        )
                        Text(
                            text = "LIVE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            ),
                            color = if (isDark) Color(0xFF6EE7B7) else OxfordTeal
                        )
                    }
                }
            }

            // Frosted Segmented Track Switcher (All / Academic / General)
            FrostedGlassSurface(
                shape = CircleShape,
                blurRadius = 12.dp,
                elevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    filterLabels.forEach { (idx, label) ->
                        val active = activeTrackFilter == idx
                        Surface(
                            shape = CircleShape,
                            color = if (active) MaterialTheme.colorScheme.primary else Color.Transparent,
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clip(CircleShape)
                                .clickable { setTrackFilter(idx) }
                                .testTag("progress_chart_track_$idx")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(vertical = 8.dp)
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 10.5.sp
                                    ),
                                    color = if (active) MaterialTheme.colorScheme.onPrimary else adaptiveCardSubtitleColor(),
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            // Dynamic Concentric Multi-Ring Visualization + Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ConcentricCompletionRings(
                    skills = snapshot.skills,
                    trackFilter = activeTrackFilter,
                    selectedSkillId = selectedSkill.id,
                    overallPct = animatedOverallPct,
                    totalCompleted = totalCompleted,
                    totalTasks = totalTasks,
                    modifier = Modifier.size(148.dp)
                )

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    snapshot.skills.forEach { skill ->
                        val isSelected = skill.id == selectedSkill.id
                        val done = skill.completedForFilter(activeTrackFilter)
                        val total = skill.totalForFilter(activeTrackFilter)
                        val pct = (skill.rateForFilter(activeTrackFilter) * 100).toInt()
                        val displayColor = adaptiveCardAccentColor(skill.primaryColor)

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) {
                                displayColor.copy(alpha = if (isDark) 0.22f else 0.13f)
                            } else {
                                Color.Transparent
                            },
                            border = if (isSelected) {
                                BorderStroke(1.1.dp, displayColor.copy(alpha = 0.55f))
                            } else {
                                BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { setSelectedSkillId(skill.id) }
                                .testTag("progress_chart_legend_${skill.id}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .clip(CircleShape)
                                            .background(displayColor)
                                    )
                                    Column {
                                        Text(
                                            text = skill.label,
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                            ),
                                            color = adaptiveCardTitleColor()
                                        )
                                        Text(
                                            text = "$done / $total done",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = JetBrainsMonoFamily,
                                                fontSize = 10.sp
                                            ),
                                            color = adaptiveCardSubtitleColor()
                                        )
                                    }
                                }
                                Text(
                                    text = "$pct%",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = displayColor
                                )
                            }
                        }
                    }
                }
            }

            // Interactive Horizontal Data-Driven Bar Chart with Gridlines (Academic vs General Split)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "COMPLETION RATE BY SKILL",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 0.8.sp,
                            fontSize = 10.sp
                        ),
                        color = adaptiveCardSubtitleColor()
                    )
                    Text(
                        text = if (snapshot.completedTodayCount > 0) {
                            "${snapshot.completedTodayCount} logged today · ${snapshot.totalMinutesToday}m"
                        } else {
                            "Tap any skill to inspect"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                SkillCompletionBarChartCanvas(
                    skills = snapshot.skills,
                    trackFilter = activeTrackFilter,
                    selectedSkillId = selectedSkill.id,
                    onSelectSkill = setSelectedSkillId
                )
            }

            // Tap-to-Inspect Dynamic Detail Card for Selected Skill
            AnimatedContent(
                targetState = selectedSkill,
                label = "selectedSkillDetail"
            ) { skill ->
                val accent = adaptiveCardAccentColor(skill.primaryColor)
                FrostedGlassSurface(
                    shape = RoundedCornerShape(18.dp),
                    blurRadius = 14.dp,
                    accentTint = skill.primaryColor,
                    elevation = 3.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                PopIconBadge(
                                    icon = skill.icon,
                                    accentColor = skill.primaryColor,
                                    secondaryColor = skill.secondaryColor,
                                    size = 38.dp,
                                    iconSize = 19.dp
                                )
                                Column {
                                    Text(
                                        text = "${skill.label} Breakdown",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontFamily = FrauncesFontFamily,
                                            fontWeight = FontWeight.SemiBold
                                        ),
                                        color = adaptiveCardTitleColor()
                                    )
                                    Text(
                                        text = "Academic ${skill.academicCompleted}/${skill.academicTotal} · General ${skill.generalCompleted}/${skill.generalTotal}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontSize = 10.5.sp
                                        ),
                                        color = adaptiveCardSubtitleColor()
                                    )
                                }
                            }
                            if (skill.avgBand != null) {
                                Surface(
                                    shape = CircleShape,
                                    color = accent.copy(alpha = 0.16f)
                                ) {
                                    Text(
                                        text = String.format(Locale.US, "Avg %.1f", skill.avgBand),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = accent,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        if (!skill.lastCompletedTitle.isNullOrBlank()) {
                            Text(
                                text = "Latest: ${skill.lastCompletedTitle}",
                                style = MaterialTheme.typography.bodySmall,
                                color = adaptiveCardSubtitleColor(),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Button(
                            onClick = { onNavigateRoute(skill.route) },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("progress_continue_${skill.id}")
                        ) {
                            Text(
                                text = "Continue ${skill.label} (${skill.combinedTotal - skill.combinedCompleted} left)",
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConcentricCompletionRings(
    skills: List<SkillCompletionMetrics>,
    trackFilter: Int,
    selectedSkillId: String,
    overallPct: Float,
    totalCompleted: Int,
    totalTasks: Int,
    modifier: Modifier = Modifier
) {
    val isDark = LocalFluentPathDarkTheme.current
    val trackBg = if (isDark) Color.White.copy(alpha = 0.10f) else Color(0xFF0D2B2F).copy(alpha = 0.08f)

    val animRates = skills.map { skill ->
        animateFloatAsState(
            targetValue = skill.rateForFilter(trackFilter),
            animationSpec = spring(dampingRatio = 0.72f, stiffness = 220f),
            label = "ring_${skill.id}"
        ).value
    }
    val ringColors = skills.map { adaptiveCardAccentColor(it.primaryColor) }

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = 9.dp.toPx()
            val gapPx = 5.5.dp.toPx()

            skills.forEachIndexed { idx, skill ->
                val inset = strokePx / 2f + idx * (strokePx + gapPx)
                val arcSize = Size(
                    width = (size.width - inset * 2f).coerceAtLeast(10f),
                    height = (size.height - inset * 2f).coerceAtLeast(10f)
                )
                val topLeft = Offset(inset, inset)
                val isSelected = skill.id == selectedSkillId
                val color = ringColors[idx]

                drawArc(
                    color = trackBg,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )

                val sweep = (animRates[idx] * 360f).let { raw ->
                    if (skill.completedForFilter(trackFilter) > 0) raw.coerceAtLeast(14f) else 0f
                }
                if (sweep > 0f) {
                    if (isSelected) {
                        drawArc(
                            color = color.copy(alpha = 0.28f),
                            startAngle = -90f,
                            sweepAngle = sweep,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokePx + 4.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                    drawArc(
                        color = color,
                        startAngle = -90f,
                        sweepAngle = sweep,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = strokePx, cap = StrokeCap.Round)
                    )
                }
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = String.format(Locale.US, "%.0f%%", overallPct),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp
                ),
                color = adaptiveCardTitleColor()
            )
            Text(
                text = "$totalCompleted/$totalTasks",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontSize = 10.sp
                ),
                color = adaptiveCardSubtitleColor()
            )
        }
    }
}

@Composable
private fun SkillCompletionBarChartCanvas(
    skills: List<SkillCompletionMetrics>,
    trackFilter: Int,
    selectedSkillId: String,
    onSelectSkill: (String) -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    val gridColor = if (isDark) Color.White.copy(alpha = 0.10f) else Color(0xFF0D2B2F).copy(alpha = 0.10f)
    val trackColor = if (isDark) Color.White.copy(alpha = 0.08f) else Color(0xFF0D2B2F).copy(alpha = 0.07f)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        skills.forEach { skill ->
            val isSelected = skill.id == selectedSkillId
            val primaryAccent = adaptiveCardAccentColor(skill.primaryColor)
            val secondaryAccent = adaptiveCardAccentColor(skill.secondaryColor)
            val targetRate = skill.rateForFilter(trackFilter)
            val animRate by animateFloatAsState(
                targetValue = targetRate,
                animationSpec = spring(dampingRatio = 0.74f, stiffness = 240f),
                label = "bar_${skill.id}"
            )
            val acRatio = if (trackFilter == 0 && skill.combinedTotal > 0) {
                skill.academicCompleted.toFloat() / skill.combinedTotal.toFloat()
            } else {
                animRate
            }
            val animAcRatio by animateFloatAsState(
                targetValue = acRatio,
                animationSpec = spring(dampingRatio = 0.74f, stiffness = 240f),
                label = "bar_ac_${skill.id}"
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onSelectSkill(skill.id) }
                    .padding(vertical = 3.dp)
                    .testTag("progress_bar_row_${skill.id}"),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = skill.label,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        ),
                        color = if (isSelected) primaryAccent else adaptiveCardTitleColor()
                    )
                    Text(
                        text = "${skill.completedForFilter(trackFilter)} / ${skill.totalForFilter(trackFilter)} (${(targetRate * 100).toInt()}%)",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.5.sp
                        ),
                        color = adaptiveCardSubtitleColor()
                    )
                }

                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                ) {
                    val corner = CornerRadius(size.height / 2f, size.height / 2f)

                    // Subtle background bar track
                    drawRoundRect(
                        color = trackColor,
                        size = size,
                        cornerRadius = corner
                    )

                    // Vertical 25 / 50 / 75% reference tick lines
                    listOf(0.25f, 0.50f, 0.75f).forEach { tick ->
                        val x = size.width * tick
                        drawLine(
                            color = gridColor,
                            start = Offset(x, 0f),
                            end = Offset(x, size.height),
                            strokeWidth = 1.dp.toPx(),
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f, 4f), 0f)
                        )
                    }

                    // Animated total fill bar
                    val fillW = (size.width * animRate).let { w ->
                        if (skill.completedForFilter(trackFilter) > 0) w.coerceAtLeast(size.height) else 0f
                    }
                    if (fillW > 0f) {
                        drawRoundRect(
                            brush = Brush.horizontalGradient(
                                colors = listOf(primaryAccent, secondaryAccent),
                                startX = 0f,
                                endX = fillW.coerceAtLeast(1f)
                            ),
                            size = Size(fillW, size.height),
                            cornerRadius = corner
                        )
                        // Subtle Academic portion divider when viewing All (180)
                        if (trackFilter == 0 && skill.academicCompleted > 0 && skill.generalCompleted > 0) {
                            val splitX = (size.width * animAcRatio).coerceIn(4f, fillW - 4f)
                            drawLine(
                                color = Color.White.copy(alpha = 0.8f),
                                start = Offset(splitX, 2.dp.toPx()),
                                end = Offset(splitX, size.height - 2.dp.toPx()),
                                strokeWidth = 1.5.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }
            }
        }

        // X-Axis ticks (0% · 25% · 50% · 75% · 100%)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("0%", "25%", "50%", "75%", "100%").forEach { tick ->
                Text(
                    text = tick,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 9.5.sp
                    ),
                    color = adaptiveCardSubtitleColor().copy(alpha = 0.75f)
                )
            }
        }
    }
}
