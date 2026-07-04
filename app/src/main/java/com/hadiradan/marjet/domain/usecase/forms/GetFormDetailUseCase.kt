package com.hadiradan.marjet.domain.usecase.forms

import com.hadiradan.marjet.domain.model.form.FormDetail
import com.hadiradan.marjet.domain.repository.FormRepository

class GetFormDetailUseCase(private val repository: FormRepository) {
    suspend operator fun invoke(formId: Int): Result<FormDetail> =
        repository.getFormDetail(formId)
}
