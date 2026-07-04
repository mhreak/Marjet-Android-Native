package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import LocalStrings
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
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
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.screens.datepicker.DatePickerDialog
import com.hadiradan.marjet.presentation.screens.datepicker.DatePickerState
import com.hadiradan.marjet.presentation.theme.AppTheme.colors

@Composable
fun DateField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val strings = LocalStrings.current
    var showPicker by remember { mutableStateOf(false) }
    var pickerState by remember { mutableStateOf(DatePickerState()) }

    val interactionSource = remember { MutableInteractionSource() }
    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            if (interaction is PressInteraction.Release) {
                showPicker = true
            }
        }
    }

    OutlinedTextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        enabled = true,
        interactionSource = interactionSource,
        label = { FormFieldLabel(field) },
        singleLine = true,
        isError = error != null,
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.DateRange,
                contentDescription = strings.selectDate,
                tint = colors.onSurface
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = colors.onSurface,
            unfocusedTextColor = colors.onSurface,
            focusedLabelColor = colors.onSurface,
            unfocusedLabelColor = colors.outline,
            focusedBorderColor = colors.primary,
            unfocusedBorderColor = colors.onSecondaryContainer,
            errorTextColor = colors.error,
            errorLabelColor = colors.error
        ),
        modifier = Modifier.fillMaxWidth()
    )

    if (showPicker) {
        DatePickerDialog(
            state = pickerState,
            onDismiss = { showPicker = false },
            onDateSelected = { date ->
                pickerState = pickerState.copy(selectedDate = date)
                onValueChange("${date.year}/${date.month.toString().padStart(2,'0')}/${date.day.toString().padStart(2,'0')}")
                showPicker = false
            },
            // این پارامتر رو از DatePickerDialog خودت نیاز داری
            viewModel = hiltViewModel()
        )
    }
}
