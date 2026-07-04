package com.hadiradan.marjet.data.remote.mapper.invoice

import com.hadiradan.marjet.data.remote.dto.invoice.InvoiceItemDto
import com.hadiradan.marjet.domain.model.invoice.InvoiceItem

fun InvoiceItemDto.toDomain() = InvoiceItem(
    id = InvoiceItemId,
    productId = ProductId,
    quantity = ProductQuantity,
    price = PerUnitPrice,
    description = Description
)
