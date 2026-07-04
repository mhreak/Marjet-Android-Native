package com.hadiradan.marjet.domain.usecase.products

import com.hadiradan.marjet.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductVariationsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(productId: Int) =
        repository.getProductVariations(productId)
}