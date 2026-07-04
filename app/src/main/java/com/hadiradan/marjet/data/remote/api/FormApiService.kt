package com.hadiradan.marjet.data.remote.api

import com.hadiradan.marjet.data.remote.dto.form.FormDetailDto
import com.hadiradan.marjet.data.remote.dto.form.FormListItemDto
import com.hadiradan.marjet.data.remote.dto.form.FormSubmitRequest
import com.hadiradan.marjet.data.remote.dto.form.FormSubmitResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface FormApiService {
    @GET("api/MobileApp/Form/GetAllActive")
    suspend fun getActiveForms(): List<FormListItemDto>

    @GET("api/MobileApp/Form/Get")
    suspend fun getFormDetail(@Query("id") formId: Int): FormDetailDto

    @POST("api/MobileApp/Form/SubmitForm")
    suspend fun submitForm(@Body request: FormSubmitRequest): FormSubmitResponse
}
