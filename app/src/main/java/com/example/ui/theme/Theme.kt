package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val LocalFluentPathDarkTheme = staticCompositionLocalOf { false }

private val LightColorScheme = lightColorScheme(
    primary = OxfordTeal,
    onPrimary = Color.White,
    primaryContainer = WarmGoldSoft,
    onPrimaryContainer = OxfordTealDeep,
    secondary = WarmGold,
    onSecondary = Color.White,
    secondaryContainer = TerracottaLight,
    onSecondaryContainer = TerracottaDark,
    tertiary = SlateIndigo,
    onTertiary = Color.White,
    tertiaryContainer = SlateIndigoLight,
    onTertiaryContainer = InkSlate,
    background = IvoryBackground,
    onBackground = InkSlate,
    surface = IvorySurface,
    onSurface = InkSlate,
    surfaceVariant = WarmSandContainer,
    onSurfaceVariant = InkMuted,
    surfaceContainerLowest = Color(0xFFFDFCF7),
    surfaceContainerLow = IvorySurface,
    surfaceContainer = WarmSandContainer,
    surfaceContainerHigh = WarmSandHigh,
    outline = SubtleOutline,
    outlineVariant = Color(0xFFE5DEC9),
    error = GentleRose,
    onError = Color.White,
    errorContainer = GentleRoseSoft,
    onErrorContainer = Color(0xFF6B1D1D)
)

private val DarkColorScheme = darkColorScheme(
    primary = SoftMintTeal,
    onPrimary = OxfordTealDark,
    primaryContainer = SoftMintContainer,
    onPrimaryContainer = Color(0xFFEFE2AF),
    secondary = WarmAmberDark,
    onSecondary = Color(0xFF281D0A),
    secondaryContainer = WarmAmberContainer,
    onSecondaryContainer = Color(0xFFF7ECCC),
    tertiary = Color(0xFF93B8F8),
    onTertiary = Color(0xFF152538),
    tertiaryContainer = Color(0xFF1F3347),
    onTertiaryContainer = SlateIndigoLight,
    background = DarkSlateBg,
    onBackground = DarkCreamText,
    surface = DarkSlateSurface,
    onSurface = DarkCreamText,
    surfaceVariant = DarkSlateContainer,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLowest = Color(0xFF0A161A),
    surfaceContainerLow = DarkSlateSurface,
    surfaceContainer = DarkSlateContainer,
    surfaceContainerHigh = Color(0xFF1E363E),
    outline = DarkOutline,
    outlineVariant = Color(0xFF21383F),
    error = Color(0xFFEF9A9A),
    onError = Color(0xFF531414),
    errorContainer = Color(0xFF5F2323),
    onErrorContainer = GentleRoseSoft
)

val FluentPathShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun FluentPathTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalFluentPathDarkTheme provides darkTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = FluentPathShapes,
            content = content
        )
    }
}
