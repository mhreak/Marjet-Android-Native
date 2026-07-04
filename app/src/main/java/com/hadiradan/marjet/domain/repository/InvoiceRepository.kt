package com.hadiradan.marjet.domain.repository

import androidx.paging.PagingData
import com.hadiradan.marjet.domain.model.invoice.Invoice
import com.hadiradan.marjet.domain.model.StatusItem
import kotlinx.coroutines.flow.Flow

interface InvoiceRepository {
    fun getInvoicesPaging(
        query: String,
        statusId: Int?,
        fromDate: String,
        toDate: String,
        personId: String?
    ): Flow<PagingData<Invoice>>

    suspend fun getInvoiceStatusCounts(
        searchQuery: String,
        filterPersonId: String?,
        filterInvoiceDateFrom: String?,
        filterInvoiceDateTo: String?
    ): List<StatusItem>

//    fun getInvoicesPaging(query: String): Flow<PagingData<Invoice>>
}
