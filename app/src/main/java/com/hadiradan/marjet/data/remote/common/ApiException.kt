package com.hadiradan.marjet.data.remote.common

class ApiException(
    val code: Int? = null,
    override val message: String,
    val errorBody: String? = null
) : Exception(message)
