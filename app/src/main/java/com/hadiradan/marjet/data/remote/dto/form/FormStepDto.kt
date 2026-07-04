package com.hadiradan.marjet.data.remote.dto.form

import com.google.gson.annotations.SerializedName

data class FormStepDto(
    @SerializedName("FormStepId") val formStepId: Int,
    @SerializedName("FormId") val formId: Int,
    @SerializedName("Title") val title: String,
    @SerializedName("IconName") val iconName: String?,
    @SerializedName("ShowOrder") val showOrder: Int,
    @SerializedName("Active") val active: Boolean,
    @SerializedName("StepSectionList") val stepSectionList: List<FormSectionDto>?
)
