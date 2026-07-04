package com.hadiradan.marjet.presentation.screens.person_search

import LocalStrings
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.hadiradan.marjet.domain.model.person.Person
import com.hadiradan.marjet.presentation.components.common.EmptyItem
import com.hadiradan.marjet.presentation.components.common.ErrorItem
import com.hadiradan.marjet.presentation.components.common.LoadingItem
import com.hadiradan.marjet.presentation.components.person.PersonItem
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.common.SearchBar

@Composable
fun PersonSelectorContent(
    searchQuery: String,
    hasSearched: Boolean,
    persons: LazyPagingItems<Person>,
    onQueryChanged: (String) -> Unit,
    onSearchClick: () -> Unit,
    onClearClick: () -> Unit,
    onPersonSelected: (Person) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        SearchBar(
            placeholderTxt = strings.nameOrNumber,
            query = searchQuery,
            onQueryChanged = onQueryChanged,
            onSearchClick = onSearchClick,
            onFilterClick = null,
            onClearClick = onClearClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        PersonResultList(
            persons = persons,
            hasSearched = hasSearched,
            searchQuery = searchQuery,
            onPersonSelected = onPersonSelected,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
    }
}

@Composable
fun PersonResultList(
    persons: LazyPagingItems<Person>,
    hasSearched: Boolean,
    searchQuery: String,
    onPersonSelected: (Person) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    LazyColumn(modifier = modifier) {
        items(
            count = persons.itemCount,
            key = { index -> persons[index]?.personId ?: index }
        ) { index ->
            val person = persons[index]
            if (person != null) {
                PersonItem(
                    personFullName = person.fullName,
                    personGroups = person.personGroups,
                    personMobile = person.mobile ?: "-",
                    onClick = {
                        onPersonSelected(person)
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        when {
            hasSearched && persons.loadState.refresh is LoadState.Loading -> {
                item {
                    LoadingItem()
                }
            }

            persons.loadState.append is LoadState.Loading -> {
                item {
                    LoadingItem()
                }
            }

            persons.loadState.refresh is LoadState.Error -> {
                val error = persons.loadState.refresh as LoadState.Error
                item {
                    ErrorItem(
                        message = error.error.message ?: strings.errorLoadingData
                    )
                }
            }

            hasSearched && persons.itemCount == 0 && searchQuery.isNotBlank() -> {
                item {
                    EmptyItem(
                        message = strings.emptyList
                    )
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
private fun PersonResultListPreview() {
    RtlPreview {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "جستجوی اشخاص",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            SearchBar(
                placeholderTxt = "نام یا شماره موبایل",
                query = "",
                onQueryChanged = {},
                onSearchClick = {},
                onFilterClick = null,
                onClearClick = {}
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(5) { index ->
                    PersonItem(
                        personFullName = "علی احمدی $index",
                        personGroups = "گروه تست، مشتریان ویژه",
                        personMobile = "09121234567",
                        onClick = {}
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}
