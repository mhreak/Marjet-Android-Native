package com.hadiradan.marjet.domain.model.datepicker

data class PersianDate(
    val year: Int,
    val month: Int,
    val day: Int
) {
    fun toDisplayString(): String = "$year/${month.toString().padStart(2, '0')}/${day.toString().padStart(2, '0')}"
}