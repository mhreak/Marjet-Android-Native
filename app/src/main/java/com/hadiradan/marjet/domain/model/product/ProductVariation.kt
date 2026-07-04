package com.hadiradan.marjet.domain.model.product

data class ProductVariation(
    val id: Int,
    val name: String,
    val sku: String,
    val price: Long,
    val inventory: Double,
    val productId: Int,
    val measurementUnit: String
)