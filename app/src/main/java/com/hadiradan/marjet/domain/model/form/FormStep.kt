package com.hadiradan.marjet.domain.model.form

data class FormStep(
    val id: Int,
    val formId: Int,
    val title: String,
    val iconName: String?,
    val showOrder: Int,
    val isActive: Boolean,
    val sections: List<FormSection>
)
