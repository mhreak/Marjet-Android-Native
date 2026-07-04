package com.hadiradan.marjet.domain.model.home

import androidx.compose.ui.graphics.vector.ImageVector

data class HomeItem(
    val id: Int,
    val name: String,
    val icon: ImageVector,
    val imagedsc: String
)
