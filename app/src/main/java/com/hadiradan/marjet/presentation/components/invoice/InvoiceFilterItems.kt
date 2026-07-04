package com.hadiradan.marjet.presentation.components.invoice

import LocalStrings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.presentation.components.common.AppCard
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun FilterItems(
    fromText: String = "",
    onFromTextChange: (String) -> Unit = {},
    onFromDateClick: () -> Unit = {},
    toText: String = "",
    onToTextChange: (String) -> Unit = {},
    onToDateClick: () -> Unit = {},
    thirdText: String = "",
    onThirdTextChange: (String) -> Unit = {},
    onThirdClick: () -> Unit = {},
    fromPlaceholder: String? = null,
    toPlaceholder: String? = null,
    thirdPlaceholder: String? = null
) {
    val strings = LocalStrings.current
    val fPlaceholder = fromPlaceholder ?: strings.fromDate
    val tPlaceholder = toPlaceholder ?: strings.toDate
    val thPlaceholder = thirdPlaceholder ?: strings.buyer

    AppCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        ),
        shape = RoundedCornerShape(32.dp),
    ) {

        Column(
            modifier = Modifier.padding(8.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                FilterCardItem(
                    text = fromText,
                    onTextChange = onFromTextChange,
                    onClick = onFromDateClick,
                    placeholder = fPlaceholder,
                    icon = Icons.Filled.CalendarMonth,
                    modifier = Modifier.weight(1f),
                    isClickable = true,
                    showClearIcon = fromText.isNotEmpty(),
                    onClearClick = { onFromTextChange("") }
                )


                Spacer(Modifier.width(8.dp))

                FilterCardItem(
                    text = toText,
                    onTextChange = onToTextChange,
                    onClick = onToDateClick,
                    placeholder = tPlaceholder,
                    icon = Icons.Filled.CalendarMonth,
                    modifier = Modifier.weight(1f),
                    isClickable = true,
                    showClearIcon = toText.isNotEmpty(),
                    onClearClick = { onToTextChange("") }

                )
            }

            Spacer(Modifier.height(8.dp))

            FilterCardItem(
                text = thirdText,
                onTextChange = onThirdTextChange,
                onClick = onThirdClick,
                placeholder = thPlaceholder,
                icon = Icons.Filled.Person,
                modifier = Modifier.fillMaxWidth(),
                isClickable = true,
                showClearIcon = thirdText.isNotEmpty(),
                onClearClick = { onThirdTextChange("") }

            )
        }
    }
}


@Composable
private fun FilterCardItem(
    text: String,
    onTextChange: (String) -> Unit,
    showClearIcon: Boolean = false,
    onClearClick: () -> Unit = {},
    onClick: () -> Unit,
    placeholder: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    isClickable: Boolean = false
) {
    val clearInteractionSource = remember { MutableInteractionSource() }
    val isClearPressed by clearInteractionSource.collectIsPressedAsState()

    val clearBgColor = if (isClearPressed) {
        colors.surface.copy(alpha = 0.6f)
    } else {
        colors.surface
    }

    Box(
        modifier = modifier
            .wrapContentHeight()
            .border(
                width = 1.dp,
                color = colors.dividerColor,
                shape = RoundedCornerShape(32.dp)
            )
            .then(
                if (isClickable) Modifier.clickable { onClick() }
                else Modifier
            )
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = colors.invoiceDetailsIcons
            )

            Spacer(Modifier.width(8.dp))
            if (showClearIcon) {
                AnimatedVisibility(visible = showClearIcon) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .background(
                                color = clearBgColor,
                                shape = CircleShape
                            )
                            .padding(3.dp)
                            .clickable (
                                interactionSource = clearInteractionSource,
                                indication = null
                            ){ onClearClick() },
                        tint = colors.onSurface,

                    )
                }

            }

            if (text.isEmpty()) {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = colors.invoiceDetailsTitle.copy(alpha = 0.6f)
                    )
                )
            } else {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = colors.invoiceDetailsTitle
                    )
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FilterItemsPreview() {
    var fromText by remember { mutableStateOf("") }
    var toText by remember { mutableStateOf("") }
    var thirdText by remember { mutableStateOf("") }

    _root_ide_package_.com.hadiradan.marjet.presentation.components.RtlPreview {
        FilterItems(
            fromText = fromText,
            onFromTextChange = { fromText = it },
            onFromDateClick = {},
            toText = toText,
            onToTextChange = { toText = it },
            onToDateClick = {},
            thirdText = thirdText,
            onThirdTextChange = { thirdText = it }
        )
    }
}
