package com.hadiradan.marjet.domain.model.invoice

data class Invoice(
    val id: Int,
    val personName: String,
    val shmasidate: String,
    val totalAmount: Long,
    val personMobile: String,
    val invoiceStateStr: String,
    val items: List<InvoiceItem>,

)
