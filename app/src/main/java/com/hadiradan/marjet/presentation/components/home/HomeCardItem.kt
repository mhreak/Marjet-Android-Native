package com.hadiradan.marjet.presentation.components.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hadiradan.marjet.domain.model.home.HomeItem
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.theme.Cyan
import com.hadiradan.marjet.presentation.theme.AppTheme.colors



@Composable
fun HomeCardItem(
    item: HomeItem,
    showDashedBorder: Boolean = false,
    modifier: Modifier = Modifier   // ← اضافه شد
) {
    val borderModifier = if (showDashedBorder) {
        Modifier.drawBehind {
            drawRoundRect(
                color = Color.Gray,
                style = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                ),
                cornerRadius = CornerRadius(8.dp.toPx())
            )
        }
    } else Modifier

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(8.dp)
            .then(borderModifier)

            .clickable(
                onClick = { "onClick" },
                interactionSource = remember { MutableInteractionSource() },
                indication = null // حذف ripple effect
            ),
        shape = RoundedCornerShape(40.dp),
        colors = CardDefaults.cardColors(
            containerColor = Cyan,
            contentColor = colors.onSurface
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.imagedsc,
                tint = colors.surface,
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = item.name,
                style = MaterialTheme.typography.titleLarge,
                color = colors.surface,
                fontSize = 16.sp
            )
        }

    }

}


@Preview(showBackground = true)
@Composable
fun HomeCardItemPreview() {
    RtlPreview {
        HomeCardItem(
            item = HomeItem(
                id = 1,
                icon = Icons.Filled.ShoppingCart,
                name = "درخواست تامین",
                imagedsc = ""
            )
        )
    }
}
