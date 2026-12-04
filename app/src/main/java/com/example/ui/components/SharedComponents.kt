package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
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
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.TeachingMode
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.util.MicPermissionState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Subtle warm atmospheric gradient wash behind screens so layouts feel curated
 * and dimensional rather than flat monochrome walls.
 */
@Composable
fun Modifier.editorialBackdrop(): Modifier {
    val primaryTint = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
    val secondaryTint = WarmGold.copy(alpha = 0.09f)
    val base = MaterialTheme.colorScheme.background
    return this
        .background(base)
        .drawBehind {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(primaryTint, Color.Transparent),
                    center = Offset(size.width * 0.92f, size.height * 0.06f),
                    radius = size.width * 0.78f
                ),
                radius = size.width * 0.78f,
                center = Offset(size.width * 0.92f, size.height * 0.06f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(secondaryTint, Color.Transparent),
                    center = Offset(size.width * 0.08f, size.height * 0.24f),
                    radius = size.width * 0.65f
                ),
                radius = size.width * 0.65f,
                center = Offset(size.width * 0.08f, size.height * 0.24f)
            )
        }
}

@Composable
fun AiErrorBanner(
    message: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.errorContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

/**
 * Animated 240-degree editorial radial IELTS Band gauge with target tick indicator.
 */
@Composable
fun BandArcGauge(
    currentBand: Double,
    targetBand: Double,
    size: Dp = 126.dp,
    onDarkSurface: Boolean = true,
    modifier: Modifier = Modifier
) {
    val targetFraction = ((currentBand - 3.0) / 6.0).toFloat().coerceIn(0.06f, 1f)
    val goalFraction = ((targetBand - 3.0) / 6.0).toFloat().coerceIn(0.1f, 1f)
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "bandArcSweep"
    )

    val trackColor = if (onDarkSurface) Color.White.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceContainerHigh
    val primaryText = if (onDarkSurface) Color.White else MaterialTheme.colorScheme.onSurface
    val subText = if (onDarkSurface) Color(0xFFF6DCA8) else MaterialTheme.colorScheme.secondary

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
            val strokePx = 10.dp.toPx()
            val arcSize = Size(this.size.width, this.size.height)
            val startAngle = 150f
            val fullSweep = 240f

            // Background arc track
            drawArc(
                color = trackColor,
                startAngle = startAngle,
                sweepAngle = fullSweep,
                useCenter = false,
                style = Stroke(width = strokePx, cap = StrokeCap.Round),
                size = arcSize
            )

            // Active luminous gradient sweep
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(Color(0xFF56E0C2), WarmGold, Color(0xFFF4B956), Color(0xFF56E0C2))
                ),
                startAngle = startAngle,
                sweepAngle = fullSweep * animatedFraction,
                useCenter = false,
                style = Stroke(width = strokePx, cap = StrokeCap.Round),
                size = arcSize
            )

            // Target band glowing marker dot
            val goalAngleRad = (startAngle + fullSweep * goalFraction) * (PI / 180.0)
            val radius = this.size.minDimension / 2f
            val cx = this.size.width / 2f + (radius * cos(goalAngleRad)).toFloat()
            val cy = this.size.height / 2f + (radius * sin(goalAngleRad)).toFloat()
            drawCircle(
                color = Color.White,
                radius = 5.5.dp.toPx(),
                center = Offset(cx, cy)
            )
            drawCircle(
                color = WarmGold,
                radius = 3.5.dp.toPx(),
                center = Offset(cx, cy)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = String.format("%.1f", currentBand),
                style = MaterialTheme.typography.headlineLarge.copy(fontFamily = JetBrainsMonoFamily),
                color = primaryText,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "GOAL ${String.format("%.1f", targetBand)}",
                style = MaterialTheme.typography.labelSmall,
                color = subText
            )
        }
    }
}

/**
 * Custom Canvas 4-skill IELTS Radar/Diamond chart comparing current Speaking, Writing,
 * Reading, and Listening bands against the target polygon.
 */
@Composable
fun SkillRadarChart(
    speaking: Double,
    writing: Double,
    reading: Double,
    listening: Double,
    targetBand: Double,
    modifier: Modifier = Modifier
) {
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val currentColor = MaterialTheme.colorScheme.primary
    val targetColor = WarmGold

    val animSpeak by animateFloatAsState(((speaking - 3.0) / 6.0).toFloat().coerceIn(0.15f, 1f), spring(), label = "rSpeak")
    val animWrite by animateFloatAsState(((writing - 3.0) / 6.0).toFloat().coerceIn(0.15f, 1f), spring(), label = "rWrite")
    val animRead by animateFloatAsState(((reading - 3.0) / 6.0).toFloat().coerceIn(0.15f, 1f), spring(), label = "rRead")
    val animListen by animateFloatAsState(((listening - 3.0) / 6.0).toFloat().coerceIn(0.15f, 1f), spring(), label = "rListen")
    val targetNorm = ((targetBand - 3.0) / 6.0).toFloat().coerceIn(0.25f, 1f)

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Speaking · ${String.format("%.1f", speaking)}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Column(horizontalAlignment = Alignment.End, modifier = Modifier.width(74.dp)) {
                Text("Listening", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    String.format("%.1f", listening),
                    style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Canvas(
                modifier = Modifier
                    .size(174.dp)
                    .padding(10.dp)
            ) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val r = size.minDimension / 2f

                // Concentric diamond web levels
                listOf(0.33f, 0.66f, 1f).forEach { scale ->
                    val web = Path().apply {
                        moveTo(cx, cy - r * scale)
                        lineTo(cx + r * scale, cy)
                        lineTo(cx, cy + r * scale)
                        lineTo(cx - r * scale, cy)
                        close()
                    }
                    drawPath(web, color = gridColor, style = Stroke(width = 1.5f))
                }
                // Cross axes
                drawLine(gridColor, Offset(cx, cy - r), Offset(cx, cy + r), strokeWidth = 1.5f)
                drawLine(gridColor, Offset(cx - r, cy), Offset(cx + r, cy), strokeWidth = 1.5f)

                // Target dashed diamond
                val goalPath = Path().apply {
                    moveTo(cx, cy - r * targetNorm)
                    lineTo(cx + r * targetNorm, cy)
                    lineTo(cx, cy + r * targetNorm)
                    lineTo(cx - r * targetNorm, cy)
                    close()
                }
                drawPath(
                    path = goalPath,
                    color = targetColor,
                    style = Stroke(
                        width = 3.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
                    )
                )

                // Current band filled polygon
                val curPath = Path().apply {
                    moveTo(cx, cy - r * animSpeak)
                    lineTo(cx + r * animWrite, cy)
                    lineTo(cx, cy + r * animRead)
                    lineTo(cx - r * animListen, cy)
                    close()
                }
                drawPath(path = curPath, color = currentColor.copy(alpha = 0.22f))
                drawPath(path = curPath, color = currentColor, style = Stroke(width = 5f, cap = StrokeCap.Round))

                // Vertex glow nodes
                listOf(
                    Offset(cx, cy - r * animSpeak),
                    Offset(cx + r * animWrite, cy),
                    Offset(cx, cy + r * animRead),
                    Offset(cx - r * animListen, cy)
                ).forEach { pt ->
                    drawCircle(color = Color.White, radius = 8f, center = pt)
                    drawCircle(color = currentColor, radius = 5.5f, center = pt)
                }
            }
            Column(horizontalAlignment = Alignment.Start, modifier = Modifier.width(74.dp)) {
                Text("Writing", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    String.format("%.1f", writing),
                    style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        Text(
            text = "Reading · ${String.format("%.1f", reading)}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(currentColor))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Current profile", style = MaterialTheme.typography.bodySmall)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(targetColor))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Target (${String.format("%.1f", targetBand)})", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun TeachingModeSelector(
    selectedMode: TeachingMode,
    onSelect: (TeachingMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(5.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            TeachingMode.entries.forEach { mode ->
                val active = mode == selectedMode
                val icon = when (mode) {
                    TeachingMode.SUPPORTIVE_TUTOR -> Icons.Rounded.FavoriteBorder
                    TeachingMode.BALANCED_COACH -> Icons.Rounded.Balance
                    TeachingMode.EXAMINER -> Icons.Rounded.Gavel
                }
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelect(mode) }
                        .testTag("mode_${mode.name.lowercase()}"),
                    shape = RoundedCornerShape(14.dp),
                    color = if (active) MaterialTheme.colorScheme.primary else Color.Transparent,
                    shadowElevation = if (active) 3.dp else 0.dp
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = mode.shortLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RubricCriterionRow(
    label: String,
    score: Double,
    modifier: Modifier = Modifier
) {
    val targetFraction = ((score - 3.0) / 6.0).toFloat().coerceIn(0.08f, 1f)
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "rubricBar"
    )
    val barColor = when {
        score >= 7.0 -> MasteryEmerald
        score >= 6.0 -> OxfordTeal
        else -> CautionAmber
    }
    val gradientColors = when {
        score >= 7.0 -> listOf(OxfordTealBright, MasteryEmerald)
        score >= 6.0 -> listOf(OxfordTeal, Color(0xFF28968D))
        else -> listOf(TerracottaAccent, WarmGold)
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = barColor.copy(alpha = 0.12f)
            ) {
                Text(
                    text = String.format("%.1f", score),
                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                    color = barColor,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(9.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedFraction)
                    .height(9.dp)
                    .clip(CircleShape)
                    .background(Brush.horizontalGradient(gradientColors))
            )
        }
    }
}

@Composable
fun EditorialSectionHeader(
    title: String,
    subtitle: String? = null,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (actionLabel != null && onActionClick != null) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = onActionClick)
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

/**
 * Custom Canvas visualization of Section 2.2: Illustrative Memory Retention Curves
 * comparing spaced revision (Day 1, 3, 7, 14, 30) vs. no revision with soft gradient fill.
 */
@Composable
fun ForgettingCurveChart(modifier: Modifier = Modifier) {
    val withRevisionColor = MaterialTheme.colorScheme.primary
    val withoutRevisionColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.75f)
    val gridColor = MaterialTheme.colorScheme.outlineVariant

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Why spaced revision works",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "SRS CURVE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(118.dp)
            ) {
                val w = size.width
                val h = size.height
                val topPad = 10f
                val bottomY = h - 12f
                val spanY = bottomY - topPad

                listOf(0.25f, 0.55f, 0.85f).forEach { frac ->
                    val y = topPad + spanY * frac
                    drawLine(
                        color = gridColor,
                        start = Offset(0f, y),
                        end = Offset(w, y),
                        strokeWidth = 1.5f
                    )
                }

                val decayPath = Path().apply {
                    moveTo(0f, topPad + spanY * 0.08f)
                    cubicTo(
                        w * 0.18f, topPad + spanY * 0.65f,
                        w * 0.48f, topPad + spanY * 0.84f,
                        w, topPad + spanY * 0.92f
                    )
                }
                drawPath(
                    path = decayPath,
                    color = withoutRevisionColor,
                    style = Stroke(
                        width = 4.5f,
                        cap = StrokeCap.Round,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                    )
                )

                val spacedPath = Path().apply {
                    moveTo(0f, topPad + spanY * 0.08f)
                    quadraticTo(w * 0.08f, topPad + spanY * 0.32f, w * 0.14f, topPad + spanY * 0.36f)
                    lineTo(w * 0.14f, topPad + spanY * 0.08f)
                    quadraticTo(w * 0.25f, topPad + spanY * 0.26f, w * 0.34f, topPad + spanY * 0.29f)
                    lineTo(w * 0.34f, topPad + spanY * 0.07f)
                    quadraticTo(w * 0.48f, topPad + spanY * 0.20f, w * 0.60f, topPad + spanY * 0.22f)
                    lineTo(w * 0.60f, topPad + spanY * 0.06f)
                    quadraticTo(w * 0.80f, topPad + spanY * 0.14f, w, topPad + spanY * 0.16f)
                }
                val areaFill = Path().apply {
                    addPath(spacedPath)
                    lineTo(w, bottomY)
                    lineTo(0f, bottomY)
                    close()
                }
                drawPath(
                    path = areaFill,
                    brush = Brush.verticalGradient(
                        listOf(withRevisionColor.copy(alpha = 0.22f), Color.Transparent)
                    )
                )
                drawPath(
                    path = spacedPath,
                    color = withRevisionColor,
                    style = Stroke(width = 5.5f, cap = StrokeCap.Round)
                )

                listOf(0.14f, 0.34f, 0.60f).forEach { xFrac ->
                    drawCircle(color = Color.White, radius = 9f, center = Offset(w * xFrac, topPad + spanY * 0.08f))
                    drawCircle(color = withRevisionColor, radius = 6f, center = Offset(w * xFrac, topPad + spanY * 0.08f))
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(withRevisionColor))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("With revision (Day 1·3·7·14·30)", style = MaterialTheme.typography.bodySmall)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(withoutRevisionColor))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Without", style = MaterialTheme.typography.bodySmall)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Illustrative memory curves, not measured retention percentages.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AnimatedAudioWave(
    isActive: Boolean,
    audioLevel: Float = 0f,
    modifier: Modifier = Modifier,
    barColor: Color = TerracottaAccent
) {
    val transition = rememberInfiniteTransition(label = "wave")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wavePhase"
    )
    val smoothLevel by animateFloatAsState(
        targetValue = if (isActive) audioLevel.coerceIn(0.22f, 1f) else 0f,
        animationSpec = tween(durationMillis = 110),
        label = "micAmplitude"
    )

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
    ) {
        val barCount = 28
        val gap = size.width / barCount
        val centerY = size.height / 2f
        for (i in 0 until barCount) {
            val edgeDamping = sin((i.toFloat() / (barCount - 1)) * PI).toFloat().coerceIn(0.25f, 1f)
            val wavePulse = (sin(phase + i * 0.55f) + 1f) / 2f
            val amplitude = if (isActive) {
                val gain = 0.45f + 0.55f * smoothLevel
                (0.20f + 0.76f * wavePulse * gain) * edgeDamping
            } else {
                (0.14f + 0.16f * ((sin(i * 0.7f) + 1f) / 2f)) * edgeDamping
            }
            val barHeight = size.height * amplitude.coerceIn(0.12f, 0.96f)
            val x = i * gap + gap / 2f
            drawLine(
                color = if (isActive) barColor else barColor.copy(alpha = 0.35f),
                start = Offset(x, centerY - barHeight / 2f),
                end = Offset(x, centerY + barHeight / 2f),
                strokeWidth = (gap * 0.44f).coerceIn(4f, 9f),
                cap = StrokeCap.Round
            )
        }
    }
}

@Composable
fun MicPermissionStatusCard(
    permissionState: MicPermissionState,
    modifier: Modifier = Modifier
) {
    if (permissionState.isGranted) return

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.MicOff,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (permissionState.wasDeniedPermanently) {
                        "Microphone Access Blocked"
                    } else {
                        "Enable Microphone for Spoken Practice"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = if (permissionState.wasDeniedPermanently) {
                        "Allow Microphone in Android Settings to use on-device speech recognition and acoustic voice analysis."
                    } else {
                        "Grant mic access for self-sufficient on-device Speech-to-Text and spoken practice."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                )
            }
            Button(
                onClick = {
                    if (permissionState.wasDeniedPermanently) {
                        permissionState.openAppSettings()
                    } else {
                        permissionState.requestPermission()
                    }
                },
                shape = CircleShape,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("mic_permission_action_button")
            ) {
                Text(
                    text = if (permissionState.wasDeniedPermanently) "Settings" else "Allow",
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
fun LiveSpeechCaptionPill(
    statusLabel: String,
    partialText: String,
    isTranscribing: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (isTranscribing) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.primary
                )
            } else {
                Icon(
                    imageVector = Icons.Rounded.GraphicEq,
                    contentDescription = null,
                    tint = TerracottaAccent,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = statusLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                if (partialText.isNotBlank()) {
                    Text(
                        text = partialText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}
