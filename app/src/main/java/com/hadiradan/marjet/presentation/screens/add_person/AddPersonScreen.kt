package com.hadiradan.marjet.presentation.screens.add_person

import LocalStrings
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.common.CustomTopAppBar
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.MockData
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.MultiLineTextField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.NumberField
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.SingleLineTextField

@Composable
fun AddPersonScreen() {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    val strings = LocalStrings.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
    ) {

    CustomTopAppBar(strings.addNewPerson){}

        SingleLineTextField(
            field = MockData.createMockField(
                name = "نام"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        SingleLineTextField(
            field = MockData.createMockField(
                name = "نام خانوادگی"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        SingleLineTextField(
            field = MockData.createMockField(
                name = "نام مستعار"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        NumberField(
            field = MockData.createMockField(
                name = "کد ملی"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        NumberField(
            field = MockData.createMockField(
                name = "شماره موبایل"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        SingleLineTextField(
            field = MockData.createMockField(
                name = "گروه مشتری"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        SingleLineTextField(
            field = MockData.createMockField(
                name = "شغل"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        SingleLineTextField(
            field = MockData.createMockField(
                name = "نحوه اشنایی با شرکت"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )
        SingleLineTextField(
            field = MockData.createMockField(
                name = "معرف"
            ),
            value = name,
            error = null,
            onValueChange = { name = it }
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(0.5f)){
            SingleLineTextField(
                field = MockData.createMockField(
                    name = "استان"
                ),
                value = name,
                error = null,
                onValueChange = { name = it }
            )
            }
            Spacer(Modifier.width(16.dp))
            Box(modifier = Modifier.weight(0.5f)){
                SingleLineTextField(
                    field = MockData.createMockField(
                        name = "شهر"
                    ),
                    value = name,
                    error = null,
                    onValueChange = { name = it }
                )
            }

            MultiLineTextField(
                field = MockData.createMockField(
                    name = "آدرس مشتری"
                ),
                value = name,
                error = null,
                onValueChange = { name = it }
            )


            MultiLineTextField(
                field = MockData.createMockField(
                    name = "توضیحات"
                ),
                value = name,
                error = null,
                onValueChange = { name = it }
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun AddPersonScreenPreview(){
    RtlPreview {
        AddPersonScreen()
    }
}


