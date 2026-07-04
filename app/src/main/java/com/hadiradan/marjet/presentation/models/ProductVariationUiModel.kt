package com.hadiradan.marjet.presentation.models

data class ProductVariationUiModel(
    val id: Int,
    val name: String,
    val sku: String,
    val price: Long,
    val inventory: InventoryUiModel,
//    val measurementUnit: InventoryUiModel
)