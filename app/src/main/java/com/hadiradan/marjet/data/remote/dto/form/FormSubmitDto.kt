package com.hadiradan.marjet.data.remote.dto.form

import com.google.gson.annotations.SerializedName

data class FormSubmitRequest(
    @SerializedName("FormId") val formId: Int,
    @SerializedName("SubmittedData") val submittedData: List<FieldSubmitDto>
)

data class FieldSubmitDto(
    @SerializedName("Key") val key: Int,
    @SerializedName("Value") val value: String
)

// پاسخ موفق از سرور
data class FormSubmitResponse(
    @SerializedName("message") val message: String?,
    @SerializedName("submitId") val submitId: Int?
)

// پاسخ خطا از سرور (400)
data class ApiErrorResponse(
    @SerializedName("title") val title: String?,
    @SerializedName("status") val status: Int?,
    @SerializedName("errors") val errors: Map<String, List<String>>?
)