package com.hadiradan.marjet.domain.usecase.invoices

import androidx.paging.PagingData
import com.hadiradan.marjet.domain.model.invoice.Invoice
import com.hadiradan.marjet.domain.repository.InvoiceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/*class GetInvoicesPagingUseCase @Inject constructor(
    private val repository: InvoiceRepository
) {
    operator fun invoke(query: String) = repository.getInvoices()
}*/
class GetInvoicesPagingUseCase @Inject constructor(
    private val repository: InvoiceRepository
) {

    operator fun invoke(
        query: String,
        statusId: Int?,
        fromDate: String,
        toDate: String,
        personId: String?
    ): Flow<PagingData<Invoice>> {

        return repository.getInvoicesPaging(
            query = query,
            statusId = statusId,
            fromDate = fromDate,
            toDate = toDate,
            personId = personId
        )
    }
}
