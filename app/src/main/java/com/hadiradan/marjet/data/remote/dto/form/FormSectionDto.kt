package com.hadiradan.marjet.data.remote.dto.form

import com.google.gson.annotations.SerializedName


data class SectionMessageDto(
    @SerializedName("Message") val message: String,
    @SerializedName("Type") val type: Int // مثلاً ۱ برای هشدار، ۲ برای اطلاعات
)
data class FormSectionDto(
    @SerializedName("FormStepSectionId") val formStepSectionId: Int,
    @SerializedName("FormStepId") val formStepId: Int,
    @SerializedName("Title") val title: String,
    @SerializedName("ShowOrder") val showOrder: Int,
    @SerializedName("Active") val active: Boolean,
    @SerializedName("FormFieldList") val formFieldList: List<FormFieldDto>?,
    @SerializedName("SectionMessageList") val sectionMessageList: List<SectionMessageDto>?
)

