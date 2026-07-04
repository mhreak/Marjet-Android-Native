package com.hadiradan.marjet.data.remote.mapper.invoice

import com.hadiradan.marjet.data.remote.dto.invoice.InvoiceDto
import com.hadiradan.marjet.domain.model.invoice.Invoice

fun InvoiceDto.toDomain() = Invoice(
    id = InvoiceId,
    personName = PersonFullName,
    shmasidate = ShamsiInvoiceDate,
    totalAmount = TotalAmount,
    personMobile = PersonMobile,
    invoiceStateStr = InvoiceStateStr,
    items = InvoiceItemList.map { it.toDomain() }
)
