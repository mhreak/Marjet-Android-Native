package com.hadiradan.marjet.data.repository


import com.hadiradan.marjet.data.local.HomeOrderDataStore
import com.hadiradan.marjet.domain.repository.HomeOrderRepository
import javax.inject.Inject

class HomeOrderRepositoryImpl @Inject constructor(
    private val dataStore: HomeOrderDataStore
) : HomeOrderRepository {

    override suspend fun getOrder(): Result<List<Int>> =
        runCatching { dataStore.getOrder() }

    override suspend fun saveOrder(orderedIds: List<Int>): Result<Unit> =
        runCatching { dataStore.saveOrder(orderedIds) }
}