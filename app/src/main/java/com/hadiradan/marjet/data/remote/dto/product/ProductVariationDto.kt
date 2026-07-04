package com.hadiradan.marjet.data.remote.dto.product

import com.google.gson.annotations.SerializedName

data class ProductVariationSearchResponseDto(
    @SerializedName("Items") val items: List<ProductVariationDto>,
    @SerializedName("Page") val page: Int,
    @SerializedName("PageSize") val pageSize: Int,
    @SerializedName("TotalCount") val totalCount: Int,
    @SerializedName("TotalPages") val totalPages: Int
)

data class ProductVariationDto(
    @SerializedName("ProductVariationId") val productVariationId: Int,
    @SerializedName("ProductVariationName") val productVariationName: String,
    @SerializedName("SKU") val sku: String,
    @SerializedName("ProductId") val productId: Int,
    @SerializedName("ProductMeasurementUnitName") val measurementUnit: String,
    @SerializedName("Price") val price: Long,
    @SerializedName("Inventory") val inventory: Double
)