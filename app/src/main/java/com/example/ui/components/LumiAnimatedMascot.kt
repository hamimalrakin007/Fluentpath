package com.example.ui.components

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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class LumiMood(
    val label: String,
    val badgeTitle: String,
    val goalRangeLabel: String,
    val primaryGlow: Color,
    val secondaryGlow: Color,
    val icon: ImageVector,
    val sampleReactionLine: String,
    val bobAmplitudeDp: Float,
    val bobDurationMs: Int,
    val tiltDegrees: Float,
    val tiltDurationMs: Int
) {
    NUDGING(
        label = "Reminder",
        badgeTitle = "GOAL NUDGE",
        goalRangeLabel = "0–19%",
        primaryGlow = Color(0xFFFF9F43),
        secondaryGlow = Color(0xFFFF6B6B),
        icon = Icons.Rounded.NotificationsActive,
        sampleReactionLine = "Psst! Start a quick drill to wake up today's goal progress!",
        bobAmplitudeDp = 5.8f,
        bobDurationMs = 950,
        tiltDegrees = 5.8f,
        tiltDurationMs = 1080
    ),
    CURIOUS(
        label = "Curious",
        badgeTitle = "WARMING UP",
        goalRangeLabel = "20–39%",
        primaryGlow = Color(0xFFA78BFA),
        secondaryGlow = Color(0xFF38E8FF),
        icon = Icons.Rounded.Lightbulb,
        sampleReactionLine = "Nice start! Keep pushing past 40% to spark my Focused mode!",
        bobAmplitudeDp = 4.2f,
        bobDurationMs = 1550,
        tiltDegrees = 7.2f,
        tiltDurationMs = 1700
    ),
    FOCUSED(
        label = "Focused",
        badgeTitle = "IN THE ZONE",
        goalRangeLabel = "40–59%",
        primaryGlow = Color(0xFF26D0CE),
        secondaryGlow = Color(0xFF60A5FA),
        icon = Icons.Rounded.Bolt,
        sampleReactionLine = "Halfway to your goals! Deep focus mode — sharp Band 7.5+ answers!",
        bobAmplitudeDp = 3.0f,
        bobDurationMs = 1850,
        tiltDegrees = 2.6f,
        tiltDurationMs = 2600
    ),
    HAPPY(
        label = "Cheerful",
        badgeTitle = "CHEERFUL",
        goalRangeLabel = "60–79%",
        primaryGlow = Color(0xFF38E8FF),
        secondaryGlow = Color(0xFF7BF2FF),
        icon = Icons.Rounded.AutoAwesome,
        sampleReactionLine = "Awesome momentum! You're cruising past 60% of your goals!",
        bobAmplitudeDp = 4.8f,
        bobDurationMs = 1350,
        tiltDegrees = 5.0f,
        tiltDurationMs = 1950
    ),
    PROUD(
        label = "Proud",
        badgeTitle = "PROUD OF YOU",
        goalRangeLabel = "80–99%",
        primaryGlow = Color(0xFF34D399),
        secondaryGlow = Color(0xFFFFD166),
        icon = Icons.Rounded.Favorite,
        sampleReactionLine = "So proud of you! Just a final push to unlock 100% celebration!",
        bobAmplitudeDp = 5.2f,
        bobDurationMs = 1200,
        tiltDegrees = 4.8f,
        tiltDurationMs = 1750
    ),
    CELEBRATING(
        label = "Thrilled",
        badgeTitle = "CELEBRATING",
        goalRangeLabel = "100%",
        primaryGlow = Color(0xFFFFD166),
        secondaryGlow = Color(0xFF38E8FF),
        icon = Icons.Rounded.Celebration,
        sampleReactionLine = "100% goals smashed! Woohoo — you're an unstoppable IELTS star!",
        bobAmplitudeDp = 7.5f,
        bobDurationMs = 760,
        tiltDegrees = 8.5f,
        tiltDurationMs = 880
    )
}

fun moodForGoalPercentage(goalPercent: Int): LumiMood {
    return when {
        goalPercent >= 100 -> LumiMood.CELEBRATING
        goalPercent >= 80 -> LumiMood.PROUD
        goalPercent >= 60 -> LumiMood.HAPPY
        goalPercent >= 40 -> LumiMood.FOCUSED
        goalPercent >= 20 -> LumiMood.CURIOUS
        else -> LumiMood.NUDGING
    }
}

@Composable
fun LumiAnimatedMascot(
    mood: LumiMood,
    size: Dp = 82.dp,
    showMoodBadge: Boolean = true,
    reactionTrigger: Int = 0,
    onTap: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val primaryGlow by animateColorAsState(
        targetValue = mood.primaryGlow,
        animationSpec = tween(durationMillis = 480),
        label = "lumi_primary_glow"
    )
    val secondaryGlow by animateColorAsState(
        targetValue = mood.secondaryGlow,
        animationSpec = tween(durationMillis = 480),
        label = "lumi_secondary_glow"
    )

    // Continuous lively motion driven by current emotional mood
    val infinite = rememberInfiniteTransition(label = "lumi_lively_motion")

    val bobPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = mood.bobDurationMs, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "lumi_bob"
    )

    val tiltAngle by infinite.animateFloat(
        initialValue = -mood.tiltDegrees,
        targetValue = mood.tiltDegrees,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = mood.tiltDurationMs, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "lumi_tilt"
    )

    val particleOrbit by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "lumi_particles"
    )

    val auraPulse by infinite.animateFloat(
        initialValue = 0.78f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "lumi_aura"
    )

    // Juicy spring bounce + wiggle when tapped or when mood changes
    val tapJump = remember { Animatable(0f) }
    val tapScale = remember { Animatable(1f) }
    val tapSpin = remember { Animatable(0f) }
    val burstProgress = remember { Animatable(1f) }

    LaunchedEffect(reactionTrigger, mood) {
        if (reactionTrigger > 0) {
            // Anticipation squash
            tapScale.animateTo(0.88f, tween(70))
            // Burst ring starts
            burstProgress.snapTo(0f)
            // Joyful upward pop & stretch
            tapJump.snapTo(-18f)
            tapSpin.snapTo(if (reactionTrigger % 2 == 0) -11f else 11f)
            tapScale.animateTo(1.13f, tween(110))
            // Spring back naturally
            tapJump.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
            tapSpin.animateTo(0f, spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow))
            tapScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
        }
    }

    LaunchedEffect(reactionTrigger) {
        if (reactionTrigger > 0) {
            burstProgress.snapTo(0f)
            burstProgress.animateTo(1f, tween(durationMillis = 520, easing = FastOutSlowInEasing))
        }
    }

    val bobOffsetY = -bobPhase * mood.bobAmplitudeDp
    // Subtle squash & stretch synced with breathing/bobbing
    val breatheScaleX = (1f + (0.5f - bobPhase) * 0.045f) * tapScale.value
    val breatheScaleY = (1f + (bobPhase - 0.5f) * 0.055f) * tapScale.value
    val shadowScale = (1f - (bobPhase * 0.22f) + (tapJump.value / 70f)).coerceIn(0.45f, 1.05f)

    val tapModifier = if (onTap != null) {
        Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onClick = onTap
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .size(size)
            .then(tapModifier),
        contentAlignment = Alignment.Center
    ) {
        // 1. Dynamic Mood Aura, Ground Shadow, Orbiting Particles & Tap Shockwave
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = this.size.width / 2f
            val cy = this.size.height / 2f
            val baseRadius = this.size.minDimension * 0.44f

            // Soft glowing mood halo behind character
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        primaryGlow.copy(alpha = 0.42f),
                        secondaryGlow.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = baseRadius * 1.25f * auraPulse
                ),
                radius = baseRadius * 1.25f * auraPulse,
                center = Offset(cx, cy)
            )

            // Soft floating shadow beneath boots (shrinks as Lumi jumps!)
            val shadowW = this.size.width * 0.46f * shadowScale
            val shadowH = this.size.height * 0.09f * shadowScale
            drawOval(
                color = Color(0xFF0A142B).copy(alpha = 0.34f * shadowScale),
                topLeft = Offset(cx - shadowW / 2f, this.size.height - shadowH * 1.35f),
                size = Size(shadowW, shadowH)
            )

            // Mood-specific lively particle animations
            val radBase = particleOrbit * (PI / 180.0)
            when (mood) {
                LumiMood.CELEBRATING -> {
                    // Bursting twinkling stars & festive confetti orbs
                    for (i in 0 until 6) {
                        val angle = radBase + i * (PI / 3.0)
                        val orbitR = baseRadius * (0.94f + 0.12f * sin(radBase * 2 + i).toFloat())
                        val px = cx + (cos(angle) * orbitR).toFloat()
                        val py = cy + (sin(angle) * orbitR).toFloat()
                        val starColor = if (i % 2 == 0) primaryGlow else secondaryGlow
                        drawStar(Offset(px, py), radius = this.size.minDimension * 0.055f, color = starColor)
                    }
                }
                LumiMood.FOCUSED -> {
                    // Clean orbiting focus arc rings
                    val arcInset = this.size.minDimension * 0.08f
                    val arcSize = Size(this.size.width - arcInset * 2, this.size.height - arcInset * 2)
                    drawArc(
                        color = primaryGlow.copy(alpha = 0.55f),
                        startAngle = particleOrbit,
                        sweepAngle = 72f,
                        useCenter = false,
                        topLeft = Offset(arcInset, arcInset),
                        size = arcSize,
                        style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
                    )
                    drawArc(
                        color = secondaryGlow.copy(alpha = 0.45f),
                        startAngle = particleOrbit + 180f,
                        sweepAngle = 54f,
                        useCenter = false,
                        topLeft = Offset(arcInset, arcInset),
                        size = arcSize,
                        style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
                LumiMood.NUDGING -> {
                    // Pulsing alert ripple rings
                    val rippleR = baseRadius * (0.85f + 0.32f * bobPhase)
                    drawCircle(
                        color = primaryGlow.copy(alpha = (1f - bobPhase) * 0.55f),
                        radius = rippleR,
                        center = Offset(cx, cy),
                        style = Stroke(width = 2.dp.toPx())
                    )
                }
                LumiMood.PROUD -> {
                    // Warm floating glow orbs & golden shimmer dots
                    for (i in 0 until 4) {
                        val angle = radBase * 0.7 + i * (PI / 2.0)
                        val px = cx + (cos(angle) * baseRadius * 0.92f).toFloat()
                        val py = cy + (sin(angle) * baseRadius * 0.78f).toFloat() - bobPhase * 4.dp.toPx()
                        drawCircle(
                            color = (if (i % 2 == 0) primaryGlow else secondaryGlow).copy(alpha = 0.78f),
                            radius = this.size.minDimension * 0.036f,
                            center = Offset(px, py)
                        )
                    }
                }
                LumiMood.CURIOUS -> {
                    // Playful bouncing spark dots around ears
                    for (i in 0 until 3) {
                        val angle = -PI * 0.8 + i * 0.65 + sin(radBase).toDouble() * 0.25
                        val px = cx + (cos(angle) * baseRadius * 1.02f).toFloat()
                        val py = cy + (sin(angle) * baseRadius * 0.96f).toFloat()
                        drawCircle(
                            color = if (i == 1) secondaryGlow else primaryGlow,
                            radius = this.size.minDimension * (0.028f + i * 0.008f),
                            center = Offset(px, py)
                        )
                    }
                }
                LumiMood.HAPPY -> {
                    // Twinkling cyan sparkles
                    for (i in 0 until 4) {
                        val angle = radBase * 0.85 + i * (PI / 2.0)
                        val px = cx + (cos(angle) * baseRadius * 0.96f).toFloat()
                        val py = cy + (sin(angle) * baseRadius * 0.92f).toFloat()
                        val twinkle = (0.45f + 0.55f * ((sin(radBase * 2.5 + i).toFloat() + 1f) / 2f))
                        drawCircle(
                            color = primaryGlow.copy(alpha = twinkle),
                            radius = this.size.minDimension * 0.032f,
                            center = Offset(px, py)
                        )
                    }
                }
            }

            // Interactive tap shockwave ring
            if (burstProgress.value < 0.98f) {
                val p = burstProgress.value
                drawCircle(
                    color = primaryGlow.copy(alpha = (1f - p) * 0.8f),
                    radius = baseRadius * (0.6f + p * 0.75f),
                    center = Offset(cx, cy),
                    style = Stroke(width = (3.5f * (1f - p)).dp.toPx())
                )
            }
        }

        // 2. Transparent Full-Body Neon Robo-Fox Character with Squash, Stretch, Hop & Wave Sway!
        Image(
            painter = painterResource(id = R.drawable.img_mascot_guide),
            contentDescription = stringResource(R.string.cd_mascot_guide),
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = size * 0.07f, top = size * 0.03f)
                .graphicsLayer {
                    translationY = (bobOffsetY + tapJump.value).dp.toPx()
                    rotationZ = tiltAngle + tapSpin.value
                    scaleX = breatheScaleX
                    scaleY = breatheScaleY
                }
        )

        // 3. Secondary-Motion Floating Emotional Mood Emblem
        if (showMoodBadge) {
            val badgeSize = (size.value * 0.30f).coerceIn(20f, 28f).dp
            Surface(
                shape = CircleShape,
                color = Color(0xFF0E1B36),
                border = BorderStroke(1.5.dp, primaryGlow),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 2.dp, y = (bobOffsetY * 0.6f).dp)
                    .size(badgeSize)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = mood.icon,
                        contentDescription = mood.label,
                        tint = primaryGlow,
                        modifier = Modifier.size(badgeSize * 0.62f)
                    )
                }
            }
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawStar(
    center: Offset,
    radius: Float,
    color: Color
) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + radius * 0.32f, center.y - radius * 0.32f)
        lineTo(center.x + radius, center.y)
        lineTo(center.x + radius * 0.32f, center.y + radius * 0.32f)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - radius * 0.32f, center.y + radius * 0.32f)
        lineTo(center.x - radius, center.y)
        lineTo(center.x - radius * 0.32f, center.y - radius * 0.32f)
        close()
    }
    drawPath(path = path, color = color)
}
