package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import com.hadiradan.marjet.presentation.theme.AppTheme.colors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.hadiradan.marjet.domain.model.form.FormField

@Composable
fun FormFieldLabel(field: FormField) {
    Text(
        text = buildAnnotatedString {
            append(field.name)
            if (field.isRequired) {
                withStyle(SpanStyle(color = colors.error)) {
                    append(" *")
                }
            }
        }
    )
}
