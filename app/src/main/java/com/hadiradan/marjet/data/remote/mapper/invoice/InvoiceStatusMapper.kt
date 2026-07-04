package com.hadiradan.marjet.data.mappers

import com.hadiradan.marjet.data.remote.dto.invoice.InvoiceStatusDto
import com.hadiradan.marjet.domain.model.StatusItem
import com.hadiradan.marjet.domain.model.invoice.StatusType

fun InvoiceStatusDto.toDomain(): StatusItem {

    val type = when (State) {
        1 -> StatusType.PRE_INVOICE
        2 -> StatusType.INVOICED
        3 -> StatusType.RETURNED
        4 -> StatusType.CANCELED
        5 -> StatusType.NEED_FOLLOW_UP
        else -> StatusType.UNKNOWN
    }

    return StatusItem(
        id = State,
        title = StateName,
        count = InvoiceCount,
        type = type
    )
}
