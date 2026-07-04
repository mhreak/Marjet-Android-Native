package com.hadiradan.marjet.presentation.components.person

import LocalStrings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.hadiradan.marjet.domain.model.person.Person
import com.hadiradan.marjet.presentation.components.common.AppBottomSheet
import com.hadiradan.marjet.presentation.screens.person_search.PersonSearchViewModel
import com.hadiradan.marjet.presentation.screens.person_search.PersonSelectorContent


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonSelectorBottomSheet(
    title: String? = null,
    onDismiss: () -> Unit,
    onPersonSelected: (Person) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PersonSearchViewModel = hiltViewModel(),
) {
    val strings = LocalStrings.current
    val state by viewModel.state.collectAsState()
    val persons = state.persons.collectAsLazyPagingItems()

    AppBottomSheet(
        title = title ?: strings.selectPerson,
        onDismiss = onDismiss,
        modifier = modifier,
    ) {
        PersonSelectorContent(
            searchQuery = state.searchQuery,
            hasSearched = state.hasSearched,
            persons = persons,
            onQueryChanged = viewModel::onSearchQueryChange,
            onSearchClick = viewModel::onSearchClick,
            onClearClick = viewModel::onClearSearch,
            onPersonSelected = { person ->
                onPersonSelected(person)
                onDismiss()
            }
        )
    }
}
