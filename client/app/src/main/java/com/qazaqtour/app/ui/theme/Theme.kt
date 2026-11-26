package com.qazaqtour.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Forest,
    onPrimary = Color.White,
    primaryContainer = ForestLight,
    onPrimaryContainer = ForestDark,
    secondary = Terracotta,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF6E3D5),
    onSecondaryContainer = Color(0xFF5A2E16),
    background = Sand,
    onBackground = TextPrimary,
    surface = Color.White,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFEFE9DC),
    onSurfaceVariant = TextSecondary,
    outline = OutlineWarm,
)

@Composable
fun QazaqTourTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content,
    )
}
