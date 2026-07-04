package com.hadiradan.marjet.presentation.mappers

import com.hadiradan.marjet.domain.model.invoice.Invoice
import com.hadiradan.marjet.presentation.screens.invoice.InvoiceUiModel

fun Invoice.toUi() = InvoiceUiModel(
    id = id,
    buyer = personName,
    seller = personName,
    date = shmasidate,
    totalAmount = String.format("%,d ریال", totalAmount),
    description = items
        .firstOrNull()?.description
        ?.takeIf { it.isNotBlank() },
    invoiceStateStr = invoiceStateStr,
    personMobile = personMobile

)


