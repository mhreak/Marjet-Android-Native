package com.hadiradan.marjet.domain.repository

import com.hadiradan.marjet.domain.model.datepicker.PersianDate

interface DateRepository {
    fun getCurrentDate(): PersianDate
    fun isValidDate(year: Int, month: Int, day: Int): Boolean
    fun getDaysInMonth(year: Int, month: Int): Int

    fun getFirstDayOfMonth(year: Int, month: Int): Int

}