package com.hadiradan.marjet.domain.model.form

data class FormSection(
    val id: Int,
    val stepId: Int,
    val title: String,
    val showOrder: Int,
    val isActive: Boolean,
    val sectionMessages: List<SectionMessage>,
    val fields: List<FormField>
)
data class SectionMessage(
    val message: String,
    val type: Int
)