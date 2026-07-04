package com.hadiradan.marjet.presentation.components.invoice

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hadiradan.marjet.presentation.components.common.GradientCard
import com.hadiradan.marjet.presentation.theme.AppTheme
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun InvoiceItem(
    id: Int,
    buyer: String,
    seller: String,
    date: String,
    totalAmount: String,
    description: String?,
    status : String,
    mobile : String
) {
    val customColors = AppTheme.colors
    val strings = LocalStrings.current

    GradientCard(
        onClick = {},
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            // Header Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                customColors.headerInvoiceGradientStart,
                                customColors.headerInvoiceGradientEnd
                            )
                        )
                    )
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    imageVector = Icons.Filled.Receipt,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = Color.White
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = strings.invoice,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp,
                        color = Color.White,
                    )
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = id.toString(),
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp,
                        color = Color.White,
                    )
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color.White.copy(alpha = 0.15f))
                        .padding(horizontal = 15.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = status,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 10.sp,
                            color = Color.White
                        )
                    )
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                InfoRow(
                    icon = { RowIcon(tint = customColors.invoiceDetailsIcons, icon = Icons.Filled.Person) },
                    label = strings.buyer,
                    value = buyer,
                    trailing = { CallButton(mobile) }
                )
                RowDivider()

                InfoRow(
                    icon = { RowIcon(tint = customColors.invoiceDetailsIcons, icon = Icons.Filled.Store) },
                    label = strings.seller,
                    value = seller,
                )
                RowDivider()

                InfoRow(
                    icon = { RowIcon(tint = customColors.invoiceDetailsIcons, icon = Icons.Filled.CalendarMonth) },
                    label = strings.date,
                    value = date,
                )
                RowDivider()

                InfoRow(
                    icon = { RowIcon(tint = customColors.priceColor, icon = Icons.Filled.MonetizationOn) },
                    label = strings.totalPrice,
                    value = totalAmount,
                    labelColor = customColors.priceColor,
                    valueColor = customColors.priceColor
                )
                RowDivider()

                if (!description.isNullOrBlank()) {

                    RowDivider()

                    InfoRow(
                        icon = { RowIcon(tint = customColors.invoiceDetailsIcons, icon = Icons.Filled.Description) },
                        label = strings.details,
                        value = description
                    )
                }

            }
        }
    }
}


@Composable
private fun InfoRow(
    icon: @Composable () -> Unit,
    label: String,
    value: String,
    labelColor: Color = AppTheme.colors.invoiceDetailsTitle,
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
    )
}

@Composable
private fun CallButton(mobile: String) {
    val context = LocalContext.current
    val strings = LocalStrings.current

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(color = colors.surface/*customColors.priceColor.copy(alpha = 0.3f)*/)
            .clickable {

                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$mobile")
                }

                context.startActivity(intent)
            }

    ) {
        Icon(
            imageVector = Icons.Default.Phone,
            contentDescription = strings.call,
            tint = colors.onSurface,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun InvoiceItemPreviewReal() {
    _root_ide_package_.com.hadiradan.marjet.presentation.components.RtlPreview {
        InvoiceItem(
            id = 147654,
            buyer = "سینا ملکی",
            seller = "فروشگاه مرکزی",
            date = "1405/02/02",
            totalAmount = "2,196,000 ریال",
            description = "تست توضیحات",
            mobile = "09999999999",
            status = "پیش فاکتور"
        )
    }
}
