package com.hadiradan.marjet.presentation.components.new_invoice

import LocalStrings
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.common.AppBottomSheet

import com.hadiradan.marjet.presentation.screens.product_search.ProductSearchViewModel
import com.hadiradan.marjet.presentation.theme.AppTheme
import com.hadiradan.marjet.presentation.theme.AppTheme.colors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmitProductBts(
    onDismiss: () -> Unit,
) {

    val strings = LocalStrings.current


    AppBottomSheet(title = strings.addProductToOrder, onDismiss = onDismiss) {

        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Box(Modifier.fillMaxWidth()) {
                    Row() {
                        Text(
//                            text = product.name,
                            text = "product.name",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.onSurface
                        )

                        RowDivider()

                        Column(modifier = Modifier.fillMaxWidth()) {
                            InfoRow(
                                label = strings.productSKU,
//                                value = product.sku,
                                value = "product.sku",
//                                trailing = { CopyBtn(product.sku) }
                                trailing = { CopyBtn("") }
                            )
                            InfoRow(
                                label = strings.price,
//                                value = product.price
                                value = "product.price"
                            )
                            RowDivider()
                            InfoRow(
                                label = strings.allocatableInventory,
//                                value = product.inventory
                                value = "product.inventory"
                            )
                        }
                    }
                }
//            Row() { }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                }
            }
        }
    }
}

@Composable
private fun CopyBtn(text: String) {
    val context = LocalContext.current
    val clipboardManager =
        context.getSystemService(android.content.ClipboardManager::class.java)

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(colors.surface)
            .clickable {
                val clip = android.content.ClipData.newPlainText("copied_text", text)
                clipboardManager.setPrimaryClip(clip)
            }
    ) {
        Icon(
            imageVector = Icons.Default.ContentCopy,
            contentDescription = null,
            tint = colors.onSurface,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
    labelColor: Color = colors.invoiceDetailsTitle,
    valueColor: Color = colors.onSurface,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Spacer(Modifier.width(8.dp))
        Text(
            text = "$label : ",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 13.sp,
                color = labelColor,
            )
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text = value,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 14.sp,
                color = valueColor,
            )
        )
        if (trailing != null) {
            trailing()
        }
    }
}

@Composable
private fun RowIcon(tint: Color,icon: ImageVector) {
    Icon(
        imageVector = icon,
        contentDescription = null,
        modifier = Modifier.size(16.dp),
        tint = tint
    )
}
@Composable
private fun RowDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        thickness = 0.5.dp,
        color = AppTheme.colors.dividerColor
    )
}

@Preview(showBackground = true)
@Composable
fun SubmitProductBtsPreview(){
    RtlPreview{
        SubmitProductBts(onDismiss = {})
    }
}