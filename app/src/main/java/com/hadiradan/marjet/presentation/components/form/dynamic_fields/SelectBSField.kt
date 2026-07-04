package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import LocalStrings
import android.content.res.Configuration
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.product.ProductSearchBottomSheet
import com.hadiradan.marjet.presentation.components.person.PersonSelectorBottomSheet
import com.hadiradan.marjet.presentation.theme.AppTheme.colors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerSelectField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val strings = LocalStrings.current
    var showSheet by remember { mutableStateOf(false) }

    if (showSheet) {
        PersonSelectorBottomSheet(
            title = strings.selectCustomer,
            onDismiss = { showSheet = false },
            onPersonSelected = { person ->
                onValueChange(person.fullName)
                showSheet = false
            }
        )
    }


    val interactionSource = remember { MutableInteractionSource() }

    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            if (interaction is PressInteraction.Release) {
                showSheet = true
            }
        }
    }


        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            enabled = true,
            modifier = Modifier.fillMaxWidth(),
            label = { FormFieldLabel(field) },
            interactionSource = interactionSource,
            isError = error != null,
            leadingIcon = {
                Icon(
                    Icons.Default.Person,
                    contentDescription = strings.selectCustomer,
                    tint = colors.onSurface

                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = colors.onSurface,
                unfocusedTextColor = colors.onSurface,
                focusedLabelColor = colors.onSurface,
                unfocusedLabelColor = colors.onSurface,
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.onSecondaryContainer,
            )
        )
}

@Composable
fun ProductSelectField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit,
    onProductSelected: (id: Int, name: String) -> Unit
) {
    val strings = LocalStrings.current
    var showSheet by remember { mutableStateOf(false) }

    if (showSheet) {
        ProductSearchBottomSheet(
            onProductSelected = { id, name ->
                onProductSelected(id, name)
                showSheet = false
            },
            onDismiss = { showSheet = false }
        )
    }

    val interactionSource = remember { MutableInteractionSource() }

    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            if (interaction is PressInteraction.Release) {
                showSheet = true
            }
        }
    }
    OutlinedTextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        enabled = true,
        interactionSource = interactionSource,
        modifier = Modifier.fillMaxWidth(),
        label = { FormFieldLabel(field) },
        isError = error != null,
        leadingIcon = {
            Icon(
                Icons.Default.ShoppingCart,
                contentDescription = strings.selectProduct,
                tint = colors.onSurface

            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = colors.onSurface,
            unfocusedTextColor = colors.onSurface,
            focusedLabelColor = colors.onSurface,
            unfocusedLabelColor = colors.onSurface,
            focusedBorderColor = colors.primaryContainer,
            unfocusedBorderColor = colors.onSecondaryContainer,
        )
    )

}


@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Customer - Empty"
)
@Composable
private fun CustomerSelectFieldEmptyPreview() {
    RtlPreview {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CustomerSelectField(
                field = MockData.createMockField("مشتری"),
                value = "",
                error = null,
                onValueChange = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Customer - With Value")
@Composable
private fun CustomerSelectFieldWithValuePreview() {
    RtlPreview {
        Column(modifier = Modifier.padding(16.dp)) {
            CustomerSelectField(
                field = MockData.createMockField("مشتری"),
                value = "علی محمدی",
                error = null,
                onValueChange = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Customer - With Error")
@Composable
private fun CustomerSelectFieldWithErrorPreview() {
    RtlPreview {
        Column(modifier = Modifier.padding(16.dp)) {
            CustomerSelectField(
                field = MockData.createMockField("مشتری"),
                value = "",
                error = "انتخاب مشتری الزامی است",
                onValueChange = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Product - Empty")
@Composable
private fun ProductSelectFieldEmptyPreview() {
    RtlPreview {
        Column(modifier = Modifier.padding(16.dp)) {
            ProductSelectField(
                field = MockData.createMockField("محصول"),
                value = "",
                error = null,
                onValueChange = {},
                onProductSelected = { _, _ -> }
            )
        }
    }
}

@Preview(showBackground = true, name = "Product - With Value")
@Composable
private fun ProductSelectFieldWithValuePreview() {
    RtlPreview {
        Column(modifier = Modifier.padding(16.dp)) {
            ProductSelectField(
                field = MockData.createMockField("محصول"),
                value = "لپ‌تاپ ایسوس مدل X515",
                error = null,
                onValueChange = {},
                onProductSelected = { _, _ -> }
            )
        }
    }
}

@Preview(showBackground = true, name = "Product - With Error")
@Composable
private fun ProductSelectFieldWithErrorPreview() {
    RtlPreview {
        Column(modifier = Modifier.padding(16.dp)) {
            ProductSelectField(
                field = MockData.createMockField("محصول"),
                value = "",
                error = "انتخاب محصول الزامی است",
                onValueChange = {},
                onProductSelected = { _, _ -> }
            )
        }
    }
}
