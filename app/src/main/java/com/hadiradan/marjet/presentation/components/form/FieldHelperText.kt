package com.hadiradan.marjet.presentation.components.form

import LocalStrings
import androidx.compose.runtime.Composable
import com.hadiradan.marjet.domain.model.form.FieldType
import com.hadiradan.marjet.domain.model.form.FormField


@Composable
fun FieldHelperText(field: FormField): String? {
    val strings = LocalStrings.current
    val helperParts = mutableListOf<String>()

    when (field.type) {

        FieldType.SINGLE_LINE_TEXT,
        FieldType.MULTI_LINE_TEXT,
        FieldType.EMAIL -> {
            if (field.minValue != null || field.maxValue != null) {
                helperParts.add(
                    strings.helperCharRange(
                        min = field.minValue ?: "0",
                        max = field.maxValue?.toString() ?: strings.unlimited
                    )
                )
            }
        }

        FieldType.NUMBER -> {
            if (field.minValue != null || field.maxValue != null) {
                helperParts.add(
                    strings.helperNumberRange(
                        min = field.minValue ?: strings.minValue,
                        max = field.maxValue ?: strings.maxValue
                    )
                )
            }
        }

        FieldType.FILE -> {
            if (field.maxValue != null) {
                helperParts.add(
                    strings.helperFileSize(field.maxValue)
                )
            }
        }

        else -> {}
    }

    return if (helperParts.isEmpty()) null else helperParts.joinToString(" | ")
}
