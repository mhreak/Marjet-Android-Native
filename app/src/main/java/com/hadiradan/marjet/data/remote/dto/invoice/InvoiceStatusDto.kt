package com.hadiradan.marjet.data.remote.dto.invoice

data class InvoiceStatusDto(
    val State: Int,
    val StateName: String,
    val InvoiceCount: Int
)
