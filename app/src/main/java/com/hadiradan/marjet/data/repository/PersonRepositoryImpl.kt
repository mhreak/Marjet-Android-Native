package com.hadiradan.marjet.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.hadiradan.marjet.data.remote.api.PersonApi
import com.hadiradan.marjet.data.remote.paging.PersonSearchPagingSource
import com.hadiradan.marjet.domain.model.person.Person
import com.hadiradan.marjet.domain.repository.PersonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PersonRepositoryImpl @Inject constructor(
    private val api: PersonApi
) : PersonRepository {

    override fun searchPersons(query: String): Flow<PagingData<Person>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                PersonSearchPagingSource(api, query)
            }
        ).flow
    }
}
