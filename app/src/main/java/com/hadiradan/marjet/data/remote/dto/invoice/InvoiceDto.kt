package com.hadiradan.marjet.data.remote.dto.invoice

data class InvoiceResponseDto(
    val Items: List<InvoiceDto>,
    val Page: Int,
    val PageSize: Int,
    val TotalCount: Int,
    val TotalPages: Int
)


data class InvoiceDto(
    val InvoiceId: Int,
    val PersonId: Int,
    val PersonFullName: String,
    val PersonMobile: String,
    val InvoiceStateStr: String,
    val ShamsiInvoiceDate: String,
    val TotalAmount: Long,
    val InvoiceItemList: List<InvoiceItemDto>
)
