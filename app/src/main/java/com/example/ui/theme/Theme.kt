package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = OxfordTeal,
    onPrimary = Color.White,
    primaryContainer = OxfordTealLight,
    onPrimaryContainer = OxfordTealDeep,
    secondary = TerracottaAccent,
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
    surfaceContainerLowest = IvorySurface,
    surfaceContainerLow = Color(0xFFFDFCF9),
    surfaceContainer = WarmSandContainer,
    surfaceContainerHigh = WarmSandHigh,
    outline = SubtleOutline,
    outlineVariant = Color(0xFFE6DFD2),
    error = GentleRose,
    onError = Color.White,
    errorContainer = GentleRoseSoft,
    onErrorContainer = Color(0xFF6B1D1D)
)

private val DarkColorScheme = darkColorScheme(
    primary = SoftMintTeal,
    onPrimary = OxfordTealDeep,
    primaryContainer = SoftMintContainer,
    onPrimaryContainer = OxfordTealLight,
    secondary = WarmAmberDark,
    onSecondary = Color(0xFF3E1907),
    secondaryContainer = WarmAmberContainer,
    onSecondaryContainer = TerracottaLight,
    tertiary = Color(0xFF9DB7DE),
    onTertiary = Color(0xFF152538),
    tertiaryContainer = Color(0xFF21344B),
    onTertiaryContainer = SlateIndigoLight,
    background = DarkSlateBg,
    onBackground = DarkCreamText,
    surface = DarkSlateSurface,
    onSurface = DarkCreamText,
    surfaceVariant = DarkSlateContainer,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLowest = Color(0xFF0A1015),
    surfaceContainerLow = DarkSlateSurface,
    surfaceContainer = DarkSlateContainer,
    surfaceContainerHigh = Color(0xFF273746),
    outline = DarkOutline,
    outlineVariant = Color(0xFF22303D),
    error = Color(0xFFEF9A9A),
    onError = Color(0xFF531414),
    errorContainer = Color(0xFF5F2323),
    onErrorContainer = GentleRoseSoft
)

val FluentPathShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun FluentPathTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = FluentPathShapes,
        content = content
    )
}
