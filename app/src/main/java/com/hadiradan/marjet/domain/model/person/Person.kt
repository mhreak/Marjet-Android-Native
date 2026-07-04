package com.hadiradan.marjet.domain.model.person

data class Person(
    val personId: String,
    val fullName: String,
    val mobile: String?,
    val personGroups: String
)