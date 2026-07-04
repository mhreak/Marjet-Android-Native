package com.hadiradan.marjet.presentation.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.hadiradan.marjet.presentation.theme.AppBackgroundBrush
import com.hadiradan.marjet.presentation.theme.SecondaryBackGround

@Composable
fun AppBackground(
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
//            .background(AppBackgroundBrush)
            .background(SecondaryBackGround)
    ) {
        content()
    }
}
