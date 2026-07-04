package com.hadiradan.marjet.domain.repository

interface HomeOrderRepository {
    suspend fun getOrder(): Result<List<Int>>
    suspend fun saveOrder(orderedIds: List<Int>): Result<Unit>
}