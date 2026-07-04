package com.hadiradan.marjet.domain.model.form

data class Form(
    val id: Int,
    val name: String,
    val groupId: Int?,
    val groupName: String,
    val groupShowOrder: Int,
    val groupIconName: String?,
    val showOrderInGroup: Int,
    val isPublic: Boolean,
    val iconName: String?,
    val isActive: Boolean
)
