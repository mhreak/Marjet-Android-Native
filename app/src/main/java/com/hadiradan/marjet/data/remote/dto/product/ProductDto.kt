package com.hadiradan.marjet.data.remote.dto.product

import com.google.gson.annotations.SerializedName

data class ProductSearchResponseDto(
    val Items: List<ProductDto>,
    val Page: Int,
    val PageSize: Int,
    val TotalCount: Int,
    val TotalPages: Int
)

data class ProductDto(
    @SerializedName("ProductId") val ProductId: Int,
    @SerializedName("ProductName") val Name: String,
    @SerializedName("SKU") val SKU: String,
    @SerializedName("Price") val Price: Long?,
    @SerializedName("Inventory") val Inventory: Double,
    @SerializedName("ImageFileName") val ImageFileName: String?,
    @SerializedName("ProductType") val ProductType: Int?,
    @SerializedName("ProductMeasurementUnitName") val MeasurementUnit: String
)
data class ProductDetailResponseDto(
    @SerializedName("Product") val product: ProductDto,
    @SerializedName("MeasurementUnit") val measurementUnit: MeasurementUnitDto?,
    @SerializedName("Inventory") val inventory: Double?
)

data class MeasurementUnitDto(
    @SerializedName("MeasurementUnitName") val measurementUnitName: String?
)
