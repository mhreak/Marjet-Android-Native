package com.hadiradan.marjet.presentation.screens.new_invoice

import LocalStrings
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.common.CustomFilledBtn
import com.hadiradan.marjet.presentation.components.common.CustomTopAppBar
import com.hadiradan.marjet.presentation.components.new_invoice.NewProductItem
import com.hadiradan.marjet.presentation.components.person.PersonPickerField
import com.hadiradan.marjet.presentation.components.product.AddProductBottomSheet
import com.hadiradan.marjet.presentation.components.product.ProductSearchBottomSheet
import com.hadiradan.marjet.presentation.models.InventoryUiModel
import com.hadiradan.marjet.presentation.models.ProductUiModel
import com.hadiradan.marjet.presentation.theme.AppTheme.colors
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items



@Composable
fun NewInvoiceScreen(
//    navController: NavHostController,
    viewModel: NewInvoiceViewModel = hiltViewModel()


) {
    var selectedCustomer by remember { mutableStateOf("") }
    val strings = LocalStrings.current
    val showScanner by viewModel.showScanner.collectAsState()
    var showPersonSearch by remember { mutableStateOf(false) }
    var customerName by remember { mutableStateOf("") }
    var customerId by remember { mutableStateOf("") }
    var showSheet by remember { mutableStateOf(false) }
    var selectedProductId by remember { mutableStateOf<Int?>(null) }
    var invoiceItems by remember { mutableStateOf<List<ProductUiModel>>(emptyList()) }



    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        CustomTopAppBar("صدور فاکتور") {}

        PersonPickerField(
            title = strings.selectCustomer,
            value = customerName,
            label = strings.selectCustomer,
            onPersonSelected = { person ->
                customerName = person.fullName
                customerId = person.personId
            },

            )

        Spacer(modifier = Modifier.height(16.dp))

        // ----- بخش وسط: حالت خالی بودن فاکتور -----
        if (invoiceItems.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = colors.onSurface,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = strings.noProductAddedToInvoice,
                    color = colors.onSurface,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.addProductHint,
                    color = colors.onSurface,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(invoiceItems, key = { it.id }) { item ->
                    NewProductItem(
                        product = item,
                        onDeleteClick = {
                            invoiceItems = invoiceItems.filterNot { it.id == item.id }
                        },
                        onEditClick = {
                            // در صورت نیاز بعداً امکان ویرایش رو وصل کن
                        }
                    )
                }
            }
        }
        // ----- پایان بخش وسط -----

        RowDivider(thickness = 1.dp)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    showSheet = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = colors.primary
                )
            }

            if (showSheet) {
                ProductSearchBottomSheet(
                    onProductSelected = { id, name ->
                        selectedProductId = id
                        showSheet = false
                    },
                    onDismiss = { showSheet = false }
                )
            }

            selectedProductId?.let { id ->
                AddProductBottomSheet(
                    productId = id,
                    onDismiss = { selectedProductId = null },
                    onProductAdded = { product, quantity, description ->
                        val qty = quantity.toDoubleOrNull() ?: 0.0
                        invoiceItems = invoiceItems + ProductUiModel(
                            id = product.productId,
                            name = product.productName,
                            sku = product.sku,
                            price = product.price,
                            inventory = InventoryUiModel(
                                value = qty,
                                unit = product.measurementUnitName
                            ),
                            imageUrl = null,
                            description = description.takeIf { it.isNotBlank() }
                        )
                        selectedProductId = null
                    }
                )
            }


            Spacer(modifier = Modifier.width(16.dp))

            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.QrCodeScanner,
                    contentDescription = null,
                    tint = colors.primary
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            CustomFilledBtn(modifier = Modifier, text =  strings.draft , icon = Icons.Filled.Save , btnColor = colors.onSurface , txtColor = colors.onPrimary , onClick = {})
            CustomFilledBtn(modifier = Modifier, text =  strings.addInvoice , icon = Icons.Filled.Check , btnColor = colors.primary, txtColor = colors.onPrimary , onClick = {})
        }
    }
}

@Composable
private fun RowDivider(
    thickness: Dp = 0.5.dp
) {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 8.dp),
        thickness = thickness,
        color = colors.dividerColor
    )
}

@Preview(showBackground = true)
@Composable
fun NewInvoiceScreenPreview() {
    RtlPreview {
        NewInvoiceScreen()
    }
}