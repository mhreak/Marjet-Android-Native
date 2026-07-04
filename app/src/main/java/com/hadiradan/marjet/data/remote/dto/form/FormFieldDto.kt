package com.hadiradan.marjet.data.remote.dto.form

import com.google.gson.annotations.SerializedName

data class FormFieldDto(
    @SerializedName("FormFieldId") val formFieldId: Int,
    @SerializedName("FormStepSectionId") val formStepSectionId: Int,
    @SerializedName("FieldName") val fieldName: String,
    @SerializedName("FieldType") val fieldType: Int,
    @SerializedName("DependsToId") val dependsToId: Int?,
    @SerializedName("DefaultValue") val defaultValue: String?,
    @SerializedName("MinValue") val minValue: String?,
    @SerializedName("MaxValue") val maxValue: String?,
    @SerializedName("Message") val message: String?,
    @SerializedName("Setting") val setting: String?,
    @SerializedName("IsRequired") val isRequired: Boolean,
    @SerializedName("ShowOrder") val showOrder: Int,
    @SerializedName("Active") val active: Boolean
)
