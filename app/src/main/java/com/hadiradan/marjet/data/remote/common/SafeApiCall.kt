package com.hadiradan.marjet.data.remote.common

import retrofit2.HttpException
import java.io.IOException

suspend inline fun <T> safeApiCall(
    crossinline apiCall: suspend () -> T
): T {
    return try {
        apiCall()
    } catch (throwable: Throwable) {
        when (throwable) {
            is IOException -> throw ApiException(null, "خطا در اتصال به اینترنت")
            is HttpException -> {
                val code = throwable.code()
                val message = throwable.message()
                throw ApiException(code, message ?: "خطای سرور")
            }
            else -> throw ApiException(null, throwable.message ?: "خطای ناشناخته")
        }
    }
}