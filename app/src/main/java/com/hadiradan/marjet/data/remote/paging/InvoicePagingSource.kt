package com.hadiradan.marjet.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.hadiradan.marjet.data.remote.api.InvoiceApiService
import com.hadiradan.marjet.data.remote.mapper.invoice.toDomain
import com.hadiradan.marjet.domain.model.invoice.Invoice

class InvoicePagingSource(
    private val api: InvoiceApiService,
    private val query: String,
    private val statusId: Int?,
    private val fromDate: String,
    private val toDate: String,
    private val personId: String?) : PagingSource<Int, Invoice>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Invoice> {
        val page = params.key ?: 1

        return try {
            val response = api.getInvoices(
                searchQuery = query,
                personId = personId,
                applicationUserId = null,
                dateFrom = fromDate,
                dateTo = toDate,
                paymentType = null,
                state = statusId,
                totalFrom = null,
                totalTo = null,
                insertFrom = null,
                insertTo = null,
                page = page,
                pageSize = params.loadSize
            )

            val invoices = response.Items.map { it.toDomain() }

            val nextKey =
                if (response.Page < response.TotalPages) response.Page + 1
                else null

            val prevKey =
                if (response.Page == 1) null
                else response.Page - 1

            LoadResult.Page(
                data = invoices,
                prevKey = prevKey,
                nextKey = nextKey
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Invoice>): Int? {
        return state.anchorPosition?.let { anchorPos ->
            val anchorPage = state.closestPageToPosition(anchorPos)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}
