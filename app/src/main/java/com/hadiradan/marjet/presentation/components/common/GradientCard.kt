package com.hadiradan.marjet.presentation.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.presentation.theme.AppTheme
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun GradientCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(12.dp),
    gradientColors: List<Color> = listOf(
        colors.surfaceVariant,
        colors.surface
    ),
    onClick: (() -> Unit)? = null,
    defaultcolors: CardColors = CardDefaults.cardColors(
        containerColor = Color.Transparent
    ),
    content: @Composable () -> Unit
) {
    val brush = Brush.linearGradient(
        colors = gradientColors,
        start = Offset(0f, 0f),
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    if (onClick != null) {
        Card(
            modifier = modifier,
            shape = shape,
            colors = defaultcolors,
            onClick = onClick
        ) {
            Box(
                modifier = Modifier
                    .background(brush = brush)
            ) {
                content()
            }
        }
    } else {
        Card(
            modifier = modifier,
            shape = shape,
            colors = defaultcolors
        ) {
            Box(
                modifier = Modifier
                    .background(brush = brush)
            ) {
                content()
            }
        }
    }
}
