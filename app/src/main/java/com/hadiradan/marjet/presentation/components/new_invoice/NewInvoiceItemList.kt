package com.hadiradan.marjet.presentation.components.new_invoice

import LocalStrings
import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AllInbox
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Dehaze
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.hadiradan.marjet.presentation.components.common.GradientCard
import com.hadiradan.marjet.presentation.models.InventoryUiModel
import com.hadiradan.marjet.presentation.models.ProductUiModel
import com.hadiradan.marjet.presentation.models.ProductVariationUiModel
import com.hadiradan.marjet.presentation.theme.AppTheme.colors
import com.hadiradan.marjet.presentation.utils.extension.display
import com.hadiradan.marjet.presentation.utils.extension.formatPrice


@Composable
fun NewProductItem(
    product: ProductUiModel,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    onEditClick: () -> Unit = {},
    onDeleteClick: () -> Unit = {},
) {
    val strings = LocalStrings.current

    GradientCard(
        onClick = onClick,
        modifier = modifier
            .wrapContentHeight()
            .fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
// Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                colors.headerInvoiceGradientStart,
                                colors.headerInvoiceGradientEnd
                            )
                        )
                    )
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = product.name,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 20.dp),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp, color = Color.White
                    )
                )



                HeaderActionButton(
                    icon = Icons.Filled.Delete,
                    containerColor = colors.onError,
                    onClick = onDeleteClick,
                    iconColor = colors.error
                )

                Spacer(Modifier.width(8.dp))

                HeaderActionButton(
                    icon = Icons.Filled.Edit,
                    containerColor = colors.onError,
                    onClick = onEditClick,
                    iconColor = colors.warning
                )
                Spacer(Modifier.width(20.dp))
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.7f)
                ) {
                    InfoRow(
                        icon = { RowIcon(colors.invoiceDetailsIcons, Icons.Filled.QrCode) },
                        label = strings.code,
                        value = product.sku
                    )

                    RowDivider()

                    InfoRow(
                        icon = { RowIcon(colors.invoiceDetailsIcons, Icons.Filled.QrCode) },
                        label = strings.quantity,
                        value = product.inventory.display()
                    )

                    RowDivider()

                    InfoRow(
                        icon = { RowIcon(colors.priceColor, Icons.Filled.MonetizationOn) },
                        label = strings.pricePerUnit,
                        value = product.price.formatPrice(),
                        labelColor = colors.priceColor,
                        valueColor = colors.priceColor
                    )
                    InfoRow(
                        icon = { RowIcon(colors.success, Icons.Filled.CreditCard) },
                        label = strings.totalAmount,
                        value = product.price.formatPrice()
                    )
                }

                // تصویر
                Column(
                    modifier = Modifier
                        .weight(0.3f)
                        .wrapContentHeight()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(colors.invoiceDetailsIcons),
                        contentAlignment = Alignment.Center
                    ) {
                        if (product.imageUrl != null) {
                            AsyncImage(
                                model = product.imageUrl,
                                contentDescription = product.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                        } else {
                            Icon(
                                Icons.Default.Image, null,
                                tint = colors.onSurfaceVariant,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                    }
                }
            }

            if (!product.description.isNullOrBlank()) {

                RowDivider(thickness = 2.dp)

                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.7f)
                    ) {
                        InfoRow(
                            icon = { RowIcon(colors.invoiceDetailsIcons, Icons.Filled.Dehaze) },
                            label = strings.details,
                            value = ""
                        )
                        Text(
                            text = "",
                            modifier = Modifier.padding(horizontal = 36.dp, vertical = 4.dp),
                            /*modifier = Modifier.weight(1f),*/
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 14.sp,
                                color = colors.onSurface,
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderActionButton(
    icon: ImageVector,
    containerColor: Color,
    onClick: () -> Unit,
    iconColor: Color
) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(RoundedCornerShape(50))
            .background(containerColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(16.dp)
        )
    }
}


@Composable
private fun InfoRow(
    icon: @Composable () -> Unit,
    label: String,
    value: String,
    labelColor: Color = colors.invoiceDetailsTitle,
    valueColor: Color = colors.onSurface,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        icon()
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
    }
}

@Composable
private fun RowIcon(tint: Color, icon: ImageVector) {
    Icon(
        imageVector = icon,
        contentDescription = null,
        modifier = Modifier.size(16.dp),
        tint = tint
    )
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
fun NewProductItemPreview() {
    _root_ide_package_.com.hadiradan.marjet.presentation.components.RtlPreview {
        NewProductItem(
            product = ProductUiModel(
                id = 147654,
                name = "گاز اخوان مدل 123444",
                sku = "SKU-001",
                price = 2196000,
                inventory = InventoryUiModel(
                    value = 12.0,
                    unit = "عدد"
                ),
                imageUrl = null,
            ),
        )
    }
}
