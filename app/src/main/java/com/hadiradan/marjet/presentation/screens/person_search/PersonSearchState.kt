package com.hadiradan.marjet.presentation.screens.person_search

import androidx.paging.PagingData
import com.hadiradan.marjet.domain.model.person.Person
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

data class PersonSearchState(
    val searchQuery: String = "",
    val persons: Flow<PagingData<Person>> = emptyFlow(),
    val selectedPerson: Person? = null,
    val hasSearched: Boolean = false
)