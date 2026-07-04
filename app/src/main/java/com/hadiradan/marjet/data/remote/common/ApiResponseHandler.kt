package com.hadiradan.marjet.data.remote.common

data class ApiResponse<T>(
    val success: Boolean,
    val message: String?,
    val data: T?
)

object ApiResponseHandler {

    fun <T> handleResponse(response: ApiResponse<T>): T {
        if (response.success && response.data != null) {
            return response.data
        } else {
            throw ApiException(
                message = response.message ?: "پاسخ سرور نامعتبر است"
            )
        }
    }
}