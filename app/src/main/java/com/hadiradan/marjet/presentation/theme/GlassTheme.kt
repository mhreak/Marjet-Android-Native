package com.hadiradan.marjet.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GlassColorScheme = lightColorScheme(
    primary = Color(0xFF6200EE),
    onPrimary = Color.White,
    primaryContainer = Color(0x33FFFFFF),
    onPrimaryContainer = Color(0xFF1A1A1A),
    secondary = Color(0xFF03DAC6),
    onSecondary = Color.Black,
    background = Color(0x1AFFFFFF),
    onBackground = Color(0xFF1A1A1A),
    surface = Color(0x26FFFFFF),
    onSurface = Color(0xFF1A1A1A),
    surfaceVariant = Color(0x33FFFFFF),
    onSurfaceVariant = Color(0xFF666666)
)

@Composable
fun GlassDatePickerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GlassColorScheme,
        content = content
    )
}