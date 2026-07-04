package com.hadiradan.marjet.presentation.components.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.form.FieldType
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.CustomerSelectField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.DateField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.EmailField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.FieldMessageBanner
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.FileField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.LinkField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.LocationField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.MultiLineTextField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.NumberField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.PhoneField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.ProductSelectField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.SelectableField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.SingleLineTextField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.TimeField

@Composable
fun DynamicFormField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (!field.message.isNullOrBlank()) {
            FieldMessageBanner(message = field.message)
        }

        when (field.type) {
            FieldType.SINGLE_LINE_TEXT -> SingleLineTextField(field, value, error, onValueChange)
            FieldType.MULTI_LINE_TEXT  -> MultiLineTextField(field, value, error, onValueChange)
            FieldType.NUMBER           -> NumberField(field, value, error, onValueChange)
            FieldType.PHONE            -> PhoneField(field, value, error, onValueChange)
            FieldType.EMAIL            -> EmailField(field, value, error, onValueChange)
            FieldType.LINK             -> LinkField(field, value, error, onValueChange)
            FieldType.DATE             -> DateField(field, value, error, onValueChange)
            FieldType.FILE             -> FileField(field, value, error, onValueChange)
            FieldType.SELECTABLE       -> SelectableField(field, value, error, onValueChange)
            FieldType.LOCATION         -> LocationField(field, value, error, onValueChange)
            FieldType.CUSTOMER_SELECT  -> CustomerSelectField(field, value, error, onValueChange)
            FieldType.PRODUCT_SELECT -> ProductSelectField(field = field, value = value, error = error, onValueChange = onValueChange, onProductSelected =
                { _, name -> onValueChange(name) })
            FieldType.TIME_PICKER -> TimeField(field, value, error, onValueChange)

        }


    }
}
