package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.google.gson.Gson
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectableField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val options = remember(field.setting) {
        runCatching {
            Gson().fromJson(field.setting, Array<String>::class.java)?.toList()
        }.getOrNull() ?: emptyList()
    }

    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = colors.onSurface,
                disabledLabelColor = colors.onSurface,
                disabledBorderColor = colors.onSecondaryContainer,
            ),
            enabled = false,
            label = { FormFieldLabel(field) },
            leadingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            isError = error != null,
            modifier = Modifier
                .fillMaxWidth()
//                .menuAnchor()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onValueChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
