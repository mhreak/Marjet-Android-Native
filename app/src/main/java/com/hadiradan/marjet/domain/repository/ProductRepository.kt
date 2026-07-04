package com.hadiradan.marjet.domain.repository

import com.hadiradan.marjet.domain.model.product.Product
import com.hadiradan.marjet.domain.model.product.ProductDetail
import com.hadiradan.marjet.domain.model.product.ProductVariation

interface ProductRepository {
    suspend fun searchProducts(query: String, page: Int): List<Product>
    suspend fun getProductVariations(productId: Int): List<ProductVariation>
    suspend fun getProductDetail(id: Int): ProductDetail
}
