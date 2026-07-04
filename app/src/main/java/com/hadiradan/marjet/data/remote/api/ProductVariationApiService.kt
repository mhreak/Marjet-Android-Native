package com.hadiradan.marjet.data.remote.api

import com.hadiradan.marjet.data.remote.dto.product.ProductVariationSearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductVariationApiService {
    @GET("/api/MobileApp/ProductVariation/GetAllByProductId")
    suspend fun searchProductVariations(
        @Query("productId") productId: Int,
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20
    ): ProductVariationSearchResponseDto
}