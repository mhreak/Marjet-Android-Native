package com.hadiradan.marjet.presentation.screens.product_search

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hadiradan.marjet.domain.usecase.products.GetProductVariationsUseCase
import com.hadiradan.marjet.domain.usecase.products.SearchProductsUseCase
import com.hadiradan.marjet.presentation.mappers.toUiModel
import com.hadiradan.marjet.presentation.models.ProductUiModel
import com.hadiradan.marjet.presentation.models.ProductVariationUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductSearchViewModel @Inject constructor(
    private val searchProducts: SearchProductsUseCase,
    private val getProductVariations: GetProductVariationsUseCase  // ← اضافه
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    private val _products = MutableStateFlow<List<ProductUiModel>>(emptyList())
    val products: StateFlow<List<ProductUiModel>> = _products

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // ── وضعیت variations ──
    private val _variations = MutableStateFlow<Map<Int, List<ProductVariationUiModel>>>(emptyMap())
    val variations: StateFlow<Map<Int, List<ProductVariationUiModel>>> = _variations

    private val _loadingVariations = MutableStateFlow<Set<Int>>(emptySet())
    val loadingVariations: StateFlow<Set<Int>> = _loadingVariations

    private val _expandedProducts = MutableStateFlow<Set<Int>>(emptySet())
    val expandedProducts: StateFlow<Set<Int>> = _expandedProducts

    var error by mutableStateOf<String?>(null)

    fun onQueryChange(value: String) {
        _query.value = value
    }

    fun onSearchClick() {
        if (_query.value.length >= 2) search()
    }

    fun onClearSearch() {
        _query.value = ""
        _products.value = emptyList()
        _variations.value = emptyMap()
        _expandedProducts.value = emptySet()
    }

    private fun search() {
        viewModelScope.launch {
            _isLoading.value = true
            error = null
            try {
                _products.value = searchProducts(_query.value).map { it.toUiModel() }
            } catch (e: Exception) {
                error = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleProductExpand(productId: Int) {
        android.util.Log.d("VARIATION", "toggleProductExpand: $productId")
        val expanded = _expandedProducts.value
        if (productId in expanded) {
            _expandedProducts.value = expanded - productId
        } else {
            _expandedProducts.value = expanded + productId
            android.util.Log.d("VARIATION", "expandedProducts: ${_expandedProducts.value}")
            if (!_variations.value.containsKey(productId)) {
                loadVariations(productId)
            }
        }
    }

    private fun loadVariations(productId: Int) {
        viewModelScope.launch {
            android.util.Log.d("VARIATION", "loadVariations called for: $productId")
            _loadingVariations.value = _loadingVariations.value + productId
            try {
                val result = getProductVariations(productId).map { it.toUiModel() }
                android.util.Log.d("VARIATION", "variations loaded: ${result.size}")
                _variations.value = _variations.value + (productId to result)
            } catch (e: Exception) {
                android.util.Log.e("VARIATION", "error: ${e.message}")
                error = e.message
            } finally {
                _loadingVariations.value = _loadingVariations.value - productId
            }
        }
    }
}