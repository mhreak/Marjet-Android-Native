package com.hadiradan.marjet.domain.repository


import androidx.paging.PagingData
import com.hadiradan.marjet.domain.model.person.Person
import kotlinx.coroutines.flow.Flow

interface PersonRepository {
    fun searchPersons(query: String): Flow<PagingData<Person>>
}