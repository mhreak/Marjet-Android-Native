package com.hadiradan.marjet.presentation.components.product

import LocalStrings
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.presentation.screens.product_search.ProductSearchViewModel
import androidx.compose.foundation.lazy.items
import com.hadiradan.marjet.presentation.components.common.AppBottomSheet
import com.hadiradan.marjet.presentation.components.common.SearchBar



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductSearchBottomSheet(
    onProductSelected: (id: Int, name: String) -> Unit,
    onDismiss: () -> Unit,
    viewModel: ProductSearchViewModel = hiltViewModel()
) {
    val strings = LocalStrings.current
    val query by viewModel.query.collectAsState()
    val products by viewModel.products.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val variations by viewModel.variations.collectAsState()
    val loadingVariations by viewModel.loadingVariations.collectAsState()
    val expandedProducts by viewModel.expandedProducts.collectAsState()

    AppBottomSheet(title = strings.selectProduct, onDismiss = onDismiss) {
        SearchBar(
            placeholderTxt = strings.nameOrProductCode,
            query = query,
            onQueryChanged = viewModel::onQueryChange,
            onSearchClick = viewModel::onSearchClick,
            onFilterClick = null,
            onClearClick = viewModel::onClearSearch
        )
        Spacer(Modifier.height(8.dp))
        if (isLoading) LinearProgressIndicator(modifier = Modifier.fillMaxWidth())

        LazyColumn {
            items(products) { product ->
                android.util.Log.d("PRODUCT_TYPE", "id=${product.id}, type=${product.productType}")
                ProductItem(
                    product = product,
                    isExpanded = product.id in expandedProducts,
                    isLoadingVariations = product.id in loadingVariations,
                    variations = variations[product.id] ?: emptyList(),
                    onClick = {
                        if (product.productType == 2) {
                            // toggle expand برای محصولات با variation
                            viewModel.toggleProductExpand(product.id)
                        } else {
                            onProductSelected(product.id, product.name)
                            onDismiss()
                        }
                    },
                    onVariationSelected = { id, name ->
                        onProductSelected(id, name)
                        onDismiss()
                    }
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
