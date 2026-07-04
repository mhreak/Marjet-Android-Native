package com.hadiradan.marjet.data.remote.mapper.form

import com.hadiradan.marjet.data.remote.dto.form.FieldSubmitDto
import com.hadiradan.marjet.data.remote.dto.form.FormSubmitRequest

fun toSubmitRequest(formId: Int, fieldValues: Map<Int, String>): FormSubmitRequest =
    FormSubmitRequest(
        formId = formId,
        submittedData = fieldValues.map { (key, value) ->
            FieldSubmitDto(key = key, value = value)
        }
    )