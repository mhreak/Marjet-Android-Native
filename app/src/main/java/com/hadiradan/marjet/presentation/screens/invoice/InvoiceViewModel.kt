package com.hadiradan.marjet.presentation.screens.invoice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.hadiradan.marjet.data.remote.common.ErrorHandler
import com.hadiradan.marjet.domain.model.invoice.InvoiceFilterState
import com.hadiradan.marjet.domain.model.StatusItem
import com.hadiradan.marjet.domain.usecase.invoices.GetInvoiceStatusUseCase
import com.hadiradan.marjet.domain.usecase.invoices.GetInvoicesPagingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class InvoiceViewModel @Inject constructor(
    private val getInvoicesPagingUseCase: GetInvoicesPagingUseCase,
    private val getInvoiceStatusUseCase: GetInvoiceStatusUseCase
) : ViewModel() {

    // ---------------- STATUS ITEMS ----------------

    private val _statusItems = MutableStateFlow<List<StatusItem>>(emptyList())
    val statusItems = _statusItems.asStateFlow()

    // ---------------- SEARCH ----------------

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    // ---------------- FILTER STATE ID ----------------

    private val _selectedStatusId = MutableStateFlow<Int?>(null)
    val selectedStatusId = _selectedStatusId.asStateFlow()

    // ---------------- FILTER PANEL ----------------

    private val _showFilter = MutableStateFlow(false)
    val showFilter = _showFilter.asStateFlow()

    // ---------------- FILTER FORM ----------------

    private val _fromDate = MutableStateFlow("")
    val fromDate = _fromDate.asStateFlow()

    private val _toDate = MutableStateFlow("")
    val toDate = _toDate.asStateFlow()

    private val _buyerName = MutableStateFlow("")
    val buyerName = _buyerName.asStateFlow()

    private val _personId = MutableStateFlow<String?>(null)
    val personId = _personId.asStateFlow()

    private val _isFiltering = MutableStateFlow(false)
    val isFiltering = _isFiltering.asStateFlow()

    private val _statusLoading = MutableStateFlow(false)
    val statusLoading: StateFlow<Boolean> = _statusLoading.asStateFlow()

    private val _errorMessage = MutableSharedFlow<String>()
    val errorMessage = _errorMessage.asSharedFlow()



    init {
        loadStatusCounts()

        // هر بار که فیلترها تغییر کنند، statusCounts را دوباره بارگذاری کن
        viewModelScope.launch {
            combine(
                _query,
                _fromDate,
                _toDate,
                _personId
            ) { _, _, _, _ -> Unit }
                .debounce(300)
                .collectLatest {
                    loadStatusCounts()
                }
        }
    }

    private fun loadStatusCounts() {
        viewModelScope.launch {
            _statusLoading.value = true
            try {

                val items = getInvoiceStatusUseCase(
                    query = _query.value,
                    personId = _personId.value,
                    fromDate = if (_fromDate.value.isNotBlank()) _fromDate.value else null,
                    toDate = if (_toDate.value.isNotBlank()) _toDate.value else null
                )
                _statusItems.value = items
            } catch (e: Exception) {
                val message = ErrorHandler.getUserFriendlyMessage(e)
                _errorMessage.emit(message)
                // handle error if needed
                _statusItems.value = emptyList()
            }
            finally {
                _statusLoading.value = false
            }
        }
    }

    // ---------------- SEARCH ----------------

    fun onSearchQueryChanged(newQuery: String) {
        _query.value = newQuery
    }



    // ---------------- STATUS CLICK ----------------

    fun onStatusSelected(id: Int?) {
        _selectedStatusId.value = id
        _isFiltering.value = true

    }

    // ---------------- FILTER PANEL ----------------

    fun toggleFilter() {
        _showFilter.value = !_showFilter.value
    }

    // ---------------- FILTER FORM ----------------

    fun onFromDateChanged(value: String) {
        _fromDate.value = value
    }

    fun onToDateChanged(value: String) {
        _toDate.value = value
    }

    fun onBuyerSelected(name: String, id: String) {
        _buyerName.value = name
        _personId.value = id
    }

    fun onBuyerNameChanged(value: String) {
        _buyerName.value = value
        _personId.value = null
    }

    fun stopFilteringLoading() {
        _isFiltering.value = false
    }







    // ---------------- PAGING ----------------

    @OptIn(ExperimentalCoroutinesApi::class)
    val invoices =
        combine(
            query,
            selectedStatusId,
            fromDate,
            toDate,
            personId
        ) { query, statusId, from, to, personId ->

            InvoiceFilterState(
                query = query,
                statusId = statusId,
                fromDate = from,
                toDate = to,
                personId = personId
            )
        }
            .debounce(0)
            .flatMapLatest { filter ->

                getInvoicesPagingUseCase(
                    query = filter.query,
                    statusId = filter.statusId,
                    fromDate = filter.fromDate,
                    toDate = filter.toDate,
                    personId = filter.personId,

                    )
            }
            .cachedIn(viewModelScope)
}
