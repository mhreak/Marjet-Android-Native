package com.hadiradan.marjet.data.remote.api

import com.hadiradan.marjet.data.remote.dto.invoice.InvoiceResponseDto
import com.hadiradan.marjet.data.remote.dto.invoice.InvoiceStatusDto
import retrofit2.http.GET
import retrofit2.http.Query

interface InvoiceApiService {

    @GET("api/MobileApp/Invoice/GetAll")
    suspend fun getInvoices(
        @Query("searchQuery") searchQuery: String?,
        @Query("filterPersonId") personId: String?,
        @Query("filterApplicationUserId") applicationUserId: Int?,
        @Query("filterInvoiceDateFrom") dateFrom: String?,
        @Query("filterInvoiceDateTo") dateTo: String?,
        @Query("filterPaymentType") paymentType: Int?,
        @Query("filterState") state: Int?,
        @Query("filterTotalAmountFrom") totalFrom: Long?,
        @Query("filterTotalAmountTo") totalTo: Long?,
        @Query("filterInsertDateFrom") insertFrom: String?,
        @Query("filterInsertDateTo") insertTo: String?,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int,
    ): InvoiceResponseDto


    @GET("api/MobileApp/Invoice/GetCount")
    suspend fun getInvoiceStatusCounts(
        @Query("searchQuery") searchQuery: String = "",
        @Query("filterPersonId") filterPersonId: String? = null,
        @Query("filterApplicationUserId") filterApplicationUserId: Int? = null,
        @Query("filterInvoiceDateFrom") filterInvoiceDateFrom: String? = null,
        @Query("filterInvoiceDateTo") filterInvoiceDateTo: String? = null,
        @Query("filterPaymentType") filterPaymentType: Int? = null,
        @Query("filterState") filterState: Int? = null,
        @Query("filterTotalAmountFrom") filterTotalAmountFrom: Int? = null,
        @Query("filterTotalAmountTo") filterTotalAmountTo: Int? = null,
        @Query("filterInsertDateFrom") filterInsertDateFrom: String? = null,
        @Query("filterInsertDateTo") filterInsertDateTo: String? = null
    ): List<InvoiceStatusDto>
}
