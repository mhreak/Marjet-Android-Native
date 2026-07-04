package com.hadiradan.marjet.domain.usecase.invoices

import com.hadiradan.marjet.domain.model.StatusItem
import com.hadiradan.marjet.domain.repository.InvoiceRepository
import javax.inject.Inject

class GetInvoiceStatusUseCase @Inject constructor(
    private val repository: InvoiceRepository
) {

    suspend operator fun invoke(
        query: String,
        personId: String?,
        fromDate: String?,
        toDate: String?
    ): List<StatusItem> {
        return repository.getInvoiceStatusCounts(
            searchQuery = query,
            filterPersonId = personId,
            filterInvoiceDateFrom = fromDate,
            filterInvoiceDateTo = toDate
        )
    }
}
