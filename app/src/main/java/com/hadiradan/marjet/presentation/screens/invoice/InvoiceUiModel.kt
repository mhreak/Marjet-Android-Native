package com.hadiradan.marjet.presentation.screens.invoice

data class InvoiceUiModel(
    val id: Int,
    val buyer: String,
    val seller: String,
    val date: String,
    val totalAmount: String,
    val description: String?,
    val invoiceStateStr: String,
    val personMobile: String
)
