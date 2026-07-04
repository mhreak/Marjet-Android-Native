package com.hadiradan.marjet.domain.model.form

import com.hadiradan.marjet.domain.model.form.FieldType

data class FormField(
    val id: Int,
    val sectionId: Int,
    val name: String,
    val type: FieldType,
    val dependsToId: Int?,
    val defaultValue: String?,
    val minValue: String?,
    val maxValue: String?,
    val message: String?,
    val setting: String?,
    val isRequired: Boolean,
    val showOrder: Int,
    val isActive: Boolean
    )
