package com.hadiradan.marjet.presentation.components.form.dynamic_fields

import LocalStrings
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.presentation.theme.AppTheme.colors

@Composable
fun TimeField(
    field: FormField,
    value: String,
    error: String?,
    onValueChange: (String) -> Unit
) {
    val strings = LocalStrings.current
    var showPicker by remember { mutableStateOf(false) }

    val interactionSource = remember { MutableInteractionSource() }
    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            if (interaction is PressInteraction.Release) showPicker = true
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
                imageVector = Icons.Default.AccessTime,
                contentDescription = strings.selectTime,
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
        ),
        modifier = Modifier.fillMaxWidth()
    )

    if (showPicker) {
        IosStyleTimePicker(
            initialHour = value.substringBefore(":").toIntOrNull() ?: 0,
            initialMinute = value.substringAfter(":").toIntOrNull() ?: 0,
            onConfirm = { hour, minute ->
                onValueChange("${hour.toString().padStart(2,'0')}:${minute.toString().padStart(2,'0')}")
                showPicker = false
            },
            onDismiss = { showPicker = false }
        )
    }
}

@Composable
fun IosStyleTimePicker(
    initialHour: Int,
    initialMinute: Int,
    onConfirm: (hour: Int, minute: Int) -> Unit,
    onDismiss: () -> Unit
) {
    val strings = LocalStrings.current
    val hours = (0..23).toList()
    val minutes = (0..59).toList()

    val hourListState = rememberLazyListState(initialFirstVisibleItemIndex = initialHour)
    val minuteListState = rememberLazyListState(initialFirstVisibleItemIndex = initialMinute)
    val scope = rememberCoroutineScope()

    // مقدار انتخاب‌شده رو از وسط لیست بخون
    val selectedHour by remember {
        derivedStateOf {
            val index = hourListState.firstVisibleItemIndex +
                    if (hourListState.firstVisibleItemScrollOffset > 0) 1 else 0
            hours.getOrElse(index) { 0 }
        }
    }
    val selectedMinute by remember {
        derivedStateOf {
            val index = minuteListState.firstVisibleItemIndex +
                    if (minuteListState.firstVisibleItemScrollOffset > 0) 1 else 0
            minutes.getOrElse(index) { 0 }
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = colors.surface
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = strings.selectTime,
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.onSurface,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // خط انتخاب وسط
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(colors.primaryContainer.copy(alpha = 0.4f))
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // ستون دقیقه (RTL — دقیقه سمت راست)
                        WheelColumn(
                            items = minutes,
                            listState = minuteListState,
                            selectedIndex = minuteListState.firstVisibleItemIndex,
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = ":",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.onSurface,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        // ستون ساعت (RTL — ساعت سمت چپ)
                        WheelColumn(
                            items = hours,
                            listState = hourListState,
                            selectedIndex = hourListState.firstVisibleItemIndex,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // فید بالا و پایین
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        colors.surface,
                                        Color.Transparent,
                                        Color.Transparent,
                                        colors.surface
                                    )
                                )
                            )
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(strings.cancel)
                    }
                    Button(
                        onClick = { onConfirm(selectedHour, selectedMinute) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(strings.confirm)
                    }
                }
            }
        }
    }
}

@Composable
private fun WheelColumn(
    items: List<Int>,
    listState: LazyListState,
    selectedIndex: Int,
    modifier: Modifier = Modifier
) {
    val flingBehavior = rememberSnapFlingBehavior(listState)

    LazyColumn(
        state = listState,
        flingBehavior = flingBehavior,
        modifier = modifier.height(180.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(vertical = 64.dp)
    ) {
        items(items.size) { index ->
            val isSelected = index == listState.firstVisibleItemIndex +
                    if (listState.firstVisibleItemScrollOffset > 30) 1 else 0

            Text(
                text = items[index].toString().padStart(2, '0'),
                fontSize = if (isSelected) 28.sp else 20.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected)
                    colors.primary
                else
                    colors.onSurface.copy(alpha = 0.35f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .wrapContentHeight(Alignment.CenterVertically)
            )
        }
    }
}
