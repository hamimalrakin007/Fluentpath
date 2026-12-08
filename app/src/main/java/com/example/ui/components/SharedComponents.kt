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
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.TeachingMode
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.DarkOutline
import com.example.ui.theme.DarkSlateBg
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.DarkSlateSurface
import com.example.ui.theme.DarkTealTop
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.IvoryBackground
import com.example.ui.theme.IvorySurface
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDark
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.SubtleOutline
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmGoldSoft
import com.example.ui.theme.WarmSandContainer
import com.example.util.MicPermissionState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Warm Cream Parchment Ivory (Light) / Midnight Forest Obsidian (Dark) backdrop
 * with cached soft top-right sunbeam orb matching the Atelier design system.
 */
@Composable
fun Modifier.editorialBackdrop(): Modifier {
    val isDark = LocalFluentPathDarkTheme.current
    val baseTop = if (isDark) Color(0xFF0A1D23) else Color(0xFFFAF6EB)
    val baseMid = if (isDark) Color(0xFF071317) else Color(0xFFF3EEE0)
    val baseBottom = if (isDark) Color(0xFF060E12) else Color(0xFFEDE6D5)
    val orbColor = if (isDark) Color(0xFF156660).copy(alpha = 0.46f) else Color(0xFFEBD492).copy(alpha = 0.72f)
    val secondaryOrb = if (isDark) Color(0xFF423115).copy(alpha = 0.30f) else Color(0xFFBEE3D4).copy(alpha = 0.62f)
    val tertiaryOrb = if (isDark) Color(0xFF14425B).copy(alpha = 0.32f) else Color(0xFFEDD6C4).copy(alpha = 0.56f)

    return this.drawWithCache {
        val w = size.width
        val h = size.height
        val verticalBrush = Brush.verticalGradient(
            colors = listOf(baseTop, baseMid, baseBottom),
            startY = 0f,
            endY = h
        )
        val topCenter = Offset(x = w * 0.90f, y = h * 0.09f)
        val topRadius = (w * 0.62f).coerceAtLeast(1f)
        val topOrbBrush = Brush.radialGradient(
            colors = listOf(orbColor, Color.Transparent),
            center = topCenter,
            radius = topRadius
        )
        val lowLeft = Offset(x = w * 0.10f, y = h * 0.64f)
        val lowRadius = (w * 0.74f).coerceAtLeast(1f)
        val lowOrbBrush = Brush.radialGradient(
            colors = listOf(secondaryOrb, Color.Transparent),
            center = lowLeft,
            radius = lowRadius
        )
        val midRight = Offset(x = w * 0.86f, y = h * 0.86f)
        val midRadius = (w * 0.58f).coerceAtLeast(1f)
        val midOrbBrush = Brush.radialGradient(
            colors = listOf(tertiaryOrb, Color.Transparent),
            center = midRight,
            radius = midRadius
        )
        onDrawBehind {
            drawRect(brush = verticalBrush)
            drawCircle(brush = topOrbBrush, radius = topRadius, center = topCenter)
            drawCircle(brush = lowOrbBrush, radius = lowRadius, center = lowLeft)
            drawCircle(brush = midOrbBrush, radius = midRadius, center = midRight)
        }
    }
}

/**
 * Full-screen atmospheric container that renders a Gaussian-blurred ambient gradient mesh
 * using Compose [Modifier.blur] behind sharp foreground cards and navigation bars.
 */
@Composable
fun FrostedGlassBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .editorialBackdrop()
                .blur(radius = 44.dp, edgeTreatment = BlurredEdgeTreatment.Rectangle)
        )
        content()
    }
}

/**
 * Rounded Deep Emerald brand icon featuring cream open-book pages and rising diagonal fluency line.
 */
@Composable
fun FluentPathBookEmblem(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 12.dp
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val r = cornerRadius.toPx()

        drawRoundRect(
            brush = Brush.linearGradient(
                colors = listOf(OxfordTeal, OxfordTealDeep),
                start = Offset.Zero,
                end = Offset(w, h)
            ),
            cornerRadius = CornerRadius(r, r)
        )

        val cream = Color(0xFFF3E8C8)
        val stroke = (size.minDimension * 0.068f).coerceIn(2f, 8f)

        // Left & right stylized open book pages
        val bookPath = Path().apply {
            moveTo(w * 0.50f, h * 0.40f)
            quadraticTo(w * 0.34f, h * 0.30f, w * 0.18f, h * 0.34f)
            lineTo(w * 0.18f, h * 0.68f)
            quadraticTo(w * 0.34f, h * 0.65f, w * 0.48f, h * 0.73f)

            moveTo(w * 0.50f, h * 0.40f)
            quadraticTo(w * 0.66f, h * 0.30f, w * 0.82f, h * 0.34f)
            lineTo(w * 0.82f, h * 0.68f)
            quadraticTo(w * 0.66f, h * 0.65f, w * 0.52f, h * 0.73f)
        }
        drawPath(
            path = bookPath,
            color = cream.copy(alpha = 0.92f),
            style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Rising acoustic spark / path diagonally across the emblem
        val pulsePath = Path().apply {
            moveTo(w * 0.15f, h * 0.79f)
            lineTo(w * 0.28f, h * 0.88f)
            lineTo(w * 0.36f, h * 0.72f)
            lineTo(w * 0.43f, h * 0.82f)
            lineTo(w * 0.76f, h * 0.18f)
        }
        drawPath(
            path = pulsePath,
            color = WarmGoldSoft,
            style = Stroke(width = stroke * 1.15f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Subtle arrow chevron tip
        val arrowTip = Path().apply {
            moveTo(w * 0.66f, h * 0.18f)
            lineTo(w * 0.77f, h * 0.17f)
            lineTo(w * 0.79f, h * 0.28f)
        }
        drawPath(
            path = arrowTip,
            color = WarmGoldSoft,
            style = Stroke(width = stroke * 1.05f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}

/**
 * Top-level Atelier Header with Book-Spark crest on left, Fraunces title + subtitle, and optional trailing slot.
 */
@Composable
fun AtelierBrandHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    trailingContent: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FluentPathBookEmblem(
                modifier = Modifier.size(40.dp),
                cornerRadius = 11.dp
            )
            Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FrauncesFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 22.sp
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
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
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            content = trailingContent
        )
    }
}

/**
 * Sub-screen Atelier Header with circular back button, Fraunces title + muted subtitle, and optional actions.
 */
@Composable
fun AtelierSubpageHeader(
    title: String,
    subtitle: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    backTestTag: String? = null,
    trailingContent: @Composable RowScope.() -> Unit = {
        Icon(
            imageVector = Icons.Rounded.MoreHoriz,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
            modifier = Modifier.size(22.dp)
        )
    }
) {
    val isDark = LocalFluentPathDarkTheme.current
    val backCircleBg = if (isDark) DarkSlateContainer else Color(0xFFEDE6D1)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FrostedGlassSurface(
                shape = CircleShape,
                blurRadius = 16.dp,
                accentTint = MaterialTheme.colorScheme.primary,
                borderWidth = 1.2.dp,
                elevation = if (isDark) 9.dp else 7.dp,
                modifier = Modifier.size(46.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .fillMaxSize()
                        .then(if (backTestTag != null) Modifier.testTag(backTestTag) else Modifier)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = adaptiveCardAccentColor(MaterialTheme.colorScheme.primary),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FrauncesFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 21.sp
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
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
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            content = trailingContent
        )
    }
}

/**
 * Elevated 3D-feel luminous icon badge with colored drop shadow, subtle inner glass specular rim,
 * and crisp high-contrast vector glyph so button icons visibly pop off frosted glass cards.
 */
@Composable
fun PopIconBadge(
    icon: ImageVector,
    accentColor: Color,
    modifier: Modifier = Modifier,
    secondaryColor: Color? = null,
    size: Dp = 44.dp,
    iconSize: Dp = 22.dp,
    cornerRadius: Dp = 15.dp,
    contentDescription: String? = null
) {
    val isDark = LocalFluentPathDarkTheme.current
    val shape = RoundedCornerShape(cornerRadius)
    val brightPrimary = if (isDark) brightenAccentForDarkGlass(accentColor) else accentColor
    val topGrad = if (isDark) {
        lerp(brightPrimary, Color.White, 0.18f)
    } else {
        lerp(accentColor, Color.White, 0.14f)
    }
    val bottomGrad = secondaryColor?.let {
        if (isDark) lerp(brightenAccentForDarkGlass(it), Color.Black, 0.25f) else lerp(it, Color.Black, 0.12f)
    } ?: lerp(accentColor, Color.Black, if (isDark) 0.30f else 0.18f)

    val glowShadow = if (isDark) brightPrimary.copy(alpha = 0.58f) else accentColor.copy(alpha = 0.38f)
    val iconTint = if (isDark && topGrad.luminance() > 0.62f) Color(0xFF071B20) else Color(0xFFFAF7ED)

    Surface(
        modifier = modifier
            .size(size)
            .shadow(
                elevation = if (isDark) 8.dp else 6.dp,
                shape = shape,
                ambientColor = glowShadow,
                spotColor = glowShadow
            ),
        shape = shape,
        color = Color.Transparent,
        border = BorderStroke(
            width = 1.1.dp,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = if (isDark) 0.56f else 0.78f),
                    Color.White.copy(alpha = 0.14f)
                )
            )
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(topGrad, bottomGrad),
                        start = Offset.Zero,
                        end = Offset(140f, 140f)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = iconTint,
                modifier = Modifier.size(iconSize)
            )
        }
    }
}

/**
 * Warm Gold / Sand uppercase monospace badge pill used across all 19 mockups.
 */
@Composable
fun AtelierTagPill(
    text: String,
    modifier: Modifier = Modifier,
    isGold: Boolean = true,
    onDarkSurface: Boolean = false
) {
    val isDark = LocalFluentPathDarkTheme.current
    val bgColor = when {
        onDarkSurface && isGold -> WarmGoldSoft
        onDarkSurface -> Color.White.copy(alpha = 0.14f)
        isGold && isDark -> Color(0xFF332D19)
        isGold -> WarmGoldSoft
        isDark -> DarkSlateContainer
        else -> WarmSandContainer
    }
    val textColor = when {
        onDarkSurface && isGold -> OxfordTealDeep
        onDarkSurface -> Color(0xFFDCEBE7)
        isGold && isDark -> Color(0xFFF3DE9A)
        isGold -> OxfordTeal
        isDark -> Color(0xFFC5D0CE)
        else -> Color(0xFF5D6154)
    }

    val borderColor = when {
        onDarkSurface -> Color.White.copy(alpha = 0.22f)
        isDark -> Color.White.copy(alpha = 0.12f)
        else -> Color.White.copy(alpha = 0.72f)
    }

    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = bgColor,
        border = BorderStroke(0.8.dp, borderColor)
    ) {
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.9.sp,
                fontSize = 10.sp
            ),
            color = textColor,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/**
 * Apple-style Material 3 Frosted Glass card used across the application.
 * Combines a semi-transparent [Surface], a blurred background frost plane via [Modifier.blur],
 * subtle directional specular borders, and spring press physics when clickable.
 */
@Composable
fun AtelierCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    FrostedGlassSurface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cornerRadius),
        blurRadius = 18.dp,
        accentTint = MaterialTheme.colorScheme.primary,
        elevation = if (isDark) 8.dp else 6.dp,
        onClick = onClick,
        content = content
    )
}

/**
 * Deep Midnight Forest frosted glass hero card (#0B2E33 -> #082429) used for IELTS Path,
 * Band Estimate, Grammar Focus, and Word of the Day with blurred emerald frost backing and subtle specular rim.
 */
@Composable
fun AtelierDarkHeroCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    FrostedGlassSurface(
        modifier = modifier
            .fillMaxWidth()
            .liquidGlassHeroSheen(cornerRadius = cornerRadius, accentColor = WarmGold),
        shape = RoundedCornerShape(cornerRadius),
        blurRadius = 22.dp,
        accentTint = WarmGold,
        surfaceColorOverride = OxfordTealDeep,
        surfaceAlpha = 0.82f,
        elevation = 8.dp,
        forceDarkSurface = true,
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            OxfordTealDeep.copy(alpha = 0.72f),
                            Color(0xFF0A2A2F).copy(alpha = 0.68f),
                            OxfordTealDark.copy(alpha = 0.74f)
                        )
                    )
                ),
            content = content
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
 * Animated radial IELTS Band gauge styled after Mockup 16 (gold sweep arc on dark forest card).
 */
@Composable
fun BandArcGauge(
    currentBand: Double,
    targetBand: Double,
    size: Dp = 126.dp,
    onDarkSurface: Boolean = true,
    modifier: Modifier = Modifier
) {
    val targetFraction = ((currentBand - 3.0) / 6.0).toFloat().coerceIn(0.08f, 1f)
    val goalFraction = ((targetBand - 3.0) / 6.0).toFloat().coerceIn(0.1f, 1f)
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "bandArcSweep"
    )

    val trackColor = if (onDarkSurface) Color(0xFF28484B) else MaterialTheme.colorScheme.surfaceContainerHigh
    val primaryText = if (onDarkSurface) Color(0xFFFAF7ED) else MaterialTheme.colorScheme.onSurface
    val subText = if (onDarkSurface) Color(0xFFCBBE96) else MaterialTheme.colorScheme.secondary

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
            val strokePx = 10.dp.toPx()
            val arcSize = Size(this.size.width, this.size.height)
            val startAngle = -90f
            val fullSweep = 360f

            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokePx, cap = StrokeCap.Round),
                size = arcSize
            )

            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(WarmGold, Color(0xFFDDB66E), WarmGold)
                ),
                startAngle = startAngle,
                sweepAngle = fullSweep * animatedFraction,
                useCenter = false,
                style = Stroke(width = strokePx, cap = StrokeCap.Round),
                size = arcSize
            )

            val goalAngleRad = (startAngle + fullSweep * goalFraction) * (PI / 180.0)
            val radius = this.size.minDimension / 2f
            val cx = this.size.width / 2f + (radius * cos(goalAngleRad)).toFloat()
            val cy = this.size.height / 2f + (radius * sin(goalAngleRad)).toFloat()
            drawCircle(
                color = Color(0xFFFAF7ED),
                radius = 4.5.dp.toPx(),
                center = Offset(cx, cy)
            )
            drawCircle(
                color = WarmGold,
                radius = 2.8.dp.toPx(),
                center = Offset(cx, cy)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = String.format("%.1f", currentBand),
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.SemiBold
                ),
                color = primaryText
            )
            if (targetBand > 0) {
                Text(
                    text = "GOAL ${String.format("%.1f", targetBand)}",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                    color = subText
                )
            }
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
                    .size(168.dp)
                    .padding(10.dp)
            ) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val r = size.minDimension / 2f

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
                drawLine(gridColor, Offset(cx, cy - r), Offset(cx, cy + r), strokeWidth = 1.5f)
                drawLine(gridColor, Offset(cx - r, cy), Offset(cx + r, cy), strokeWidth = 1.5f)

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

                val curPath = Path().apply {
                    moveTo(cx, cy - r * animSpeak)
                    lineTo(cx + r * animWrite, cy)
                    lineTo(cx, cy + r * animRead)
                    lineTo(cx - r * animListen, cy)
                    close()
                }
                drawPath(path = curPath, color = currentColor.copy(alpha = 0.22f))
                drawPath(path = curPath, color = currentColor, style = Stroke(width = 5f, cap = StrokeCap.Round))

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
    val isDark = LocalFluentPathDarkTheme.current
    FrostedGlassSurface(
        modifier = modifier.fillMaxWidth(),
        shape = CircleShape,
        blurRadius = 20.dp,
        accentTint = MaterialTheme.colorScheme.primary,
        elevation = if (isDark) 8.dp else 5.dp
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
                        .clip(CircleShape)
                        .clickable { onSelect(mode) }
                        .testTag("mode_${mode.name.lowercase()}"),
                    shape = CircleShape,
                    color = if (active) MaterialTheme.colorScheme.primary else Color.Transparent,
                    shadowElevation = if (active) 2.dp else 0.dp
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
    val isDark = LocalFluentPathDarkTheme.current
    val fillColor = MaterialTheme.colorScheme.primary
    val trackColor = if (isDark) Color(0xFF1D343B) else Color(0xFFE7DFC7)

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
            Text(
                text = String.format("%.1f", score),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.SemiBold
                ),
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(CircleShape)
                .background(trackColor)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedFraction)
                    .height(7.dp)
                    .clip(CircleShape)
                    .background(fillColor)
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
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = JetBrainsMonoFamily,
                    letterSpacing = 1.1.sp
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (actionLabel != null && onActionClick != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = onActionClick)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

/**
 * Clean Atelier SRS Memory Retention Curve card matching Mockup 10.
 */
@Composable
fun ForgettingCurveChart(modifier: Modifier = Modifier) {
    val curveColor = MaterialTheme.colorScheme.primary
    val baselineColor = MaterialTheme.colorScheme.outlineVariant

    AtelierCard(
        modifier = modifier,
        cornerRadius = 22.dp
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(92.dp)
            ) {
                val w = size.width
                val h = size.height
                val bottomY = h - 6f

                drawLine(
                    color = baselineColor,
                    start = Offset(0f, bottomY),
                    end = Offset(w, bottomY),
                    strokeWidth = 1.2.dp.toPx()
                )

                val curve = Path().apply {
                    moveTo(0f, h * 0.92f)
                    cubicTo(w * 0.14f, h * 0.24f, w * 0.26f, h * 0.42f, w * 0.38f, h * 0.34f)
                    cubicTo(w * 0.50f, h * 0.28f, w * 0.58f, h * 0.48f, w * 0.68f, h * 0.18f)
                    cubicTo(w * 0.78f, h * 0.06f, w * 0.88f, h * 0.26f, w, h * 0.12f)
                }

                drawPath(
                    path = curve,
                    color = curveColor,
                    style = Stroke(width = 2.8.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("DAY 1", "DAY 3", "DAY 7", "DAY 14").forEach { day ->
                    Text(
                        text = day,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

/**
 * Multi-tone Deep Emerald & Gold waveform visualizer matching Mockup 06 Listening Lab.
 */
@Composable
fun AnimatedAudioWave(
    isActive: Boolean,
    audioLevel: Float = 0f,
    modifier: Modifier = Modifier,
    barColor: Color = OxfordTeal
) {
    val phaseState: State<Float> = if (isActive) {
        val transition = rememberInfiniteTransition(label = "wave")
        transition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "wavePhase"
        )
    } else {
        remember { mutableFloatStateOf(0f) }
    }
    val smoothLevelState = animateFloatAsState(
        targetValue = if (isActive) audioLevel.coerceIn(0.28f, 1f) else 0f,
        animationSpec = tween(durationMillis = 110),
        label = "micAmplitude"
    )

    val secondaryBar = WarmGold
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        val phase = phaseState.value
        val smoothLevel = smoothLevelState.value
        val barCount = 26
        val gap = size.width / barCount
        val centerY = size.height / 2f
        for (i in 0 until barCount) {
            val edgeDamping = sin((i.toFloat() / (barCount - 1)) * PI).toFloat().coerceIn(0.30f, 1f)
            val basePattern = ((sin(i * 1.15f) + cos(i * 0.65f)) * 0.25f + 0.50f).coerceIn(0.22f, 0.92f)
            val amplitude = if (isActive) {
                val wavePulse = (sin(phase + i * 0.55f) + 1f) / 2f
                val gain = 0.45f + 0.55f * smoothLevel
                (0.24f + 0.72f * wavePulse * gain) * edgeDamping
            } else {
                basePattern * (0.65f + 0.35f * edgeDamping)
            }
            val barHeight = size.height * amplitude.coerceIn(0.18f, 0.95f)
            val x = i * gap + gap / 2f
            val color = if (i % 4 == 1 || i % 7 == 3) secondaryBar else barColor
            drawLine(
                color = if (isActive) color else color.copy(alpha = 0.85f),
                start = Offset(x, centerY - barHeight / 2f),
                end = Offset(x, centerY + barHeight / 2f),
                strokeWidth = (gap * 0.40f).coerceIn(4f, 8.dp.toPx()),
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
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f),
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
                        "Allow Microphone in Android Settings to use on-device speech recognition."
                    } else {
                        "Grant mic access for on-device Speech-to-Text and spoken practice."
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
