package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import kotlinx.coroutines.launch
import kotlin.math.max
import kotlin.random.Random

val CardTitleOffWhite = Color(0xFFF8FAFC)
val CardSubtitleLightSlate = Color(0xFFCBD5E1)

private val SnappyEaseOut = CubicBezierEasing(0.0f, 0.0f, 0.2f, 1.0f)

/**
 * Deterministic 96x96 monochrome micro-noise tile cached once for faint matte glass grain (~2.5% opacity).
 */
internal val MatteMicroNoiseBrush: ShaderBrush by lazy {
    val size = 96
    val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val pixels = IntArray(size * size)
    val rng = Random(20261205)
    for (i in pixels.indices) {
        val bright = rng.nextBoolean()
        val alpha = rng.nextInt(5, 10)
        val rgb = if (bright) 0xFFFFFF else 0x000000
        pixels[i] = (alpha shl 24) or rgb
    }
    bmp.setPixels(pixels, 0, size, 0, 0, size, size)
    ShaderBrush(
        ImageShader(
            image = bmp.asImageBitmap(),
            tileModeX = TileMode.Repeated,
            tileModeY = TileMode.Repeated
        )
    )
}

/**
 * Boosts dark/muted semantic accent colors so icons, badges, borders, and score pills
 * remain effortlessly legible against dark translucent glass surfaces.
 */
fun brightenAccentForDarkGlass(accent: Color): Color {
    return when (accent) {
        SlateIndigo -> Color(0xFF93C5FD)
        OxfordTeal -> Color(0xFF5EEAD4)
        MasteryEmerald -> Color(0xFF4ADE80)
        TerracottaAccent -> Color(0xFFFF9B71)
        WarmGold -> Color(0xFFFCD34D)
        else -> {
            if (accent.luminance() < 0.42f) {
                lerp(accent, Color.White, 0.48f)
            } else {
                accent
            }
        }
    }
}

@Composable
fun adaptiveCardTitleColor(): Color =
    if (LocalFluentPathDarkTheme.current) CardTitleOffWhite else Color(0xFF0D2B2F)

@Composable
fun adaptiveCardSubtitleColor(): Color =
    if (LocalFluentPathDarkTheme.current) CardSubtitleLightSlate else Color(0xFF5E655A)

@Composable
fun adaptiveCardAccentColor(accent: Color): Color =
    if (LocalFluentPathDarkTheme.current) brightenAccentForDarkGlass(accent) else accent

/**
 * Core Apple-style Frosted Glass Composable built on Material 3 [Surface]:
 * - Layer 1 (Background): Dedicated frost-diffusion plane blurred with [Modifier.blur] & [BlurredEdgeTreatment]
 *   so underlying luminous color zones diffuse organically without blurring foreground text or icons.
 * - Layer 2 (Material 3 Surface): Semi-transparent [MaterialTheme.colorScheme] surface tint + subtle
 *   directional specular border ([BorderStroke]) + crisp 1px top lens highlight and matte micro-grain.
 */
@Composable
fun FrostedGlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    blurRadius: Dp = 18.dp,
    accentTint: Color = MaterialTheme.colorScheme.primary,
    surfaceColorOverride: Color? = null,
    surfaceAlpha: Float? = null,
    borderWidth: Dp = 1.dp,
    elevation: Dp = 6.dp,
    forceDarkSurface: Boolean = false,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = forceDarkSurface || LocalFluentPathDarkTheme.current
    val resolvedTint = if (isDark) brightenAccentForDarkGlass(accentTint) else accentTint
    val resolvedAlpha = surfaceAlpha ?: if (isDark) 0.58f else 0.66f
    val m3BaseSurface = surfaceColorOverride ?: if (isDark) {
        lerp(MaterialTheme.colorScheme.surface, Color(0xFF0C2026), 0.35f)
    } else {
        lerp(MaterialTheme.colorScheme.surface, Color.White, 0.35f)
    }
    val semiTransparentSurface = m3BaseSurface.copy(alpha = resolvedAlpha)
    val contentColor = if (forceDarkSurface) CardTitleOffWhite else MaterialTheme.colorScheme.onSurface
    val borderStroke = liquidGlassBorder(
        accentColor = resolvedTint,
        width = borderWidth,
        onDarkSurface = isDark
    )
    val shadowTint = if (isDark) Color.Black.copy(alpha = 0.54f) else Color(0xFF0D2B2F).copy(alpha = 0.12f)

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (onClick != null && isPressed) 0.984f else 1f,
        animationSpec = spring(dampingRatio = 0.68f, stiffness = 550f),
        label = "frostedGlassPress"
    )

    val interactiveModifier = if (onClick != null) {
        modifier
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            }
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = shadowTint,
                spotColor = shadowTint
            )
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = resolvedTint.copy(alpha = 0.22f)),
                onClick = onClick
            )
    } else {
        modifier
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = shadowTint,
                spotColor = shadowTint
            )
            .clip(shape)
    }

    Box(
        modifier = interactiveModifier,
        propagateMinConstraints = true
    ) {
        // Blurred background frost plane (Compose Modifier.blur + BlurredEdgeTreatment)
        Box(
            modifier = Modifier
                .matchParentSize()
                .blur(
                    radius = blurRadius,
                    edgeTreatment = BlurredEdgeTreatment(shape)
                )
                .drawWithCache {
                    val topBloom = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = if (isDark) 0.22f else 0.72f),
                            resolvedTint.copy(alpha = if (isDark) 0.12f else 0.16f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.18f, size.height * 0.12f),
                        radius = (size.maxDimension * 0.78f).coerceAtLeast(1f)
                    )
                    val bottomWarmBloom = Brush.radialGradient(
                        colors = listOf(
                            WarmGold.copy(alpha = if (isDark) 0.14f else 0.24f),
                            resolvedTint.copy(alpha = if (isDark) 0.10f else 0.12f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.86f, size.height * 0.88f),
                        radius = (size.maxDimension * 0.72f).coerceAtLeast(1f)
                    )
                    val baseVeil = if (isDark) {
                        Color(0x8810242B)
                    } else {
                        Color(0x9EFDFBF5)
                    }
                    onDrawBehind {
                        drawRect(color = baseVeil)
                        drawRect(brush = topBloom)
                        drawRect(brush = bottomWarmBloom)
                    }
                }
        )

        // Material 3 semi-transparent Surface with subtle directional border & crisp foreground content
        Surface(
            shape = shape,
            color = semiTransparentSurface,
            contentColor = contentColor,
            border = borderStroke,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Box(
                modifier = Modifier.drawWithCache {
                    val topLensSheen = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = if (isDark) 0.12f else 0.34f),
                            Color.Transparent
                        ),
                        startY = 0f,
                        endY = (size.height * 0.36f).coerceAtLeast(1f)
                    )
                    val insetX = (size.minDimension * 0.12f).coerceAtMost(size.width * 0.24f)
                    val endX = (size.width - insetX).coerceAtLeast(insetX + 1f)
                    val topBevelBrush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.White.copy(alpha = if (isDark) 0.36f else 0.90f),
                            Color.White.copy(alpha = if (isDark) 0.36f else 0.90f),
                            Color.Transparent
                        ),
                        startX = insetX,
                        endX = endX
                    )
                    val strokePx = 1.dp.toPx().coerceIn(1f, 2f)
                    onDrawWithContent {
                        drawContent()
                        drawRect(brush = topLensSheen)
                        drawRect(brush = MatteMicroNoiseBrush)
                        drawLine(
                            brush = topBevelBrush,
                            start = Offset(insetX, strokePx * 0.85f),
                            end = Offset(endX, strokePx * 0.85f),
                            strokeWidth = strokePx
                        )
                    }
                },
                content = content
            )
        }
    }
}

/**
 * Tactile Apple-style frosted glass card button built on Material 3 [Surface] + [Modifier.blur]
 * with responsive spring press compression and border luminescence lift.
 */
@Composable
fun TactileGlassCardButton(
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    forceDarkSurface: Boolean = false,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = forceDarkSurface || LocalFluentPathDarkTheme.current
    val brightAccent = remember(accentColor) { brightenAccentForDarkGlass(accentColor) }
    val displayAccent = if (isDark) brightAccent else accentColor
    val shape = RoundedCornerShape(cornerRadius)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scope = rememberCoroutineScope()
    val tapGlowAnim = remember { Animatable(0f) }

    LaunchedEffect(isPressed) {
        if (isPressed) {
            tapGlowAnim.snapTo(1f)
        } else if (tapGlowAnim.value > 0f) {
            tapGlowAnim.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 280, easing = SnappyEaseOut)
            )
        }
    }

    val pressProgress by animateFloatAsState(
        targetValue = if (isPressed) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.68f, stiffness = 550f),
        label = "liquidGlassSpringPress"
    )
    val glowStrength = max(pressProgress, tapGlowAnim.value)
    val animatedShadowElevation = ((if (isDark) 12f else 8f) * (1f - 0.78f * pressProgress)).dp

    val borderTop = if (isDark) {
        lerp(Color.White.copy(alpha = 0.36f), brightAccent.copy(alpha = 0.94f), glowStrength)
    } else {
        lerp(Color.White.copy(alpha = 0.96f), accentColor.copy(alpha = 0.76f), glowStrength)
    }
    val borderMid = if (isDark) {
        lerp(brightAccent.copy(alpha = 0.24f), brightAccent.copy(alpha = 0.78f), glowStrength)
    } else {
        lerp(Color(0xFFDAD1B8).copy(alpha = 0.56f), accentColor.copy(alpha = 0.54f), glowStrength)
    }
    val borderBottom = if (isDark) {
        lerp(Color.White.copy(alpha = 0.14f), brightAccent.copy(alpha = 0.50f), glowStrength)
    } else {
        lerp(WarmGold.copy(alpha = 0.28f), accentColor.copy(alpha = 0.42f), glowStrength)
    }

    val m3SemiTransparentSurface = if (isDark) {
        lerp(Color(0xFF0E2128), brightAccent, 0.06f).copy(alpha = 0.62f)
    } else {
        lerp(MaterialTheme.colorScheme.surface, accentColor, 0.03f).copy(alpha = 0.68f)
    }
    val defaultContentColor = if (isDark) CardTitleOffWhite else Color(0xFF0D2B2F)

    Box(
        modifier = modifier
            .graphicsLayer {
                val s = 1f - 0.018f * pressProgress
                scaleX = s
                scaleY = s
                translationY = pressProgress * 1.2.dp.toPx()
            }
            .drawBehind {
                val rPx = cornerRadius.toPx()
                if (glowStrength > 0.01f) {
                    drawRoundRect(
                        color = displayAccent.copy(alpha = 0.24f * glowStrength),
                        topLeft = Offset(-1.5.dp.toPx(), -1.5.dp.toPx()),
                        size = Size(size.width + 3.dp.toPx(), size.height + 3.dp.toPx()),
                        cornerRadius = CornerRadius(rPx + 1.5.dp.toPx(), rPx + 1.5.dp.toPx()),
                        style = Stroke(width = 2.2.dp.toPx())
                    )
                }
            }
            .shadow(
                elevation = animatedShadowElevation,
                shape = shape,
                ambientColor = if (isDark) Color.Black.copy(alpha = 0.65f) else Color(0xFF0D2B2F).copy(alpha = 0.13f),
                spotColor = if (isDark) Color.Black.copy(alpha = 0.72f) else Color(0xFF0D2B2F).copy(alpha = 0.15f)
            )
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = displayAccent.copy(alpha = 0.24f)),
                onClick = {
                    scope.launch {
                        tapGlowAnim.snapTo(1f)
                        tapGlowAnim.animateTo(
                            targetValue = 0f,
                            animationSpec = tween(durationMillis = 280, easing = SnappyEaseOut)
                        )
                    }
                    onClick()
                }
            ),
        propagateMinConstraints = true
    ) {
        // Blurred luminous frost underlay
        Box(
            modifier = Modifier
                .matchParentSize()
                .blur(radius = 18.dp, edgeTreatment = BlurredEdgeTreatment(shape))
                .drawWithCache {
                    val topCaustic = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = if (isDark) 0.22f else 0.76f),
                            displayAccent.copy(alpha = if (isDark) 0.14f else 0.18f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.18f, size.height * 0.10f),
                        radius = (size.maxDimension * 0.78f).coerceAtLeast(1f)
                    )
                    val bottomAccentBloom = Brush.radialGradient(
                        colors = listOf(
                            displayAccent.copy(alpha = if (isDark) 0.16f else 0.14f),
                            WarmGold.copy(alpha = if (isDark) 0.08f else 0.16f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.88f, size.height * 0.90f),
                        radius = (size.maxDimension * 0.68f).coerceAtLeast(1f)
                    )
                    val frostBase = if (isDark) Color(0x8A10242B) else Color(0xA4FBF8EE)
                    onDrawBehind {
                        drawRect(color = frostBase)
                        drawRect(brush = topCaustic)
                        drawRect(brush = bottomAccentBloom)
                    }
                }
        )

        Surface(
            shape = shape,
            color = m3SemiTransparentSurface,
            contentColor = defaultContentColor,
            border = BorderStroke(
                width = (1.1f + 0.45f * glowStrength).dp,
                brush = Brush.linearGradient(
                    colors = listOf(borderTop, borderMid, borderBottom, borderTop.copy(alpha = 0.35f)),
                    start = Offset.Zero,
                    end = Offset(720f, 720f)
                )
            ),
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Box(
                modifier = Modifier.drawWithContent {
                    drawContent()
                    val rPx = cornerRadius.toPx()
                    drawRoundRect(
                        brush = MatteMicroNoiseBrush,
                        cornerRadius = CornerRadius(rPx, rPx)
                    )
                    val bevelAlpha = (if (isDark) 0.42f else 0.92f) * (1f - 0.65f * pressProgress)
                    if (bevelAlpha > 0.01f) {
                        val strokePx = 1.dp.toPx().coerceIn(1f, 2.2f)
                        val insetX = rPx * 0.48f
                        drawLine(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.White.copy(alpha = bevelAlpha),
                                    Color.White.copy(alpha = bevelAlpha),
                                    Color.Transparent
                                ),
                                startX = insetX,
                                endX = (size.width - insetX).coerceAtLeast(insetX + 1f)
                            ),
                            start = Offset(insetX, strokePx * 0.9f),
                            end = Offset((size.width - insetX).coerceAtLeast(insetX + 1f), strokePx * 0.9f),
                            strokeWidth = strokePx
                        )
                    }
                    if (glowStrength > 0.01f) {
                        drawRoundRect(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    displayAccent.copy(alpha = 0.16f * glowStrength),
                                    Color.Transparent
                                ),
                                center = Offset(size.width * 0.5f, size.height * 0.15f),
                                radius = size.maxDimension * 0.85f
                            ),
                            cornerRadius = CornerRadius(rPx, rPx)
                        )
                    }
                },
                content = content
            )
        }
    }
}

/**
 * Apple Liquid Glass optical frosted modifier for standalone containers that cannot use [FrostedGlassSurface].
 */
@Composable
fun Modifier.liquidGlassEffect(
    cornerRadius: Dp = 24.dp,
    accentTint: Color = OxfordTeal,
    isDarkSurface: Boolean = false,
    elevation: Dp = 7.dp
): Modifier {
    val isDarkTheme = LocalFluentPathDarkTheme.current
    val effectiveDark = isDarkSurface || isDarkTheme
    val shape = RoundedCornerShape(cornerRadius)

    val topLeftSpecular = if (effectiveDark) Color.White.copy(alpha = 0.34f) else Color.White.copy(alpha = 0.97f)
    val midRim = if (effectiveDark) accentTint.copy(alpha = 0.24f) else Color(0xFFDCD3BA).copy(alpha = 0.54f)
    val bottomRightRim = if (effectiveDark) WarmGold.copy(alpha = 0.20f) else WarmGold.copy(alpha = 0.26f)
    val bottomEdgeSpecular = if (effectiveDark) Color.White.copy(alpha = 0.12f) else Color.White.copy(alpha = 0.55f)

    val glassFillTop = when {
        isDarkSurface -> Color(0xBA133037)
        isDarkTheme -> Color(0xB3152D34)
        else -> Color(0xC7FFFFFF)
    }
    val glassFillMid = when {
        isDarkSurface -> Color(0xB00D252C)
        isDarkTheme -> Color(0xA60F2127)
        else -> Color(0xB5FAF7EC)
    }
    val glassFillBottom = when {
        isDarkSurface -> Color(0xBA091B20)
        isDarkTheme -> Color(0xAD0B181D)
        else -> Color(0xABF4EFE1)
    }

    val shadowTint = if (effectiveDark) {
        Color.Black.copy(alpha = 0.52f)
    } else {
        Color(0xFF0D2B2F).copy(alpha = 0.11f)
    }

    return this
        .shadow(
            elevation = elevation,
            shape = shape,
            ambientColor = shadowTint,
            spotColor = shadowTint
        )
        .clip(shape)
        .background(
            brush = Brush.verticalGradient(
                colors = listOf(glassFillTop, glassFillMid, glassFillBottom)
            ),
            shape = shape
        )
        .border(
            width = 1.05.dp,
            brush = Brush.linearGradient(
                colors = listOf(topLeftSpecular, midRim, bottomRightRim, bottomEdgeSpecular),
                start = Offset.Zero,
                end = Offset(720f, 720f)
            ),
            shape = shape
        )
        .drawWithCache {
            val rPx = cornerRadius.toPx()
            val cr = CornerRadius(rPx, rPx)
            val diagonalSheen = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = if (effectiveDark) 0.10f else 0.44f),
                    Color.White.copy(alpha = if (effectiveDark) 0.03f else 0.14f),
                    Color.Transparent,
                    accentTint.copy(alpha = if (effectiveDark) 0.05f else 0.03f)
                ),
                start = Offset(0f, 0f),
                end = Offset(size.width * 0.78f, size.height * 0.72f)
            )
            val topCaustic = Brush.radialGradient(
                colors = listOf(
                    Color.White.copy(alpha = if (effectiveDark) 0.11f else 0.40f),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.22f, size.height * 0.02f),
                radius = (size.maxDimension * 0.65f).coerceAtLeast(1f)
            )
            val bottomRefraction = Brush.radialGradient(
                colors = listOf(
                    accentTint.copy(alpha = if (effectiveDark) 0.10f else 0.06f),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.86f, size.height * 0.94f),
                radius = (size.minDimension * 0.82f).coerceAtLeast(1f)
            )
            val insetX = rPx * 0.44f
            val endX = (size.width - insetX).coerceAtLeast(insetX + 1f)
            val topBevelBrush = Brush.horizontalGradient(
                colors = listOf(
                    Color.Transparent,
                    Color.White.copy(alpha = if (effectiveDark) 0.36f else 0.94f),
                    Color.White.copy(alpha = if (effectiveDark) 0.36f else 0.94f),
                    Color.Transparent
                ),
                startX = insetX,
                endX = endX
            )
            val bevelStrokePx = 1.dp.toPx().coerceIn(1f, 2.2f)

            onDrawWithContent {
                drawContent()
                drawRoundRect(brush = diagonalSheen, cornerRadius = cr)
                drawRoundRect(brush = topCaustic, cornerRadius = cr)
                drawRoundRect(brush = MatteMicroNoiseBrush, cornerRadius = cr)
                drawRoundRect(brush = bottomRefraction, cornerRadius = cr)
                drawLine(
                    brush = topBevelBrush,
                    start = Offset(insetX, bevelStrokePx * 0.9f),
                    end = Offset(endX, bevelStrokePx * 0.9f),
                    strokeWidth = bevelStrokePx
                )
            }
        }
}

/**
 * Floating Apple-style Frosted Glass capsule modifier for pills & segmented controls.
 */
@Composable
fun Modifier.liquidGlassCapsule(
    accentTint: Color = OxfordTeal,
    elevation: Dp = 14.dp,
    isDarkOverride: Boolean? = null
): Modifier {
    val isDark = isDarkOverride ?: LocalFluentPathDarkTheme.current
    val fillTop = if (isDark) Color(0xC4162F36) else Color(0xCCFFFFFF)
    val fillMid = if (isDark) Color(0xBA0F2229) else Color(0xBDFBF8EE)
    val fillBottom = if (isDark) Color(0xC70A181D) else Color(0xB5F1EAD9)

    val rimStart = if (isDark) Color.White.copy(alpha = 0.42f) else Color.White.copy(alpha = 0.98f)
    val rimMid = if (isDark) accentTint.copy(alpha = 0.34f) else Color(0xFFD4C9AE).copy(alpha = 0.55f)
    val rimEnd = if (isDark) WarmGold.copy(alpha = 0.24f) else Color.White.copy(alpha = 0.72f)

    val shadowTint = if (isDark) Color.Black.copy(alpha = 0.68f) else Color(0xFF0D2B2F).copy(alpha = 0.18f)

    return this
        .shadow(
            elevation = elevation,
            shape = CircleShape,
            ambientColor = shadowTint,
            spotColor = shadowTint
        )
        .clip(CircleShape)
        .background(
            brush = Brush.verticalGradient(listOf(fillTop, fillMid, fillBottom)),
            shape = CircleShape
        )
        .border(
            width = 1.15.dp,
            brush = Brush.linearGradient(
                colors = listOf(rimStart, rimMid, rimEnd),
                start = Offset.Zero,
                end = Offset(600f, 180f)
            ),
            shape = CircleShape
        )
        .drawWithCache {
            val cr = CornerRadius(size.height / 2f, size.height / 2f)
            val topLensGlare = Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = if (isDark) 0.16f else 0.58f),
                    Color.White.copy(alpha = if (isDark) 0.03f else 0.14f),
                    Color.Transparent
                ),
                startY = 0f,
                endY = size.height * 0.52f
            )
            val insetX = (size.height * 0.38f).coerceAtMost(size.width * 0.25f)
            val endX = (size.width - insetX).coerceAtLeast(insetX + 1f)
            val topSpecularLine = Brush.horizontalGradient(
                colors = listOf(
                    Color.Transparent,
                    Color.White.copy(alpha = if (isDark) 0.48f else 0.96f),
                    Color.White.copy(alpha = if (isDark) 0.48f else 0.96f),
                    Color.Transparent
                ),
                startX = insetX,
                endX = endX
            )
            val strokePx = 1.1.dp.toPx().coerceIn(1f, 2.2f)
            onDrawWithContent {
                drawContent()
                drawRoundRect(brush = topLensGlare, cornerRadius = cr)
                drawRoundRect(brush = MatteMicroNoiseBrush, cornerRadius = cr)
                drawLine(
                    brush = topSpecularLine,
                    start = Offset(insetX, strokePx),
                    end = Offset(endX, strokePx),
                    strokeWidth = strokePx
                )
            }
        }
}

/**
 * Overlay modifier for rich gradient hero cards that adds Apple Liquid Glass refraction sheen,
 * matte micro-noise grain, crisp 4-sided Fresnel specular rim, and top lens bevel.
 */
@Composable
fun Modifier.liquidGlassHeroSheen(
    cornerRadius: Dp = 24.dp,
    accentColor: Color = WarmGold
): Modifier {
    return this.drawWithCache {
        val rPx = cornerRadius.toPx()
        val cr = CornerRadius(rPx, rPx)
        val diagonalSheen = Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.16f),
                Color.White.copy(alpha = 0.04f),
                Color.Transparent,
                accentColor.copy(alpha = 0.08f)
            ),
            start = Offset(0f, 0f),
            end = Offset(size.width * 0.85f, size.height * 0.85f)
        )
        val causticBrush = Brush.radialGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.16f),
                accentColor.copy(alpha = 0.09f),
                Color.Transparent
            ),
            center = Offset(size.width * 0.24f, size.height * 0.04f),
            radius = (size.width * 0.68f).coerceAtLeast(1f)
        )
        val rimBrush = Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.44f),
                accentColor.copy(alpha = 0.34f),
                Color.White.copy(alpha = 0.14f)
            ),
            start = Offset.Zero,
            end = Offset(size.width, size.height)
        )
        val rimStroke = Stroke(width = 1.15.dp.toPx())
        val insetX = rPx * 0.44f
        val endX = (size.width - insetX).coerceAtLeast(insetX + 1f)
        val bevelBrush = Brush.horizontalGradient(
            colors = listOf(
                Color.Transparent,
                Color.White.copy(alpha = 0.42f),
                Color.White.copy(alpha = 0.42f),
                Color.Transparent
            ),
            startX = insetX,
            endX = endX
        )
        val bevelPx = 1.dp.toPx().coerceIn(1f, 2.2f)

        onDrawWithContent {
            drawContent()
            drawRoundRect(brush = diagonalSheen, cornerRadius = cr)
            drawRoundRect(brush = causticBrush, cornerRadius = cr)
            drawRoundRect(brush = MatteMicroNoiseBrush, cornerRadius = cr)
            drawRoundRect(brush = rimBrush, cornerRadius = cr, style = rimStroke)
            drawLine(
                brush = bevelBrush,
                start = Offset(insetX, bevelPx),
                end = Offset(endX, bevelPx),
                strokeWidth = bevelPx
            )
        }
    }
}

/**
 * Translucent Material 3 frosted glass card component with blurred background layer,
 * semi-transparent surface tint, subtle specular border, and soft elevation shadow.
 */
@Composable
fun LiquidGlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    accentTint: Color = MaterialTheme.colorScheme.primary,
    elevation: Dp = 6.dp,
    blurRadius: Dp = 18.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    FrostedGlassSurface(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius),
        blurRadius = blurRadius,
        accentTint = accentTint,
        elevation = elevation,
        onClick = onClick,
        content = content
    )
}

/**
 * Helper to create a directional Fresnel specular glass BorderStroke for Material 3 Surface cards & pills.
 */
@Composable
fun liquidGlassBorder(
    accentColor: Color = MaterialTheme.colorScheme.primary,
    width: Dp = 1.0.dp,
    onDarkSurface: Boolean = false
): BorderStroke {
    val isDark = LocalFluentPathDarkTheme.current || onDarkSurface
    val topHighlight = if (isDark) Color.White.copy(alpha = 0.34f) else Color.White.copy(alpha = 0.94f)
    val midAccent = if (isDark) accentColor.copy(alpha = 0.28f) else Color(0xFFDCD3BA).copy(alpha = 0.56f)
    val bottomEdge = WarmGold.copy(alpha = if (isDark) 0.22f else 0.26f)
    return BorderStroke(
        width = width,
        brush = Brush.linearGradient(
            colors = listOf(topHighlight, midAccent, bottomEdge)
        )
    )
}
