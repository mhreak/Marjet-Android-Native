package com.hadiradan.marjet.domain.model.product

data class ProductDetail(
    val productId: Int,
    val productName: String,
    val sku: String,
    val price: Long,
    val measurementUnitName: String,
    val inventory: Double
)