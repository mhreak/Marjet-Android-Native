package com.hadiradan.marjet.presentation.mappers

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Drafts
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.hadiradan.marjet.domain.model.invoice.StatusType
import com.hadiradan.marjet.presentation.contrastContentColor
import com.hadiradan.marjet.presentation.models.StatusStyle

/*
fun statusStyleOf(type: StatusType): StatusStyle {
    val containerColor = when (type) {
        StatusType.ALL -> Color(0xFFefe348)
        StatusType.RETURNED -> Color(0xFFFFB347)
        StatusType.INVOICED -> Color(0xFF48C774)
        StatusType.PRE_INVOICE -> Color(0xFF2757ED)
        StatusType.FINANCIAL_FOLLOW_UP -> Color(0xFF4A92A9)
        StatusType.CANCELLED -> Color(0xFFE74C3C)
        StatusType.DRAFT -> Color(0xFFD4D4D4)
    }

    val icon = when (type) {
        StatusType.ALL -> Icons.AutoMirrored.Filled.ListAlt
        StatusType.RETURNED -> Icons.AutoMirrored.Filled.Undo
        StatusType.INVOICED -> Icons.AutoMirrored.Filled.ReceiptLong
        StatusType.PRE_INVOICE -> Icons.Filled.Description
        StatusType.FINANCIAL_FOLLOW_UP -> Icons.Filled.Payments
        StatusType.CANCELLED -> Icons.Filled.Cancel
        StatusType.DRAFT -> Icons.Filled.Drafts
    }

    return StatusStyle(
        containerColor = containerColor,
        contentColor = containerColor.copy(alpha = 1f), // رنگ اصلی برای متن
        icon = icon
    )
}
*/
