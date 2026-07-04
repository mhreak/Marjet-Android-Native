package com.hadiradan.marjet.presentation.screens.person_search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.hadiradan.marjet.domain.model.person.Person
import com.hadiradan.marjet.domain.usecase.person.SearchPersonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PersonSearchViewModel @Inject constructor(
    private val searchPersonUseCase: SearchPersonUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PersonSearchState())
    val state = _state.asStateFlow()


    // فقط متن
    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
    }

    // فقط وقتی دکمه سرچ زده شد
    fun onSearchClick() {
        val query = _state.value.searchQuery.trim()
        if (query.isNotEmpty()) {
            _state.update { it.copy(hasSearched = true) } // فعال کردن وضعیت جستجو
            searchPersons(query)
        }
    }
    fun onClearSearch() {
        _state.update { it.copy(searchQuery = "") }
    }

    private fun searchPersons(query: String) {
        viewModelScope.launch {
            val persons = searchPersonUseCase(query).cachedIn(viewModelScope)
            _state.update { it.copy(persons = persons) }
        }
    }

    fun onPersonSelected(person: Person) {
        _state.update { it.copy(selectedPerson = person) }
    }

    fun clearSelection() {
        _state.update { it.copy(selectedPerson = null) }
    }
}