package com.hadiradan.marjet.domain.model.product

data class Product(
    val id: Int,
    val name: String,
    val sku: String,
    val price: Long,
    val inventory: Double,
    val measurementUnit: String,
    val imageUrl: String?,
    val productType: Int = 1  //  اگه 2 بود زیرمجموعه داره

)
