package com.hadiradan.marjet.domain.model.invoice

data class InvoiceItem(
    val id: Int,
    val productId: Int,
    val quantity: Double,
    val price: Long,
    val description: String
)
