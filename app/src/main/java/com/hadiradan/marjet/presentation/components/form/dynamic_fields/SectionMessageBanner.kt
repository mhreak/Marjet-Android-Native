package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.form.SectionMessage
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun SectionMessageBanner(message: SectionMessage) {
    val (backgroundColor, iconColor, icon) = when (message.type) {
        1 -> Triple(  // هشدار
            colors.errorContainer.copy(alpha = 0.6f),
            colors.onErrorContainer,
            Icons.Default.Warning
        )
        2 -> Triple(  // اطلاعات
            colors.primaryContainer.copy(alpha = 0.6f),
            colors.onSecondaryContainer,
            Icons.Default.Info
        )
        else -> Triple(
            colors.primaryContainer.copy(alpha = 0.6f),
            colors.onSecondaryContainer,
            Icons.Default.Info
        )
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = message.message,
            style = MaterialTheme.typography.labelSmall,
            color = iconColor
        )
    }
}
