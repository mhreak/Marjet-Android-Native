package com.hadiradan.marjet.presentation.screens.datepicker

import com.hadiradan.marjet.domain.model.datepicker.PersianDate

data class DatePickerState(
    val selectedDate: PersianDate? = null,
    val currentYear: Int = 1403,
    val currentMonth: Int = 1,
    val isDialogVisible: Boolean = false,
    val yearPickerVisible: Boolean = false,
    val monthPickerVisible: Boolean = false
)

sealed class DatePickerEvent {
    data class SelectDate(val date: PersianDate) : DatePickerEvent()
    data class ChangeMonth(val month: Int) : DatePickerEvent()
    data class ChangeYear(val year: Int) : DatePickerEvent()
    object ShowDialog : DatePickerEvent()
    object HideDialog : DatePickerEvent()
    object ShowYearPicker : DatePickerEvent()
    object ShowMonthPicker : DatePickerEvent()
    object HidePickers : DatePickerEvent()
    object GoToToday : DatePickerEvent()

}