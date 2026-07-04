package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.form.FieldType
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.components.form.FieldHelperText
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.theme.AppTheme
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun SingleLineTextField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val helperText = FieldHelperText(field)

    OutlinedTextField(
        value = value,
        onValueChange = { input ->
            // اعمال محدودیت MaxValue در هنگام تایپ (اگر عدد باشد و مربوط به طول متن)
            val maxLen = field.maxValue?.toIntOrNull() ?: Int.MAX_VALUE
            if (input.length <= maxLen) {
                onValueChange(input)
            }
        },
        label = { FormFieldLabel(field) },
        supportingText = {
            if (error != null) Text(error) else helperText?.let { Text(it) }
        },
        singleLine = true,
        isError = error != null,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        ),
        colors = customTextFieldColors(),

        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun MultiLineTextField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val helperText = FieldHelperText(field)
    OutlinedTextField(
        value = value,
        onValueChange = { input ->
            val maxLen = field.maxValue?.toIntOrNull() ?: Int.MAX_VALUE
            if (input.length <= maxLen) onValueChange(input)
        },
        supportingText = {
            if (error != null) Text(error) else helperText?.let { Text(it) }
        },
        label = { FormFieldLabel(field) },
        singleLine = false,
        minLines = 3,
        maxLines = 6,
        isError = error != null,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Default
        ),
        colors = customTextFieldColors(),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun NumberField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val helperText = FieldHelperText(field)

    OutlinedTextField(
        value = value,
        onValueChange = { input ->
            val maxLen = field.maxValue?.toIntOrNull() ?: 11

            if (input.all { it.isDigit() || it == '.' || it == '-' } && input.length <= maxLen) {
                // برای اعداد، معمولاً maxValue نشان‌دهنده سقف مقدار است نه تعداد کاراکتر
                // اما اگر سیاست شما تعداد کاراکتر است، شرط طول را اینجا بگذارید
                onValueChange(input)
            }
        },
        supportingText = {
            if (error != null) Text(error) else helperText?.let { Text(it) }
        },
        label = { FormFieldLabel(field) },
        singleLine = true,
        isError = error != null,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        ),
        colors = customTextFieldColors(),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun PhoneField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val helperText = FieldHelperText(field)
    OutlinedTextField(
        value = value,
        onValueChange = { input ->
            val maxLen = field.maxValue?.toIntOrNull() ?: 11
            if (input.all { it.isDigit() || it == '+' } && input.length <= maxLen) {
                onValueChange(input)
            }
        },
        supportingText = {
            if (error != null) Text(error) else helperText?.let { Text(it) }
        },
        label = { FormFieldLabel(field) },
        singleLine = true,
        isError = error != null,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Phone,
            imeAction = ImeAction.Next
        ),
        colors = customTextFieldColors(),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun EmailField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val helperText = FieldHelperText(field)

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { FormFieldLabel(field) },
        singleLine = true,
        isError = error != null,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        ),
        supportingText = {
            if (error != null) Text(error) else helperText?.let { Text(it) }
        },
        colors = customTextFieldColors(),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun LinkField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val helperText = FieldHelperText(field)

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { FormFieldLabel(field) },
        singleLine = true,
        isError = error != null,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Uri,
            imeAction = ImeAction.Next
        ),
        supportingText = {
            if (error != null) Text(error) else helperText?.let { Text(it) }
        },
        colors = customTextFieldColors(),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    )
}


@Composable
private fun customTextFieldColors() = OutlinedTextFieldDefaults.colors(


    focusedTextColor = colors.onSecondaryContainer,
    unfocusedTextColor = colors.onSecondaryContainer,
    focusedLabelColor = colors.primary,
    unfocusedLabelColor = colors.onSecondaryContainer,
    focusedBorderColor = colors.primary,
    unfocusedBorderColor = colors.onSecondaryContainer,
    errorTextColor = colors.error,
    errorLabelColor = colors.error,
    errorSupportingTextColor = colors.error
)

object MockData {
    fun createMockField(
        name: String = "sample_field",
        type: FieldType = FieldType.SINGLE_LINE_TEXT,
        isRequired: Boolean = true
    ): FormField = FormField(
        id = 1,
        sectionId = 101,
        name = name,
        type = type,
        dependsToId = null,
        defaultValue = null,
        minValue = null,
        maxValue = null,
        message = "توضیحات مربوط به فیلد",
        setting = null,
        isRequired = isRequired,
        showOrder = 1,
        isActive = true
    )
}

@Preview(showBackground = true, locale = "fa")
@Composable
fun PreviewFields() {

    RtlPreview {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            // فیلد متنی معمولی
            SingleLineTextField(
                field = MockData.createMockField(
                    name = "نام کاربری",
                    type = FieldType.SINGLE_LINE_TEXT
                ),
                value = "",
                error = null,
                onValueChange = {}
            )

            // فیلد ایمیل با حالت خطا
            EmailField(
                field = MockData.createMockField(name = "ایمیل", type = FieldType.EMAIL),
                value = "ایمیل نامعتبر",
                error = "فرمت ایمیل صحیح نیست",
                onValueChange = {}
            )

            LinkField(
                field = MockData.createMockField(name = "لینک", type = FieldType.EMAIL),
                value = "لینک نامعتبر",
                error = "فرمت لینک صحیح نیست",
                onValueChange = {}
            )

            // فیلد شماره تماس اجباری
            PhoneField(
                field = MockData.createMockField(name = "شماره موبایل", type = FieldType.PHONE),
                value = "09123456789",
                error = null,
                onValueChange = {}
            )

            NumberField(
                field = MockData.createMockField(name = "عدد", type = FieldType.PHONE),
                value = "09123456789",
                error = null,
                onValueChange = {}
            )

            MultiLineTextField(
                field = MockData.createMockField(name = "مالتی ", type = FieldType.PHONE),
                value = "09123456789",
                error = null,
                onValueChange = {}
            )
        }
    }
}
