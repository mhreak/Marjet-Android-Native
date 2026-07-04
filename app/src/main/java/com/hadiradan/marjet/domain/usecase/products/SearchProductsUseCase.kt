package com.hadiradan.marjet.domain.usecase.products

import com.hadiradan.marjet.domain.repository.ProductRepository
import javax.inject.Inject

class SearchProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(query: String, page: Int = 1) = repository.searchProducts(query,page)
}