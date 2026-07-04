package com.hadiradan.marjet.data.remote.dto.form

import com.google.gson.annotations.SerializedName

data class FormListItemDto(
    @SerializedName("FormId") val formId: Int,
    @SerializedName("FormName") val formName: String,
    @SerializedName("FormGroupId") val formGroupId: Int?,
    @SerializedName("FormGroupName") val formGroupName: String?,
    @SerializedName("FormGroupShowOrder") val formGroupShowOrder: Int,
    @SerializedName("FormGroupIconName") val formGroupIconName: String?,
    @SerializedName("ShowOrderInGroup") val showOrderInGroup: Int,
    @SerializedName("PublicOrPrivate") val publicOrPrivate: Boolean,
    @SerializedName("IconName") val iconName: String?,
    @SerializedName("Active") val active: Boolean
)
