package com.hadiradan.marjet.presentation.components.product

import LocalStrings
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
fun ProductItem(
    product: ProductUiModel,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    isExpanded: Boolean = false,
    isLoadingVariations: Boolean = false,
    variations: List<ProductVariationUiModel> = emptyList(),
    onVariationSelected: ((id: Int, name: String) -> Unit)? = null
) {
    val strings = LocalStrings.current
    android.util.Log.d("PRODUCT_ITEM", "name=${product.name}, productType=${product.productType}")
//    val hasVariations = product.productType == 2
//    android.util.Log.d("PRODUCT_ITEM", "hasVariations=$hasVariations")
    GradientCard(
        onClick = onClick,
        modifier = modifier.wrapContentHeight().fillMaxWidth(),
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
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = product.name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp, color = Color.White
                    )
                )
                // آیکون expand برای محصولات با variation
/*                if (hasVariations) {
                    Icon(
                        imageVector = if (isExpanded)
                            Icons.Default.KeyboardArrowUp
                        else
                            Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }*/
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth().weight(0.7f)
                ) {
                    InfoRow(
                        icon = { RowIcon(colors.invoiceDetailsIcons, Icons.Filled.QrCode) },
                        label = strings.code,
                        value = product.sku
                    )

                    // فقط اگه productType != 2 باشه نشون بده
//                    if (!hasVariations) {
                        RowDivider()
                        InfoRow(
                            icon = { RowIcon(colors.priceColor, Icons.Filled.MonetizationOn) },
                            label = strings.price,
                            value = product.price.formatPrice(),
                            labelColor = colors.priceColor,
                            valueColor = colors.priceColor
                        )
                        InfoRow(
                            icon = { RowIcon(colors.invoiceDetailsIcons, Icons.Filled.AllInbox) },
                            label = strings.inventory,
                            value = product.inventory.display()
                        )
/*                    } else {
                        RowDivider()
                        // نشون بده که زیرمجموعه داره
                        Row(
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.List,
                                null,
                                tint = colors.invoiceDetailsIcons,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                strings.seeDetails,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.invoiceDetailsTitle
                            )
                        }
                    }*/
                }

                // تصویر
                Column(
                    modifier = Modifier.weight(0.3f).wrapContentHeight().padding(16.dp),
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
                                modifier = Modifier.size(72.dp).clip(RoundedCornerShape(8.dp))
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

/*            // ── لیست variations ──
            if (hasVariations && isExpanded) {
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

                if (isLoadingVariations) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                } else {
                    variations.forEach { variation ->
                        VariationItem(
                            variation = variation,
                            onClick = {
                                onVariationSelected?.invoke(variation.id, variation.name)
                            }
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            thickness = 0.5.dp,
                            color = colors.dividerColor
                        )
                    }
                }
            }*/
        }
    }
}

@Composable
private fun VariationItem(
    variation: ProductVariationUiModel,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = variation.name,
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurface
            )
            Text(
                text = variation.sku,
                style = MaterialTheme.typography.labelSmall,
                color = colors.invoiceDetailsTitle
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = variation.price.formatPrice(),
                style = MaterialTheme.typography.bodySmall,
                color = colors.priceColor
            )
            Text(
                text = variation.inventory.display(),
                style = MaterialTheme.typography.labelSmall,
                color = colors.invoiceDetailsTitle
            )
        }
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
            .padding(horizontal = 20.dp, vertical = 14.dp),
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
private fun RowDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        thickness = 0.5.dp,
        color = colors.dividerColor
    )
}

@Preview(showBackground = true)
@Composable
fun ProductItemPreview() {
    _root_ide_package_.com.hadiradan.marjet.presentation.components.RtlPreview {
        ProductItem(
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


            )
        )
    }
}
