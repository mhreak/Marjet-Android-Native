package com.hadiradan.marjet.domain.usecase.home

import com.hadiradan.marjet.domain.repository.HomeOrderRepository
import javax.inject.Inject

class SaveHomeOrderUseCase @Inject constructor(private val repository: HomeOrderRepository) {
    suspend operator fun invoke(orderedIds: List<Int>): Result<Unit> =
        repository.saveOrder(orderedIds)
}