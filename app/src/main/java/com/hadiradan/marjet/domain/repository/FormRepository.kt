package com.hadiradan.marjet.domain.repository

import com.hadiradan.marjet.domain.model.form.Form
import com.hadiradan.marjet.domain.model.form.FormDetail
import com.hadiradan.marjet.domain.model.form.FormSubmitResult

interface FormRepository {
    suspend fun getActiveForms(): Result<List<Form>>
    suspend fun getFormDetail(formId: Int): Result<FormDetail>

    suspend fun submitForm(formId: Int, fieldValues: Map<Int, String>): Result<FormSubmitResult>

}
