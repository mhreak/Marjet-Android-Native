package com.hadiradan.marjet.domain.model

import com.hadiradan.marjet.domain.model.invoice.StatusType

data class StatusItem(
    val id: Int,
    val title: String,
    val count: Int,
    val type: StatusType
)
