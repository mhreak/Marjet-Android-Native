package com.hadiradan.marjet.presentation.screens.datepicker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hadiradan.marjet.domain.model.datepicker.PersianDate
import com.hadiradan.marjet.domain.usecase.datepicker.GetCurrentDateUseCase
import com.hadiradan.marjet.domain.usecase.datepicker.GetDaysInMonthUseCase
import com.hadiradan.marjet.domain.usecase.datepicker.GetFirstDayOfMonthUseCase
import com.hadiradan.marjet.domain.usecase.datepicker.ValidateDateUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DatePickerViewModel @Inject constructor(
    private val getCurrentDateUseCase: GetCurrentDateUseCase,
    private val validateDateUseCase: ValidateDateUseCase,
    private val getDaysInMonthUseCase: GetDaysInMonthUseCase,
    private val getFirstDayOfMonthUseCase: GetFirstDayOfMonthUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(DatePickerState())
    val state: StateFlow<DatePickerState> = _state.asStateFlow()
    val today = getCurrentDateUseCase()

    init {
        initializeWithCurrentDate()
    }

    private fun initializeWithCurrentDate() {
        viewModelScope.launch {
            val currentDate = getCurrentDateUseCase()
            _state.update {
                it.copy(
                    selectedDate = currentDate,
                    currentYear = currentDate.year,
                    currentMonth = currentDate.month
                )
            }
        }
    }

    fun onEvent(event: DatePickerEvent) {
        when (event) {
            is DatePickerEvent.SelectDate -> selectDate(event.date)
            is DatePickerEvent.ChangeMonth -> changeMonth(event.month)
            is DatePickerEvent.ChangeYear -> changeYear(event.year)
            is DatePickerEvent.ShowDialog -> showDialog()
            is DatePickerEvent.HideDialog -> hideDialog()
            is DatePickerEvent.ShowYearPicker -> showYearPicker()
            is DatePickerEvent.ShowMonthPicker -> showMonthPicker()
            is DatePickerEvent.HidePickers -> hidePickers()
            is DatePickerEvent.GoToToday  -> goToToday ()
        }
    }

    private fun selectDate(date: PersianDate) {
        if (validateDateUseCase(date.year, date.month, date.day)) {
            _state.update { it.copy(selectedDate = date, isDialogVisible = false) }
        }
    }

    private fun changeMonth(month: Int) {
        _state.update { it.copy(currentMonth = month, monthPickerVisible = false) }
    }

    private fun changeYear(year: Int) {
        _state.update { it.copy(currentYear = year, yearPickerVisible = false) }
    }

    //
//    private fun showDialog() {
//        _state.update { it.copy(isDialogVisible = true) }
//    }
    private fun showDialog() {

        val selected = _state.value.selectedDate

        _state.update {
            it.copy(
                isDialogVisible = true,
                currentYear = selected?.year ?: it.currentYear,
                currentMonth = selected?.month ?: it.currentMonth,
            )
        }
    }


    //    private fun hideDialog() {
//        _state.update { it.copy(isDialogVisible = false) }
//    }
    private fun hideDialog() {
        _state.update {
            it.copy(
                isDialogVisible = false,
                yearPickerVisible = false,
                monthPickerVisible = false
            )
        }
    }


    private fun showYearPicker() {
        _state.update { it.copy(yearPickerVisible = true, monthPickerVisible = false) }
    }

    private fun showMonthPicker() {
        _state.update { it.copy(monthPickerVisible = true, yearPickerVisible = false) }
    }

    private fun hidePickers() {
        _state.update { it.copy(yearPickerVisible = false, monthPickerVisible = false) }
    }
    private fun goToToday() {
        _state.update {
            it.copy(
                currentYear = today.year,
                currentMonth = today.month,
                selectedDate = today
            )
        }
    }
    fun getFirstDayOfMonth(
        year: Int,
        month: Int
    ): Int {

        return getFirstDayOfMonthUseCase(year, month)
    }


    fun getDaysInMonth(year: Int, month: Int): Int {
        return getDaysInMonthUseCase(year, month)
    }



}