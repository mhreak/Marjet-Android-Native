package com.hadiradan.marjet.domain.usecase.forms

import com.hadiradan.marjet.domain.model.form.FormSubmitResult
import com.hadiradan.marjet.domain.repository.FormRepository

class SubmitFormUseCase(private val repository: FormRepository) {
    suspend operator fun invoke(
        formId: Int,
        fieldValues: Map<Int, String>
    ): Result<FormSubmitResult> = repository.submitForm(formId, fieldValues)
}