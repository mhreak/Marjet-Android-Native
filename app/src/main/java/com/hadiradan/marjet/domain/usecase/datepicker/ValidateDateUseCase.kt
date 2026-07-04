package com.hadiradan.marjet.domain.usecase.datepicker

import com.hadiradan.marjet.domain.repository.DateRepository
import javax.inject.Inject

class ValidateDateUseCase @Inject constructor(
    private val repository: DateRepository
) {
    operator fun invoke(year: Int, month: Int, day: Int): Boolean {
        return repository.isValidDate(year, month, day)
    }
}