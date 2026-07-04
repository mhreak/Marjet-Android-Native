package com.hadiradan.marjet.domain.usecase.products

import com.hadiradan.marjet.domain.model.product.ProductDetail
import com.hadiradan.marjet.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductDetailUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int): Result<ProductDetail> {
        return try {
            Result.success(repository.getProductDetail(id))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}