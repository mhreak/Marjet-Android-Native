package com.hadiradan.marjet.domain.usecase.datepicker


import com.hadiradan.marjet.domain.model.datepicker.PersianDate
import com.hadiradan.marjet.domain.repository.DateRepository
import javax.inject.Inject

class GetCurrentDateUseCase @Inject constructor(
    private val repository: DateRepository
) {
    operator fun invoke(): PersianDate = repository.getCurrentDate()
}