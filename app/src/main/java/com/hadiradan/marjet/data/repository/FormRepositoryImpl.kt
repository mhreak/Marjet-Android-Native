package com.hadiradan.marjet.data.repository

import com.hadiradan.marjet.data.remote.api.FormApiService
import com.hadiradan.marjet.data.remote.common.safeApiCall
import com.hadiradan.marjet.data.remote.dto.form.FieldSubmitDto
import com.hadiradan.marjet.data.remote.dto.form.FormSubmitRequest
import com.hadiradan.marjet.data.remote.mapper.form.toDomain
import com.hadiradan.marjet.domain.model.form.Form
import com.hadiradan.marjet.domain.model.form.FormDetail
import com.hadiradan.marjet.domain.model.form.FormSubmitResult
import com.hadiradan.marjet.domain.repository.FormRepository
import javax.inject.Inject

class FormRepositoryImpl @Inject constructor(
    private val apiService: FormApiService
) : FormRepository {

    override suspend fun getActiveForms(): Result<List<Form>> =
        runCatching {
            apiService.getActiveForms()
                .filter { it.active }
                .sortedWith(
                    compareBy({ it.formGroupShowOrder }, { it.showOrderInGroup })
                )
                .map { it.toDomain() }
        }

    override suspend fun getFormDetail(formId: Int): Result<FormDetail> =
        runCatching {
            apiService.getFormDetail(formId).toDomain()
        }

    override suspend fun submitForm(
        formId: Int,
        fieldValues: Map<Int, String>
    ): Result<FormSubmitResult> = runCatching {
        val request = FormSubmitRequest(
            formId = formId,
            submittedData = fieldValues.map { (key, value) ->
                FieldSubmitDto(key = key, value = value)
            }
        )
        val response = safeApiCall { apiService.submitForm(request) }
        FormSubmitResult(
            submitId = response.submitId,
            message = response.message
        )
    }
}
