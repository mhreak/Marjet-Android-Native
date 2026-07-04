package com.hadiradan.marjet.presentation.screens.new_invoice

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NewInvoiceViewModel : ViewModel() {

    private val _showScanner = MutableStateFlow(false)
    val showScanner = _showScanner.asStateFlow()

    fun onQrClicked() {
        _showScanner.value = true
    }

    fun onScannerClosed() {
        _showScanner.value = false
    }

    fun onQrScanned(code: String) {
        // پردازش کد
        _showScanner.value = false
    }
}