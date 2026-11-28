package com.qazaqtour.app.core.ui.theme

import androidx.compose.ui.graphics.luminance
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val Spruce = Color(0xFF1E5B3F)
private val SpruceLight = Color(0xFF93D4AE)

/** Brand green for the active theme: dark spruce on light surfaces, pale spruce on dark ones. */
@get:Composable
val MountainGreenPrimary: Color
    get() = MaterialTheme.colorScheme.primary
/** Rating-star amber; darkened on light surfaces to stay readable. */
@get:Composable
val StarAmber: Color
    get() = if (MaterialTheme.colorScheme.surface.luminance() > 0.5f) Color(0xFF9A6700) else Color(0xFFFFB300)

val SkyBlueAccent = Color(0xFF0288D1)
/** Muted text/icon color that adapts to the active (user-selectable) theme. */
@get:Composable
val TextMuted: Color
    get() = MaterialTheme.colorScheme.onSurfaceVariant
val EcoRed = Color(0xFFD32F2F)
val LevelBronze = Color(0xFFCD7F32)
val LevelSilver = Color(0xFFC0C0C0)
val LevelGold = Color(0xFFFFD700)

private val LightColorScheme = lightColorScheme(
    primary = Spruce,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFCDE8D8),
    onPrimaryContainer = Color(0xFF0A3622),
    secondary = Color(0xFF2D6A4F),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDCEBE1),
    onSecondaryContainer = Color(0xFF123F2B),
    tertiary = Color(0xFF1F5F85),
    tertiaryContainer = Color(0xFFD3E6F3),
    onTertiaryContainer = Color(0xFF0B3149),
    background = Color(0xFFF6F4EF),
    onBackground = Color(0xFF191C19),
    surface = Color.White,
    onSurface = Color(0xFF191C19),
    surfaceVariant = Color(0xFFECE9E1),
    onSurfaceVariant = Color(0xFF474D45),
    // Without the container roles M3 falls back to its purple-tinted defaults.
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFBFAF6),
    surfaceContainer = Color(0xFFF4F2EC),
    surfaceContainerHigh = Color(0xFFEFECE5),
    surfaceContainerHighest = Color(0xFFE9E6DE),
    outline = Color(0xFF767C72),
    outlineVariant = Color(0xFFDDD9CF)
)

private val DarkColorScheme = darkColorScheme(
    primary = SpruceLight,
    onPrimary = Color(0xFF00301C),
    primaryContainer = Spruce,
    onPrimaryContainer = Color(0xFFD5F0E0),
    secondary = Color(0xFFA9CBB7),
    onSecondary = Color(0xFF13271C),
    secondaryContainer = Color(0xFF28402F),
    onSecondaryContainer = Color(0xFFD5F0E0),
    tertiary = Color(0xFF9CCBE8),
    tertiaryContainer = Color(0xFF1B3F57),
    onTertiaryContainer = Color(0xFFD3E6F3),
    background = Color(0xFF101311),
    onBackground = Color(0xFFE6E5DF),
    surface = Color(0xFF191D1A),
    onSurface = Color(0xFFE6E5DF),
    surfaceVariant = Color(0xFF282D29),
    onSurfaceVariant = Color(0xFFC4C9C0),
    surfaceContainerLowest = Color(0xFF0C0F0D),
    surfaceContainerLow = Color(0xFF161A17),
    surfaceContainer = Color(0xFF1D211E),
    surfaceContainerHigh = Color(0xFF252A26),
    surfaceContainerHighest = Color(0xFF2E332F),
    outline = Color(0xFF8E948A),
    outlineVariant = Color(0xFF3B413C)
)

val QazaqTourTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
)

@Composable
fun QazaqTourTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = QazaqTourTypography,
        content = content
    )
}
