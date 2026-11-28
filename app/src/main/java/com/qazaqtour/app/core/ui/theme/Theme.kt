package com.qazaqtour.app.core.ui.theme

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

val MountainGreenPrimary = Color(0xFF1B5E20)
val MountainGreenSecondary = Color(0xFF2E7D32)
val MountainGreenTertiary = Color(0xFF4CAF50)
val SkyBlueAccent = Color(0xFF0288D1)
val WarmSand = Color(0xFFF9F7F1)
val SurfaceCard = Color(0xFFFFFFFF)
val TextDark = Color(0xFF1C1B1F)
/** Muted text/icon color that adapts to the active (user-selectable) theme. */
@get:Composable
val TextMuted: Color
    get() = MaterialTheme.colorScheme.onSurfaceVariant
val EcoRed = Color(0xFFD32F2F)
val LevelBronze = Color(0xFFCD7F32)
val LevelSilver = Color(0xFFC0C0C0)
val LevelGold = Color(0xFFFFD700)

private val LightColorScheme = lightColorScheme(
    primary = MountainGreenPrimary,
    secondary = MountainGreenSecondary,
    tertiary = SkyBlueAccent,
    background = WarmSand,
    surface = SurfaceCard,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextDark,
    onSurface = TextDark,
    // Without these, M3 falls back to its default purple palette for containers.
    primaryContainer = Color(0xFFC8E6C9),
    onPrimaryContainer = Color(0xFF0B3D0F),
    secondaryContainer = Color(0xFFDDEBDD),
    onSecondaryContainer = MountainGreenPrimary,
    surfaceVariant = Color(0xFFEEF2EC),
    onSurfaceVariant = Color(0xFF5A6159),
    outline = Color(0xFF8A9388),
    outlineVariant = Color(0xFFE8ECE8)
)

private val DarkColorScheme = darkColorScheme(
    primary = MountainGreenTertiary,
    secondary = MountainGreenSecondary,
    tertiary = SkyBlueAccent,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color(0xFFE0E0E0),
    onSurface = Color(0xFFE0E0E0),
    primaryContainer = MountainGreenPrimary,
    onPrimaryContainer = Color(0xFFC8E6C9),
    secondaryContainer = Color(0xFF2A3B2B),
    onSecondaryContainer = Color(0xFFC8E6C9),
    surfaceVariant = Color(0xFF2A2F2A),
    onSurfaceVariant = Color(0xFFBFC8BD),
    outline = Color(0xFF8A9388),
    outlineVariant = Color(0xFF3A403A)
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
