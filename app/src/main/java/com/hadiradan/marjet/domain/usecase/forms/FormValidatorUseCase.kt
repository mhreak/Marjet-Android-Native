package com.hadiradan.marjet.domain.usecase.forms

import com.hadiradan.marjet.domain.model.form.FieldType
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.domain.model.form.FormSection

object FormValidator {
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val urlRegex = Regex("^(?:(?:https?|ftp)://)?[^\\s/$.?#].[^\\s]*$")
    fun validateSections(
        sections: List<FormSection>,
        fieldValues: Map<Int, String>
    ): Map<Int, String> {
        val errors = mutableMapOf<Int, String>()

        sections.forEach { section ->
            section.fields.forEach { field ->
                val value = fieldValues[field.id].orEmpty().trim()
                val error = validateField(field, value)
                if (error != null) errors[field.id] = error
            }
        }

        return errors
    }

    private fun validateField(field: FormField, value: String): String? {
        // اجباری بودن
        if (field.isRequired && value.isEmpty()) {
            return "پر کردن این فیلد الزامی است"
        }

        // اگر خالی و اختیاری بود، بقیه چک‌ها لازم نیست
        if (value.isEmpty()) return null

        return when (field.type) {
            FieldType.SINGLE_LINE_TEXT, FieldType.MULTI_LINE_TEXT -> {
                validateLength(value, field.minValue, field.maxValue)
            }

            FieldType.NUMBER -> {
                val num = value.toLongOrNull()
                    ?: return "مقدار عددی معتبر وارد کنید"
                val min = field.minValue?.toLongOrNull()
                val max = field.maxValue?.toLongOrNull()
                when {
                    min != null && max != null && min == max && value.length.toLong() != min ->
                        "باید دقیقاً $min رقم وارد کنید"
                    min != null && max != null && min != max && value.length !in min..max ->
                        "باید بین $min تا $max رقم وارد کنید"
                    else -> null
                }
            }

            FieldType.PHONE -> {
                val min = field.minValue?.toLongOrNull() ?: 0
                val max = field.maxValue?.toLongOrNull() ?: Long.MAX_VALUE
                when {
                    !value.all { it.isDigit() || it == '+' } ->
                        "شماره تماس فقط باید شامل ارقام باشد"
                    value.length < min -> "شماره تماس باید $min رقم باشد"
                    value.length > max -> "شماره تماس نباید بیشتر از $max رقم باشد"
                    else -> null
                }
            }

            // کد ملی: FieldType.NUMBER با min=10, max=10
            // اما اگر FieldType جداگانه‌ای داری برای کد ملی، اونجا هندل کن
            // فعلاً NUMBER رو بالا پوشش داد



            FieldType.EMAIL -> {
                if (!emailRegex.matches(value)) "فرمت ایمیل صحیح نیست" else null
            }

            FieldType.LINK -> {
                if (!urlRegex.matches(value)) "فرمت لینک صحیح نیست" else null

            }

            FieldType.DATE -> null // DatePicker مقدار معتبر برمی‌گردونه

            FieldType.FILE -> null // اگه مقداری هست یعنی فایل انتخاب شده

            FieldType.SELECTABLE -> null // از dropdown انتخاب می‌شه، همیشه معتبره

            FieldType.LOCATION -> {
                // فرمت: "lat,lng"
                val parts = value.split(",")
                if (parts.size != 2 || parts[0].toDoubleOrNull() == null || parts[1].toDoubleOrNull() == null)
                    "موقعیت مکانی معتبر نیست"
                else null
            }

            FieldType.CUSTOMER_SELECT,
            FieldType.PRODUCT_SELECT -> null // مقدار از bottom sheet میاد

            FieldType.TIME_PICKER -> null // از dropdown انتخاب می‌شه، همیشه معتبره

        }
    }

    private fun validateLength(value: String, minValue: String?, maxValue: String?): String? {
        val min = minValue?.toIntOrNull() ?: 0
        val max = maxValue?.toIntOrNull() ?: Int.MAX_VALUE
        return when {
            value.length < min -> "حداقل $min کاراکتر وارد کنید"
            value.length > max -> "حداکثر $max کاراکتر مجاز است"
            else -> null
        }
    }
}