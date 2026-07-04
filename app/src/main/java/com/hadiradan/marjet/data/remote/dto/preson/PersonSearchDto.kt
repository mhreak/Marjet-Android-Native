package com.hadiradan.marjet.data.remote.dto.preson
import com.google.gson.annotations.SerializedName

data class PersonSearchResponseDto(
    @SerializedName("Items")
    val items: List<PersonDto>,
    @SerializedName("Page")
    val page: Int,
    @SerializedName("PageSize")
    val pageSize: Int,
    @SerializedName("TotalCount")
    val totalCount: Int,
    @SerializedName("TotalPages")
    val totalPages: Int
)

data class PersonDto(
    @SerializedName("PersonId")
    val personId: Int,
    @SerializedName("FullName")
    val fullName: String,
    @SerializedName("Mobile")
    val mobile: String,
    @SerializedName("PersonGroupsStr")
    val personGroupsStr: String
)
