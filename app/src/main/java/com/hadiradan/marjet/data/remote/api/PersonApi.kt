package com.hadiradan.marjet.data.remote.api

import com.hadiradan.marjet.data.remote.dto.preson.PersonSearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface PersonApi {
    @GET("api/MobileApp/Person/SearchPersonByMobileOrFullName")
    suspend fun searchPerson(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int
    ): PersonSearchResponseDto
}