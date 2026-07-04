package com.hadiradan.marjet.domain.model.invoice

data class InvoiceFilterState(
    val query: String = "",
    val statusId: Int? = null,
    val fromDate: String = "",
    val toDate: String = "",
    val personId: String? = null
)