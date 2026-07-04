package com.hadiradan.marjet.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.hadiradan.marjet.data.mappers.toDomain
import com.hadiradan.marjet.data.remote.api.InvoiceApiService
import com.hadiradan.marjet.data.remote.common.safeApiCall
import com.hadiradan.marjet.data.remote.paging.InvoicePagingSource
import com.hadiradan.marjet.domain.model.invoice.Invoice
import com.hadiradan.marjet.domain.model.StatusItem
import com.hadiradan.marjet.domain.repository.InvoiceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class InvoiceRepositoryImpl @Inject constructor(
    private val api: InvoiceApiService
) : InvoiceRepository {

    override fun getInvoicesPaging(
        query: String,
        statusId: Int?,
        fromDate: String,
        toDate: String,
        personId: String?
    ): Flow<PagingData<Invoice>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                InvoicePagingSource(
                    api = api,
                    query = query,
                    statusId = statusId,
                    fromDate = fromDate,
                    toDate = toDate,
                    personId = personId
                )
            }
        ).flow
    }

    override suspend fun getInvoiceStatusCounts(
        searchQuery: String,
        filterPersonId: String?,
        filterInvoiceDateFrom: String?,
        filterInvoiceDateTo: String?
    ): List<StatusItem> {

        return safeApiCall {
            api.getInvoiceStatusCounts(
                searchQuery = searchQuery,
                filterPersonId = filterPersonId,
                filterInvoiceDateFrom = filterInvoiceDateFrom,
                filterInvoiceDateTo = filterInvoiceDateTo
            ).map { it.toDomain() }
        }
    }
}
