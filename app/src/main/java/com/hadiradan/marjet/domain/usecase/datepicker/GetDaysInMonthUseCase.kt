package com.hadiradan.marjet.domain.usecase.datepicker

import com.hadiradan.marjet.domain.repository.DateRepository
import javax.inject.Inject

class GetDaysInMonthUseCase @Inject constructor(
    private val repository: DateRepository
) {
    operator fun invoke(year: Int, month: Int): Int {
        return repository.getDaysInMonth(year, month)
    }
}