package com.hadiradan.marjet.presentation.screens.invoice

import LocalStrings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.CombinedLoadStates
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import androidx.paging.map
import com.hadiradan.marjet.domain.model.StatusItem
import com.hadiradan.marjet.domain.model.invoice.StatusType
import com.hadiradan.marjet.presentation.components.common.ErrorAndRetry
import com.hadiradan.marjet.presentation.components.invoice.InvoiceItem
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.invoice.StatusCarousel
import com.hadiradan.marjet.presentation.components.common.CustomTopAppBar
import com.hadiradan.marjet.presentation.components.common.SearchBar
import com.hadiradan.marjet.presentation.components.invoice.FilterItems
import com.hadiradan.marjet.presentation.screens.datepicker.DatePickerDialog
import com.hadiradan.marjet.presentation.screens.datepicker.DatePickerViewModel
import com.hadiradan.marjet.presentation.mappers.toUi
import com.hadiradan.marjet.presentation.components.person.PersonSelectorBottomSheet
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import com.hadiradan.marjet.presentation.theme.AppTheme.colors



@Composable
fun InvoiceRoute(
    onNavigateBack: () -> Unit,
    viewModel: InvoiceViewModel = hiltViewModel()
) {

    val invoices = viewModel.invoices
        .map { paging -> paging.map { it.toUi() } }
        .collectAsLazyPagingItems()

    val statusItems by viewModel.statusItems.collectAsState()
    val statusLoading by viewModel.statusLoading.collectAsState()
    val query by viewModel.query.collectAsState()
    val selectedStatusId by viewModel.selectedStatusId.collectAsState()
    val showFilter by viewModel.showFilter.collectAsState()

    val fromDate by viewModel.fromDate.collectAsState()
    val toDate by viewModel.toDate.collectAsState()
    val buyerName by viewModel.buyerName.collectAsState()



    LaunchedEffect(selectedStatusId, query, fromDate, toDate, buyerName) {
        invoices.refresh()
    }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.errorMessage.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->


        InvoiceScreenContent(
            modifier = Modifier.padding(padding),
            snackbarHostState = snackbarHostState,
            invoices = invoices,
            statusItems = statusItems,
            statusLoading = statusLoading,
            query = query,
            selectedStatusId = selectedStatusId,
            showFilter = showFilter,
            fromDate = fromDate,
            toDate = toDate,
            buyerName = buyerName,
            onFromDateChanged = viewModel::onFromDateChanged,
            onToDateChanged = viewModel::onToDateChanged,
            onBuyerNameChanged = viewModel::onBuyerNameChanged,
            onStatusClick = viewModel::onStatusSelected,
            onSearchQueryChanged = viewModel::onSearchQueryChanged,
            onFilterClick = viewModel::toggleFilter,
            onBuyerSelected = viewModel::onBuyerSelected,
            onBackClick = onNavigateBack
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InvoiceScreenContent(
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    invoices: LazyPagingItems<InvoiceUiModel>,
    statusItems: List<StatusItem>,
    statusLoading: Boolean,
    query: String,
    onSearchQueryChanged: (String) -> Unit,
    selectedStatusId: Int?,
    onStatusClick: (Int?) -> Unit,
    showFilter: Boolean,
    fromDate: String,
    toDate: String,
    buyerName: String,
    onFromDateChanged: (String) -> Unit,
    onToDateChanged: (String) -> Unit,
    onBuyerNameChanged: (String) -> Unit,
    onBuyerSelected: (String, String) -> Unit,
    onFilterClick: () -> Unit,
    onBackClick: () -> Unit
) {
    val strings = LocalStrings.current
    var showFromDatePicker by remember { mutableStateOf(false) }
    var showToDatePicker by remember { mutableStateOf(false) }
    var showPersonSearch by remember { mutableStateOf(false) }
    val datePickerViewModel: DatePickerViewModel = hiltViewModel()
    val datePickerState by datePickerViewModel.state.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        CustomTopAppBar(strings.invoices, onBackClick )

        Spacer(modifier = Modifier.height(16.dp))

        SearchBar(
            placeholderTxt = strings.searchInInvoices,
            query = query,
            onQueryChanged = onSearchQueryChanged,
            onFilterClick = onFilterClick,
            onSearchClick = { onSearchQueryChanged(query) },
            onClearClick = { onSearchQueryChanged("") }
        )

        AnimatedVisibility(showFilter) {
            Column {
                Spacer(modifier = Modifier.height(4.dp))

                FilterItems(
                    fromText = fromDate,
                    onFromTextChange = onFromDateChanged,
                    onFromDateClick = { showFromDatePicker = true },
                    toText = toDate,
                    onToTextChange = onToDateChanged,
                    onToDateClick = { showToDatePicker = true },
                    thirdText = buyerName,
                    onThirdTextChange = onBuyerNameChanged,
                    onThirdClick = { showPersonSearch = true },
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (statusLoading) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                repeat(3) {
                    InvoiceStatusSkeleton()
                }
            }
        } else {
            StatusCarousel(
                items = statusItems,
                selectedStatusId = selectedStatusId,
                onItemClick = onStatusClick
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (invoices.loadState.refresh is LoadState.Loading) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Loading()
                    }
                }
            } else {
                items(
                    count = invoices.itemCount,
                    key = invoices.itemKey { it.id }
                ) { index ->
                    val item = invoices[index]
                    if (item != null) {
                        InvoiceItem(
                            id = item.id,
                            buyer = item.buyer,
                            seller = item.seller,
                            date = item.date,
                            totalAmount = item.totalAmount,
                            description = item.description,
                            status = item.invoiceStateStr,
                            mobile = item.personMobile
                        )
                    }
                }
            }

            renderLoadingInvoices(
                loadState = invoices.loadState,
                onRetry = { invoices.retry() }
            )
        }
    }

    if (showFromDatePicker) {
        DatePickerDialog(
            state = datePickerState,
            viewModel = datePickerViewModel,
            onDismiss = { showFromDatePicker = false },
            onDateSelected = { persianDate ->
                onFromDateChanged("${persianDate.year}/${persianDate.month}/${persianDate.day}")
                showFromDatePicker = false
            }
        )
    }

    if (showToDatePicker) {
        DatePickerDialog(
            state = datePickerState,
            viewModel = datePickerViewModel,
            onDismiss = { showToDatePicker = false },
            onDateSelected = { persianDate ->
                onToDateChanged("${persianDate.year}/${persianDate.month}/${persianDate.day}")
                showToDatePicker = false
            }
        )
    }

    if (showPersonSearch) {
        PersonSelectorBottomSheet(
            title = strings.selectPerson,
            onDismiss = { showPersonSearch = false },
            onPersonSelected = { person ->
                onBuyerSelected(person.fullName, person.personId)
                showPersonSearch = false
            }
        )
    }


}

@Composable
fun Loading() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            strokeWidth = 3.dp
        )
    }
}

@Composable
fun BottomLoading() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(22.dp),
            strokeWidth = 2.dp
        )
    }
}

@Composable
fun PagingError(message: String, onRetry: () -> Unit) {
    val strings = LocalStrings.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.ErrorOutline,
            contentDescription = null,
            tint = colors.error,
            modifier = Modifier.size(36.dp)
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(12.dp))

        Button(onClick = onRetry) {
            Text(strings.retry)
        }
    }
}

@Composable
fun InvoiceSkeleton() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.LightGray.copy(.3f),
                            Color.LightGray.copy(.1f),
                            Color.LightGray.copy(.3f)
                        )
                    )
                )
        )
    }
}

@Composable
fun InvoiceStatusSkeleton() {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(130.dp),
        shape = RoundedCornerShape(32.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.LightGray.copy(.3f),
                            Color.LightGray.copy(.1f),
                            Color.LightGray.copy(.3f)
                        )
                    )
                )
        )
    }
}


fun LazyListScope.renderLoadingInvoices(
    loadState: CombinedLoadStates,
    onRetry: () -> Unit
) {

    item {
        val strings = LocalStrings.current
        when (loadState.refresh) {
            is LoadState.Loading -> {
                repeat(3) {
                    InvoiceSkeleton()
                }
            }

            is LoadState.Error -> {
                ErrorAndRetry(
                    message = strings.errorLoadingData,
                    onRetry = onRetry
                )
            }

            else -> {}
        }

        when (loadState.append) {
            is LoadState.Loading -> {
                repeat(3) {
                    InvoiceSkeleton()
                }
            }

            is LoadState.Error -> {
                ErrorAndRetry(
                    message = strings.errorLoadingData,
                    onRetry = onRetry
                )
            }

            else -> {}
        }
    }
}



@Preview(showBackground = true)
@Composable
fun InvoiceScreenPreview() {
    RtlPreview {
        val sampleStatusItems = listOf(
            StatusItem(1, "همه", 120, StatusType.CANCELED),
            StatusItem(2, "مرجوعی", 44, StatusType.RETURNED),
            StatusItem(3, "فاکتور شده", 52, StatusType.INVOICED)
        )

        val fakeInvoices = listOf(
            InvoiceUiModel(
                1, "سینا ملکی", "فروشگاه 1", "1402/01/01", "1,200,000", "توضیح تست",
                "پیش فاکتور", "09965666454"
            ),
            InvoiceUiModel(
                2, "علی رضایی", "فروشگاه 2", "1402/01/05", "4,500,000", "توضیح تست",
                "پیش فاکتور", "09965666452"
            )
        )

        val pagingItems = flowOf(PagingData.from(fakeInvoices)).collectAsLazyPagingItems()
        val snackbarHostState = remember { SnackbarHostState() }

        InvoiceScreenContent(
            modifier = Modifier.padding(),
            snackbarHostState = snackbarHostState,
            invoices = pagingItems,
            statusItems = sampleStatusItems,
            statusLoading = false,
            onSearchQueryChanged = {},
            onFilterClick = {},
            query = "",
            buyerName = "",
            fromDate = "",
            toDate = "",
            showFilter = false,
            onFromDateChanged = {},
            onBuyerNameChanged = {},
            onStatusClick = {},
            onToDateChanged = {},
            selectedStatusId = 1,
            onBuyerSelected = { _, _ -> },
            onBackClick = {}
        )
    }
}
