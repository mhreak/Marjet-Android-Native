package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import LocalStrings
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.form.FieldType
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.components.form.LocationPickerBottomSheet
import com.hadiradan.marjet.presentation.components.form.MapPreview
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun LocationField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val strings = LocalStrings.current
    var showPicker by remember { mutableStateOf(false) }

    val (lat, lng) = remember(value) {
        if (value.contains(",")) {
            val parts = value.split(",")
            parts[0].toDoubleOrNull() to parts[1].toDoubleOrNull()
        } else null to null
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString {
                append(field.name)
                if (field.isRequired) withStyle(SpanStyle(color = Color.Red)) { append(" *") }
            },
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(
                1.dp,
                if (error != null) colors.error
                else colors.onSecondaryContainer
            ),
            colors = CardDefaults.outlinedCardColors(
                containerColor = colors.secondaryContainer
            ),
            onClick = { showPicker = true }

        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (lat != null && lng != null) {
                    MapPreview(
                        lat = lat,
                        lng = lng,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                }
                else {
                    Surface(
                        modifier = Modifier
                            .size(width = 100.dp, height = 70.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        color = colors.surfaceVariant
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = colors.onSurface
                            )
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    if (lat == null && lng == null) {
                        Text(
                            strings.locationEmpty,
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onSurface
                        )
                    }
                }
            }
        }
        if (lat!=null && lng!=null){
            Text(
                text = strings.tapToChangeLocation,
                color = colors.onSurface,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp)
            )
        }

        if (error != null) {
            Text(
                text = error,
                color = colors.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp)
            )
        }
    }

    if (showPicker) {
        LocationPickerBottomSheet(
            initialLat = lat ?: 35.6892,
            initialLng = lng ?: 51.3890,
            onConfirm = { newLat, newLng ->
                onValueChange("$newLat,$newLng")
                showPicker = false
            },

            onDismiss = { showPicker = false }
        )
    }
}

@Preview(showBackground = true, locale = "fa")
@Composable
private fun LocationFieldEmptyPreview() {
    RtlPreview {
        LocationField(
            field = MockData.createMockField(
                name = LocalStrings.current.location,
                type = FieldType.LOCATION,
                isRequired = true
            ),
            value = "",
            error = null,
            onValueChange = {}
        )
    }
}

@Preview(showBackground = true, locale = "fa")
@Composable
private fun LocationFieldWithValuePreview() {
    RtlPreview {
        LocationField(
            field = MockData.createMockField(
                name = "موقعیت مکانی",
                type = FieldType.LOCATION,
                isRequired = true
            ),
            value = "35.68920,51.38900",
            error = null,
            onValueChange = {},
        )
    }
}

@Preview(showBackground = true, locale = "fa")
@Composable
private fun LocationFieldErrorPreview() {
    RtlPreview {
        LocationField(
            field = MockData.createMockField(
                name = "موقعیت مکانی",
                type = FieldType.LOCATION,
                isRequired = true
            ),
            value = "",
            error = "انتخاب موقعیت الزامی است",
            onValueChange = {}
        )
    }
}
