package com.hadiradan.marjet.data.remote.common

import com.google.gson.Gson
import retrofit2.HttpException
import java.io.IOException

object ErrorHandler {

    fun getUserFriendlyMessage(e: Throwable): String {
        return when (e) {
            is ApiException -> e.message
            is IOException -> "اتصال اینترنت برقرار نیست"
            is HttpException -> parseHttpError(e)
            else -> "یک خطای غیر‌منتظره رخ داد"
        }
    }

    private fun parseHttpError(e: HttpException): String {
        return try {
            val errorBody = e.response()?.errorBody()?.string()
            if (!errorBody.isNullOrBlank()) {
                val apiError = Gson().fromJson(errorBody, ApiErrorResponse::class.java)
                // اولین پیام خطا رو از errors بگیر
                val firstError = apiError.errors?.values?.firstOrNull()?.firstOrNull()
                firstError ?: apiError.title ?: "خطای سرور"
            } else {
                "خطای سرور: ${e.code()}"
            }
        } catch (ex: Exception) {
            "خطای سرور: ${e.code()}"
        }
    }
}

// این data class رو اینجا تعریف کن چون فقط ErrorHandler ازش استفاده میکنه
private data class ApiErrorResponse(
    val title: String?,
    val status: Int?,
    val errors: Map<String, List<String>>?
)