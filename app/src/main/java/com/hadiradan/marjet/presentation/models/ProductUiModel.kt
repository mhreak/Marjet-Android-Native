package com.hadiradan.marjet.presentation.models

data class ProductUiModel(
    val id: Int,
    val name: String,
    val sku: String,
    val price: Long,
    val inventory: InventoryUiModel,
//    val inventory: Double,
    val imageUrl: String?,
    val productType: Int = 1,
    val description: String? = null

)
