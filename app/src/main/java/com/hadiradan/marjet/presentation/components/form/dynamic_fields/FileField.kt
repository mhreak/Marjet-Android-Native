package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import LocalStrings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.components.form.FieldHelperText
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun FileField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val strings = LocalStrings.current
    val helperText = FieldHelperText(field)
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.toString()?.let { onValueChange(it) }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        FormFieldLabel(field)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { launcher.launch("*/*") },
            border = BorderStroke(
                width = 1.dp,
                color = if (error != null) colors.error
                else colors.onSecondaryContainer
            ),
            colors = CardDefaults.outlinedCardColors(
                containerColor = Color.Transparent,

            )
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AttachFile,
                    contentDescription = null,
                    tint = if (error != null) colors.error else colors.primary
                )
                Text(
                    text = if (value.isNotEmpty()) value.substringAfterLast("/") else strings.selectFile,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (value.isNotEmpty()) colors.onSurface else colors.outline,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // نمایش متن راهنما یا خطا زیر کارت
        val supportText = error ?: helperText
        if (supportText != null) {
            Text(
                text = supportText,
                style = MaterialTheme.typography.bodySmall,
                color = if (error != null) colors.error else colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, start = 12.dp)
            )
        }
    }
}
