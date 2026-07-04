package com.hadiradan.marjet.data.remote.dto.invoice

data class InvoiceItemDto(
    val InvoiceItemId: Int,
    val ProductId: Int,
    val ProductQuantity: Double,
    val PerUnitPrice: Long,
    val Description: String
)
