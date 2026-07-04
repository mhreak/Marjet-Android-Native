package com.hadiradan.marjet.data.remote.api

import com.hadiradan.marjet.data.remote.dto.product.ProductDetailResponseDto
import com.hadiradan.marjet.data.remote.dto.product.ProductSearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApiService {
    @GET("api/MobileApp/Product/SearchBySKUOrName")
    suspend fun searchProducts(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20
    ): ProductSearchResponseDto

    @GET("api/MobileApp/Product/Get")
    suspend fun getProductDetail(@Query("id") id: Int): ProductDetailResponseDto

}
