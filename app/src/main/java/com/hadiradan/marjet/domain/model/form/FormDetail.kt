package com.hadiradan.marjet.domain.model.form

data class FormDetail(
    val id: Int,
    val name: String,
    val groupId: Int?,
    val groupName: String,
    val isPublic: Boolean,
    val iconName: String?,
    val isActive: Boolean,
    val steps: List<FormStep>,
    val sections: List<FormSection>  // برای فرم‌های تک مرحله‌ای (بدون step)
)
