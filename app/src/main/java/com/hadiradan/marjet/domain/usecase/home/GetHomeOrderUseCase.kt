package com.hadiradan.marjet.domain.usecase.home

import com.hadiradan.marjet.domain.repository.HomeOrderRepository
import javax.inject.Inject

class GetHomeOrderUseCase @Inject constructor(private val repository: HomeOrderRepository) {
    suspend operator fun invoke(): Result<List<Int>> =
        repository.getOrder()
}