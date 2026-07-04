package com.hadiradan.marjet.presentation.components.product

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.domain.model.product.ProductDetail
import com.hadiradan.marjet.presentation.components.common.CustomFilledBtn
import com.hadiradan.marjet.presentation.screens.new_invoice.AddProductUiState
import com.hadiradan.marjet.presentation.screens.new_invoice.AddProductViewModel
import com.hadiradan.marjet.presentation.theme.AppTheme.colors
import androidx.compose.material.icons.filled.Check
import androidx.compose.ui.tooling.preview.Preview
import com.hadiradan.marjet.presentation.components.RtlPreview
import java.text.NumberFormat
import java.util.Locale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.size
import LocalStrings
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductBottomSheet(
    productId: Int,
    onDismiss: () -> Unit,
    onProductAdded: (ProductDetail, quantity: String, description: String) -> Unit,
    viewModel: AddProductViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val uiState by viewModel.uiState.collectAsState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(productId) {
        viewModel.loadProduct(productId)
    }

    ModalBottomSheet(
        onDismissRequest = {
            viewModel.reset()
            onDismiss()
        },
        sheetState = sheetState,
        containerColor = colors.surface,
        dragHandle = null
    ) {

        Box(
            modifier = Modifier
                .fillMaxHeight(0.85f)
                .fillMaxWidth()
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                when (val state = uiState) {
                    is AddProductUiState.Loading, AddProductUiState.Idle -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = colors.primary)
                        }
                    }

                    is AddProductUiState.Error -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = state.message, color = colors.error)
                        }

                    }


                    is AddProductUiState.Success -> {
                        AddProductContent(
                            product = state.product,
                            snackbarHostState = snackbarHostState,
                            quantity = viewModel.quantity,
                            onQuantityChange = { viewModel.quantity = it },
                            description = viewModel.description,
                            onDescriptionChange = { viewModel.description = it },
                            supplyFromFactory = viewModel.supplyFromFactory,
                            onSupplyFromFactoryChange = { viewModel.supplyFromFactory = it },
                            manualCalculation = viewModel.manualCalculation,
                            onManualCalculationChange = { viewModel.manualCalculation = it },
                            onCancel = {
                                viewModel.reset()
                                onDismiss()
                            },
                            onConfirm = {
                                onProductAdded(
                                    state.product,
                                    viewModel.quantity,
                                    viewModel.description
                                )
                                viewModel.reset()
                            }
                        )
                    }
                }
            }
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            )

        }
    }
}

@Composable
private fun AddProductContent(
    product: ProductDetail,
    quantity: String,
    onQuantityChange: (String) -> Unit,
    description: String,
    onDescriptionChange: (String) -> Unit,
    supplyFromFactory: Boolean,
    onSupplyFromFactoryChange: (Boolean) -> Unit,
    manualCalculation: Boolean,
    onManualCalculationChange: (Boolean) -> Unit,
    onCancel: () -> Unit,
    onConfirm: () -> Unit,
    snackbarHostState: SnackbarHostState,

    ) {
    val strings = LocalStrings.current
    val numberFormat = remember { NumberFormat.getInstance(Locale("fa", "IR")) }
    val scope = rememberCoroutineScope()
    Column(modifier = Modifier.fillMaxWidth()) {

        // هدر گرادینت
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(colors.headerInvoiceGradientStart, colors.headerInvoiceGradientEnd)
                    )
                )
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = colors.onPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = strings.addProductToOrder,
                color = colors.onPrimary,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = onCancel) {
                Icon(Icons.Default.Close, contentDescription = null, tint = colors.onPrimary)
            }
        }

        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {

            // کارت اطلاعات محصول
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant),
                border = androidx.compose.foundation.BorderStroke(1.dp, colors.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = product.productName,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = colors.outline)
                    Spacer(modifier = Modifier.height(12.dp))

                    InfoRow(
                        label = strings.productSKU,
                        value = product.sku,
                        copyable = true,
                        snackbarHostState = snackbarHostState
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    InfoRow(
                        label = strings.price,
                        value = "${numberFormat.format(product.price)} ریال",
                        snackbarHostState = snackbarHostState
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    InfoRow(
                        label = strings.allocatableInventory,
                        value = "${numberFormat.format(product.inventory)} ${product.measurementUnitName}",
                        valueColor = colors.tertiary,
                        snackbarHostState = snackbarHostState
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ورودی مقدار/متراژ
            OutlinedTextField(
                value = quantity,
                onValueChange = { input ->
                    if (input.matches(Regex("^\\d*\\.?\\d*$"))) {
                        onQuantityChange(input)
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(product.measurementUnitName) },
                trailingIcon = {
                    Icon(Icons.Default.Keyboard, contentDescription = null)
                },
                singleLine = true,
                shape = RoundedCornerShape(8.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            CheckboxRow(
                text = strings.suppliedByFactory,
                checked = supplyFromFactory,
                onCheckedChange = onSupplyFromFactoryChange
            )
            Spacer(modifier = Modifier.height(4.dp))
            CheckboxRow(
                text = strings.isManualCalculation,
                checked = manualCalculation,
                onCheckedChange = onManualCalculationChange
            )

            Spacer(modifier = Modifier.height(12.dp))

            CustomFilledBtn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                text = strings.calculate,
                icon = Icons.Default.Calculate,
                btnColor = colors.tertiary,
                txtColor = colors.onPrimary,
                onClick = {}
            )


            Spacer(modifier = Modifier.height(16.dp))

            // توضیحات - multiline
            OutlinedTextField(
                value = description,
                onValueChange = onDescriptionChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp),
                placeholder = { Text(strings.details) },
                shape = RoundedCornerShape(8.dp),
                maxLines = 5,
                singleLine = false
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomFilledBtn(
                    modifier = Modifier.weight(0.5f),
                    text = strings.cancel,
                    icon = Icons.Default.Close,
                    btnColor = colors.error,
                    txtColor = colors.onError,
                    onClick = onCancel
                )
                CustomFilledBtn(
                    modifier = Modifier.weight(0.5f),
                    text = strings.addProduct,
                    icon = Icons.Default.Check,
                    btnColor = colors.tertiary,
                    txtColor = colors.onPrimary,
                    onClick = {
                        val quantityValue = quantity.trim().toDoubleOrNull()

                        when {
                            quantityValue == null || quantityValue <= 0.0 -> {
                                scope.launch {
                                    snackbarHostState.showSnackbar(strings.quantityRequiredError)
                                }
                            }

                            quantityValue > product.inventory -> {
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        "${strings.allocatableInventory}: ${
                                            numberFormat.format(
                                                product.inventory
                                            )
                                        } ${product.measurementUnitName}" +
                                                " — ${strings.requestedQuantityLabel}: ${
                                                    numberFormat.format(
                                                        quantityValue
                                                    )
                                                } ${product.measurementUnitName}"
                                    )
                                }
                            }

                            else -> onConfirm()
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
    valueColor: Color = colors.onSurface,
    copyable: Boolean = false,
    snackbarHostState: SnackbarHostState
) {
    val strings = LocalStrings.current
    val clipboardManager = LocalClipboardManager.current
    val scope = rememberCoroutineScope()

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = colors.onSurface)

        Row(verticalAlignment = Alignment.CenterVertically) {

            Text(
                text = value,
                color = valueColor,
                fontWeight = FontWeight.Medium
            )

            if (copyable) {
                IconButton(
                    onClick = {
                        clipboardManager.setText(AnnotatedString(value))

                        scope.launch {
                            snackbarHostState.showSnackbar(strings.copySKU)
                        }
                    },
                    modifier = Modifier.size(20.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "کپی کد محصول",
                        tint = colors.primary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}


@Composable
private fun CheckboxRow(text: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 8.dp),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically

    ) {
        Text(
            modifier = Modifier.fillMaxWidth(), text = text, color = colors.onSurface
        )
        Spacer(modifier = Modifier.width(8.dp))
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = colors.tertiary,
                uncheckedColor = colors.onSurface,
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AddProductContentPreview() {
    RtlPreview {
        var quantity by remember { mutableStateOf("") }
        var description by remember { mutableStateOf("") }
        var supplyFromFactory by remember { mutableStateOf(false) }
        var manualCalculation by remember { mutableStateOf(false) }
        val snackbarHostState = remember { SnackbarHostState() }
        AddProductContent(
            product = ProductDetail(
                productId = 5597,
                productName = "سرامیک نوین سرام نوادا سفید(4111)نانو پولیش 120*60 درجه1رکتیفای(2/16)",
                sku = "120220925060120100521601",
                price = 14020000,
                measurementUnitName = "متر مربع",
                inventory = 1005.12
            ),
            quantity = quantity,
            onQuantityChange = { quantity = it },
            description = description,
            onDescriptionChange = { description = it },
            supplyFromFactory = supplyFromFactory,
            onSupplyFromFactoryChange = { supplyFromFactory = it },
            manualCalculation = manualCalculation,
            onManualCalculationChange = { manualCalculation = it },
            onCancel = {},
            onConfirm = {},
            snackbarHostState = snackbarHostState,

            )
    }
}