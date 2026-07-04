package com.hadiradan.marjet.presentation.screens.new_invoice

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hadiradan.marjet.domain.model.product.ProductDetail
import com.hadiradan.marjet.domain.usecase.products.GetProductDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AddProductUiState {
    object Idle : AddProductUiState()
    object Loading : AddProductUiState()
    data class Success(val product: ProductDetail) : AddProductUiState()
    data class Error(val message: String) : AddProductUiState()
}

@HiltViewModel
class AddProductViewModel @Inject constructor(
    private val getProductDetailUseCase: GetProductDetailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<AddProductUiState>(AddProductUiState.Idle)
    val uiState: StateFlow<AddProductUiState> = _uiState.asStateFlow()

    var quantity by androidx.compose.runtime.mutableStateOf("")
    var description by androidx.compose.runtime.mutableStateOf("")
    var supplyFromFactory by androidx.compose.runtime.mutableStateOf(false)
    var manualCalculation by androidx.compose.runtime.mutableStateOf(false)

    fun loadProduct(id: Int) {
        viewModelScope.launch {
            _uiState.value = AddProductUiState.Loading
            getProductDetailUseCase(id)
                .onSuccess { _uiState.value = AddProductUiState.Success(it) }
                .onFailure { _uiState.value = AddProductUiState.Error(it.message ?: "خطا در دریافت اطلاعات") }
        }
    }

    fun reset() {
        _uiState.value = AddProductUiState.Idle
        quantity = ""
        description = ""
        supplyFromFactory = false
        manualCalculation = false
    }
}