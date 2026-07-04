package com.hadiradan.marjet.presentation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

fun Color.contrastContentColor(): Color {
    // اگر رنگ پس‌زمینه روشن است (l > 0.5)، متن باید مشکی باشد، وگرنه سفید
    return if (this.luminance() > 0.5f) Color.Black else Color.White
}