package com.hadiradan.marjet.presentation.components.person

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.person.Person

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonPickerField(
    title: String,
    value: String,
    label: String,
    onPersonSelected: (Person) -> Unit
) {

    var showSheet by remember { mutableStateOf(false) }
    if (showSheet) {
        PersonSelectorBottomSheet(
            title = title,
            onDismiss = { showSheet = false },
            onPersonSelected = {
                onPersonSelected(it)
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
        interactionSource = interactionSource,
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        label = { Text(label) }
    )

/*    OutlinedTextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                showSheet = true
            },
        label = {
            Text(label)
        }
    )*/
/*    Box(
        modifier = Modifier.clickable {
            showSheet = true
        }
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            enabled = false,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(label) }
        )
    }*/

/*    OutlinedTextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        trailingIcon = {
            Icon(Icons.Default.Person, null)
        },
        interactionSource = remember { MutableInteractionSource() }.also { source ->
            LaunchedEffect(source) {
                source.interactions.collect {
                    if (it is PressInteraction.Release) {
                        showSheet = true
                    }
                }
            }
        }
    )*/
}