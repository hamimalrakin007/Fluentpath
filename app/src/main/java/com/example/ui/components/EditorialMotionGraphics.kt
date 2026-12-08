package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.sin

/**
 * High-resolution geometric FluentPath crest (editorial compass-nib + acoustic wave crest)
 * rendered cleanly at any DPI on Compose Canvas.
 */
@Composable
fun FluentPathCrestCanvas(
    shimmerFraction: Float = 0.5f,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f
        val cy = h * 0.5f
        val r = size.minDimension * 0.44f

        // Deep brushed-teal medallion fill
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF1A6876), OxfordTeal, OxfordTealDeep),
                center = Offset(cx - r * 0.25f, cy - r * 0.25f),
                radius = r * 1.45f
            ),
            radius = r,
            center = Offset(cx, cy)
        )

        // Outer precision gold rim with moving specular highlight
        val shimmerOffset = shimmerFraction.coerceIn(-0.4f, 1.4f)
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(
                    WarmGold.copy(alpha = 0.55f),
                    Color(0xFFFFF3D4),
                    Color(0xFF56E0C2),
                    WarmGold.copy(alpha = 0.70f)
                ),
                start = Offset(w * (shimmerOffset - 0.5f), 0f),
                end = Offset(w * (shimmerOffset + 0.5f), h)
            ),
            radius = r,
            center = Offset(cx, cy),
            style = Stroke(width = 2.4.dp.toPx())
        )

        // Inner hairline architectural ring
        drawCircle(
            color = Color.White.copy(alpha = 0.16f),
            radius = r * 0.82f,
            center = Offset(cx, cy),
            style = Stroke(width = 0.9.dp.toPx())
        )

        // Stylized editorial quill / compass diamond silhouette
        val diamondPath = Path().apply {
            moveTo(cx, cy - r * 0.56f)
            quadraticTo(cx + r * 0.28f, cy - r * 0.14f, cx + r * 0.44f, cy)
            quadraticTo(cx + r * 0.22f, cy + r * 0.18f, cx, cy + r * 0.54f)
            quadraticTo(cx - r * 0.22f, cy + r * 0.18f, cx - r * 0.44f, cy)
            quadraticTo(cx - r * 0.28f, cy - r * 0.14f, cx, cy - r * 0.56f)
            close()
        }
        drawPath(
            path = diamondPath,
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFFFFE9BD), WarmGold, Color(0xFF56E0C2)),
                start = Offset(cx, cy - r * 0.56f),
                end = Offset(cx, cy + r * 0.54f)
            ),
            style = Stroke(width = 2.dp.toPx(), join = StrokeJoin.Round)
        )

        // Central acoustic harmonic pulse inside the crest
        val wavePath = Path()
        val waveW = r * 0.96f
        val leftX = cx - waveW / 2f
        val steps = 32
        for (i in 0..steps) {
            val t = i.toFloat() / steps.toFloat()
            val env = sin(t * PI).toFloat()
            val x = leftX + t * waveW
            val y = cy + sin(t * 3.0 * PI).toFloat() * (r * 0.22f) * env
            if (i == 0) wavePath.moveTo(x, y) else wavePath.lineTo(x, y)
        }
        drawPath(
            path = wavePath,
            color = Color(0xFF7BF2D8),
            style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Center golden pin dot
        drawCircle(
            color = Color(0xFFFFF0CA),
            radius = 3.2.dp.toPx(),
            center = Offset(cx, cy)
        )
    }
}

/**
 * Subtle living golden-teal harmonic ribbons for hero cards & studio decks.
 * Adds high-craft graphic depth without competing with foreground typography.
 */
@Composable
fun AcousticRibbonOverlay(
    modifier: Modifier = Modifier,
    primaryWaveColor: Color = Color(0xFF56E0C2).copy(alpha = 0.18f),
    secondaryWaveColor: Color = WarmGold.copy(alpha = 0.20f)
) {
    val transition = rememberInfiniteTransition(label = "atelierRibbon")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 11_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ribbonPhase"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        // Delicate architectural dot lattice on top-right corner
        val dotStep = 14.dp.toPx()
        val startX = w * 0.56f
        var gx = startX
        while (gx < w - 8.dp.toPx()) {
            var gy = 12.dp.toPx()
            while (gy < h * 0.52f) {
                val fade = ((gx - startX) / (w - startX)).coerceIn(0f, 1f) *
                    (1f - (gy / (h * 0.55f)).coerceIn(0f, 1f))
                drawCircle(
                    color = Color.White.copy(alpha = 0.11f * fade),
                    radius = 1.1.dp.toPx(),
                    center = Offset(gx, gy)
                )
                gy += dotStep
            }
            gx += dotStep
        }

        // Two calm harmonic sine ribbons along the lower-right horizon
        val path1 = Path()
        val path2 = Path()
        val steps = 48
        for (i in 0..steps) {
            val t = i.toFloat() / steps.toFloat()
            val x = t * w
            val y1 = h * 0.78f + sin(t * 2.2 * PI + phase).toFloat() * 11.dp.toPx()
            val y2 = h * 0.84f + sin(t * 3.1 * PI - phase * 0.85f + 1.2f).toFloat() * 8.dp.toPx()
            if (i == 0) {
                path1.moveTo(x, y1)
                path2.moveTo(x, y2)
            } else {
                path1.lineTo(x, y1)
                path2.lineTo(x, y2)
            }
        }
        drawPath(path1, color = primaryWaveColor, style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round))
        drawPath(path2, color = secondaryWaveColor, style = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round))
    }
}

/**
 * Subtle spring-physics staggered entrance container for cards & sections.
 */
@Composable
fun EditorialStaggeredReveal(
    delayMillis: Int = 0,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        if (delayMillis > 0) delay(delayMillis.toLong())
        progress.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        )
    }
    Box(
        modifier = modifier.graphicsLayer {
            val v = progress.value
            alpha = v.coerceIn(0f, 1f)
            translationY = (1f - v) * 20f
            val s = 0.985f + 0.015f * v
            scaleX = s
            scaleY = s
        }
    ) {
        content()
    }
}

/**
 * Breathing editorial streak badge with subtle golden-terracotta ember pulse.
 * Defers animated alpha/scale reads to draw and graphicsLayer phases to avoid 60fps recomposition.
 */
@Composable
fun BreathingStreakPill(
    streakDays: Int,
    modifier: Modifier = Modifier
) {
    val isDark = com.example.ui.theme.LocalFluentPathDarkTheme.current
    val infinite = rememberInfiniteTransition(label = "streakBreath")
    val glowState = infinite.animateFloat(
        initialValue = 0.24f,
        targetValue = 0.58f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "streakGlow"
    )
    val flameScaleState = infinite.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.07f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flameScale"
    )

    val pillBg = if (isDark) Color(0xFF2D2716) else Color(0xFFEFE2AF)
    val pillText = if (isDark) Color(0xFFF3DE9A) else OxfordTealDeep
    val flameColor = if (isDark) Color(0xFFE7B86A) else OxfordTeal

    Surface(
        modifier = modifier.drawBehind {
            val r = size.height / 2f
            drawRoundRect(
                color = flameColor.copy(alpha = glowState.value * 0.45f),
                cornerRadius = CornerRadius(r, r),
                style = Stroke(width = 1.dp.toPx())
            )
        },
        shape = CircleShape,
        color = pillBg,
        shadowElevation = if (isDark) 2.dp else 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.LocalFireDepartment,
                contentDescription = null,
                tint = flameColor,
                modifier = Modifier
                    .size(15.dp)
                    .graphicsLayer {
                        val s = flameScaleState.value
                        scaleX = s
                        scaleY = s
                    }
            )
            Text(
                text = "$streakDays DAY STREAK",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
                ),
                color = pillText
            )
        }
    }
}

/**
 * Universal Play / Pause / Resume icon button with subtle animated halo when playing.
 * Only instantiates an infinite animation while actively playing so idle lists incur zero overhead.
 */
@Composable
fun AudioPlayPauseIconButton(
    isPlaying: Boolean,
    isPaused: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
    activeContainerColor: Color = TerracottaAccent.copy(alpha = 0.18f),
    contentTint: Color = MaterialTheme.colorScheme.primary,
    activeContentTint: Color = TerracottaAccent,
    buttonSize: Dp = 40.dp,
    iconSize: Dp = 18.dp,
    borderColor: Color? = null,
    testTagValue: String? = null
) {
    val bg by animateColorAsState(
        targetValue = if (isPlaying) activeContainerColor else containerColor,
        animationSpec = tween(200),
        label = "audioBtnBg"
    )
    val tint by animateColorAsState(
        targetValue = if (isPlaying) activeContentTint else contentTint,
        animationSpec = tween(200),
        label = "audioBtnTint"
    )

    val cdText = when {
        isPlaying -> stringResource(R.string.cd_pause_audio)
        isPaused -> stringResource(R.string.cd_resume_audio)
        else -> stringResource(R.string.cd_play_audio)
    }

    val haloAlphaState = if (isPlaying) {
        val pulseTransition = rememberInfiniteTransition(label = "audioHalo")
        pulseTransition.animateFloat(
            initialValue = 0.25f,
            targetValue = 0.85f,
            animationSpec = infiniteRepeatable(
                animation = tween(850, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "haloAlpha"
        )
    } else {
        null
    }

    Surface(
        shape = CircleShape,
        color = bg,
        border = if (!isPlaying && borderColor != null) BorderStroke(1.dp, borderColor) else null,
        modifier = modifier.drawBehind {
            val haloAlpha = haloAlphaState?.value ?: return@drawBehind
            drawCircle(
                color = activeContentTint.copy(alpha = haloAlpha),
                style = Stroke(width = 1.2.dp.toPx())
            )
        }
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(buttonSize)
                .then(if (testTagValue != null) Modifier.testTag(testTagValue) else Modifier)
        ) {
            AnimatedContent(
                targetState = when {
                    isPlaying -> 1
                    isPaused -> 2
                    else -> 0
                },
                transitionSpec = {
                    (fadeIn(tween(150)) + scaleIn(initialScale = 0.8f, animationSpec = tween(150)))
                        .togetherWith(fadeOut(tween(120)) + scaleOut(targetScale = 0.8f, animationSpec = tween(120)))
                },
                label = "audioIconMorph"
            ) { state ->
                val icon = when (state) {
                    1 -> Icons.Rounded.Pause
                    2 -> Icons.Rounded.PlayArrow
                    else -> Icons.AutoMirrored.Rounded.VolumeUp
                }
                Icon(
                    imageVector = icon,
                    contentDescription = cdText,
                    tint = tint,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}

/**
 * Universal outlined Play / Pause / Resume pill button for cue cards and examiner questions.
 */
@Composable
fun AudioPlayPausePill(
    isPlaying: Boolean,
    isPaused: Boolean,
    idleLabel: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onDarkSurface: Boolean = false,
    testTagValue: String? = null
) {
    val label = when {
        isPlaying -> "Pause"
        isPaused -> "Resume"
        else -> idleLabel
    }
    val cdText = when {
        isPlaying -> stringResource(R.string.cd_pause_audio)
        isPaused -> stringResource(R.string.cd_resume_audio)
        else -> stringResource(R.string.cd_play_audio)
    }
    val contentColor = when {
        onDarkSurface && isPlaying -> Color(0xFFFFD8A8)
        onDarkSurface -> Color.White
        isPlaying -> TerracottaAccent
        else -> MaterialTheme.colorScheme.primary
    }
    val borderStroke = BorderStroke(
        width = if (isPlaying) 1.3.dp else 1.dp,
        color = when {
            onDarkSurface && isPlaying -> WarmGold.copy(alpha = 0.8f)
            onDarkSurface -> Color.White.copy(alpha = 0.35f)
            isPlaying -> TerracottaAccent.copy(alpha = 0.7f)
            else -> MaterialTheme.colorScheme.outline
        }
    )

    OutlinedButton(
        onClick = onClick,
        shape = CircleShape,
        border = borderStroke,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .then(if (testTagValue != null) Modifier.testTag(testTagValue) else Modifier)
    ) {
        Icon(
            imageVector = when {
                isPlaying -> Icons.Rounded.Pause
                isPaused -> Icons.Rounded.PlayArrow
                else -> Icons.AutoMirrored.Rounded.VolumeUp
            },
            contentDescription = cdText,
            tint = contentColor,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            color = contentColor,
            style = MaterialTheme.typography.labelMedium
        )
    }
}
