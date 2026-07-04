package com.hadiradan.marjet.domain.usecase.person

import androidx.paging.PagingData
import com.hadiradan.marjet.domain.model.person.Person
import com.hadiradan.marjet.domain.repository.PersonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchPersonUseCase @Inject constructor(
    private val repository: PersonRepository
) {
    operator fun invoke(query: String): Flow<PagingData<Person>> {
        return repository.searchPersons(query)
    }
}