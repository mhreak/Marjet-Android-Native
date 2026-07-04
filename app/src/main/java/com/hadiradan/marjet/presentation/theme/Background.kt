package com.hadiradan.marjet.presentation.theme

import androidx.compose.ui.graphics.Brush
import com.hadiradan.marjet.presentation.theme.BackgroundEnd
import com.hadiradan.marjet.presentation.theme.BackgroundStart

val AppBackgroundBrush = Brush.verticalGradient(
    colors = listOf(
        BackgroundStart,
        BackgroundEnd
    )
)
