package com.hadiradan.marjet.data.repository

import com.hadiradan.marjet.data.remote.api.ProductApiService
import com.hadiradan.marjet.data.remote.api.ProductVariationApiService
import com.hadiradan.marjet.data.remote.mapper.product.toDomain
import com.hadiradan.marjet.domain.model.product.Product
import com.hadiradan.marjet.domain.model.product.ProductDetail
import com.hadiradan.marjet.domain.model.product.ProductVariation
import com.hadiradan.marjet.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApiService,
    private val variationApi: ProductVariationApiService
) : ProductRepository {

    override suspend fun searchProducts(query: String, page: Int): List<Product> =
        api.searchProducts(query, page).Items.map { it.toDomain() }

    override suspend fun getProductVariations(productId: Int): List<ProductVariation> =
        variationApi.searchProductVariations(productId).items.map { it.toDomain() }

    override suspend fun getProductDetail(id: Int): ProductDetail {
        val response = api.getProductDetail(id)
        return ProductDetail(
            productId = response.product.ProductId,
            productName = response.product.Name,
            sku = response.product.SKU,
            price = response.product.Price ?: 0L,
            measurementUnitName = response.measurementUnit?.measurementUnitName
                ?: response.product.MeasurementUnit,
            inventory = response.inventory ?: response.product.Inventory
        )
    }
}