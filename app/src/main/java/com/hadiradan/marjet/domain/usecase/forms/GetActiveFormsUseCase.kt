package com.hadiradan.marjet.domain.usecase.forms

import com.hadiradan.marjet.domain.model.form.Form
import com.hadiradan.marjet.domain.repository.FormRepository

class GetActiveFormsUseCase(private val repository: FormRepository) {
    suspend operator fun invoke(): Result<List<Form>> =
        repository.getActiveForms()
}
