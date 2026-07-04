package com.hadiradan.marjet.presentation.screens.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Store
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hadiradan.marjet.domain.model.home.HomeItem
import com.hadiradan.marjet.domain.usecase.home.GetHomeOrderUseCase
import com.hadiradan.marjet.domain.usecase.home.SaveHomeOrderUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeItemViewModel @Inject constructor(
    private val getHomeOrderUseCase: GetHomeOrderUseCase,
    private val saveHomeOrderUseCase: SaveHomeOrderUseCase
) : ViewModel() {
    // State قابل مشاهده برای Compose
    private val _homeItems = mutableStateOf<List<HomeItem>>(emptyList())
    val homeItems: State<List<HomeItem>> = _homeItems

    private val _isSaved = mutableStateOf(false)
    val isSaved: State<Boolean> = _isSaved


    private val baseItems = listOf(
        HomeItem(1, "فاکتورها", Icons.Filled.Description, ""),
        HomeItem(2, "صدور فاکتور جدید", Icons.Filled.Receipt, ""),
        HomeItem(3, "شوروم", Icons.Filled.Dashboard, ""),
        HomeItem(4, "راس گیری چک", Icons.Filled.AccountBalance, ""),
        HomeItem(5, "ماشین حساب", Icons.Filled.Calculate, ""),
        HomeItem(6, "درخواست تامین", Icons.Filled.ShoppingCart, ""),
        HomeItem(7, "فرم ها", Icons.Filled.EditNote, ""),
        HomeItem(8, "بازاریابی میدانی", Icons.Filled.Store, "")
    )
       init {
           loadOrder()
       }

      private fun loadOrder() {
           viewModelScope.launch {
               getHomeOrderUseCase()
                   .onSuccess { savedIds ->
                       _homeItems.value = if (savedIds.isEmpty()) {
                           baseItems
                       } else {
                           savedIds.mapNotNull { id -> baseItems.find { it.id == id } }
                       }
                   }
                   .onFailure {
                       _homeItems.value = baseItems
                   }
           }
       }

       fun reorderItems(newList: List<HomeItem>) {
           _homeItems.value = newList
           _isSaved.value = false
       }

       fun confirmOrder() {
           viewModelScope.launch {
               saveHomeOrderUseCase(_homeItems.value.map { it.id })
                   .onSuccess { _isSaved.value = true }
           }
       }
}