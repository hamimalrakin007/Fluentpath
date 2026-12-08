package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.OxfordTealDark
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmGoldSoft
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private val EditorialEaseOut = CubicBezierEasing(0.16f, 1f, 0.3f, 1f)

/**
 * High-resolution geometric opening intro sequence (~1.65s) built around the custom
 * [FluentPathCrestCanvas] medallion, concentric acoustic harmonic rings, and sweeping gold shimmer.
 */
@Composable
fun AppLaunchIntroOverlay(
    onFinished: () -> Unit
) {
    val master = remember { Animatable(0f) }
    val shimmer = remember { Animatable(-0.35f) }
    val orbitAngle = remember { Animatable(0f) }
    val exitAlpha = remember { Animatable(1f) }
    val exitScale = remember { Animatable(1f) }

    LaunchedEffect(Unit) {
        val shimmerJob = launch {
            delay(180)
            shimmer.animateTo(
                targetValue = 1.35f,
                animationSpec = tween(durationMillis = 1050, easing = FastOutSlowInEasing)
            )
        }
        val orbitJob = launch {
            orbitAngle.animateTo(
                targetValue = (1.6 * PI).toFloat(),
                animationSpec = tween(durationMillis = 1500, easing = LinearEasing)
            )
        }
        master.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1120, easing = EditorialEaseOut)
        )
        delay(220)
        launch {
            exitScale.animateTo(
                targetValue = 1.045f,
                animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
            )
        }
        exitAlpha.animateTo(
            targetValue = 0f,
            animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
        )
        shimmerJob.cancel()
        orbitJob.cancel()
        onFinished()
    }

    val p = master.value
    val crestReveal = ((p - 0.02f) / 0.48f).coerceIn(0f, 1f)
    val ringReveal = ((p - 0.08f) / 0.62f).coerceIn(0f, 1f)
    val titleReveal = ((p - 0.28f) / 0.44f).coerceIn(0f, 1f)
    val ruleReveal = ((p - 0.45f) / 0.40f).coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                alpha = exitAlpha.value
                scaleX = exitScale.value
                scaleY = exitScale.value
            }
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                onFinished()
            }
            .testTag("app_launch_intro_overlay"),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width * 0.5f
            val cy = size.height * 0.44f
            val minDim = size.minDimension

            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF071A1E), OxfordTealDeep, OxfordTealDark)
                )
            )

            // Ambient radial teal-emerald aura behind the geometric crest
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF1B616B).copy(alpha = 0.46f * crestReveal),
                        Color(0xFF0F3D43).copy(alpha = 0.22f * crestReveal),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = minDim * 0.56f
                ),
                radius = minDim * 0.56f,
                center = Offset(cx, cy)
            )

            // Expanding harmonic acoustic pulse rings
            val wave1 = ringReveal
            val wave2 = ((ringReveal - 0.22f) / 0.78f).coerceIn(0f, 1f)
            if (wave1 > 0.01f) {
                drawCircle(
                    color = Color(0xFF56E0C2).copy(alpha = (1f - wave1) * 0.34f),
                    radius = minDim * (0.16f + 0.24f * wave1),
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.4.dp.toPx())
                )
            }
            if (wave2 > 0.01f) {
                drawCircle(
                    color = WarmGold.copy(alpha = (1f - wave2) * 0.30f),
                    radius = minDim * (0.18f + 0.30f * wave2),
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.1.dp.toPx())
                )
            }

            // Outer precision hairline meridian circle + orbiting gold spark node
            val meridianRadius = minDim * (0.24f + 0.03f * crestReveal)
            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(
                        WarmGold.copy(alpha = 0.45f * ringReveal),
                        Color(0xFF56E0C2).copy(alpha = 0.28f * ringReveal),
                        WarmGold.copy(alpha = 0.14f * ringReveal)
                    ),
                    start = Offset(cx - meridianRadius, cy - meridianRadius),
                    end = Offset(cx + meridianRadius, cy + meridianRadius)
                ),
                radius = meridianRadius,
                center = Offset(cx, cy),
                style = Stroke(width = 1.dp.toPx())
            )

            if (ringReveal > 0.15f) {
                val theta = orbitAngle.value - (PI / 3.0).toFloat()
                val ox = cx + meridianRadius * cos(theta)
                val oy = cy + meridianRadius * sin(theta)
                drawCircle(
                    color = WarmGoldSoft.copy(alpha = 0.85f * ringReveal),
                    radius = 3.2.dp.toPx(),
                    center = Offset(ox, oy)
                )
                drawCircle(
                    color = WarmGold.copy(alpha = 0.32f * ringReveal),
                    radius = 8.dp.toPx(),
                    center = Offset(ox, oy)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            FluentPathCrestCanvas(
                shimmerFraction = shimmer.value,
                modifier = Modifier
                    .size(126.dp)
                    .graphicsLayer {
                        val s = 0.72f + 0.28f * crestReveal
                        scaleX = s
                        scaleY = s
                        alpha = crestReveal
                    }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "FluentPath AI",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 32.sp,
                    letterSpacing = (-0.4).sp
                ),
                color = Color(0xFFFAF7ED),
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    alpha = titleReveal
                    translationY = (1f - titleReveal) * 16f
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .width((108f * ruleReveal).dp.coerceAtLeast(1.dp))
                    .height(1.5.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                WarmGold.copy(alpha = 0.85f),
                                Color(0xFF56E0C2).copy(alpha = 0.75f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "IELTS · ACADEMIC · FLUENCY",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 2.0.sp
                ),
                color = Color(0xFFC8DCD8),
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    alpha = titleReveal
                    translationY = (1f - titleReveal) * 10f
                }
            )
        }
    }
}
