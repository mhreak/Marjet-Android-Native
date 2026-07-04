package com.hadiradan.marjet.presentation.screens.datepicker

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.domain.model.datepicker.PersianDate
import com.hadiradan.marjet.presentation.theme.GlassDatePickerTheme

@Composable
fun DatePickerScreen(
    viewModel: DatePickerViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsState()

    GlassDatePickerTheme {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            // Main Content
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(
                        if (state.isDialogVisible) 16.dp
                        else 0.dp
                    )
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF667eea),
                                Color(0xFF764ba2)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {

                DatePickerButton(
                    selectedDate = state.selectedDate,
                    onClick = {
                        viewModel.onEvent(DatePickerEvent.ShowDialog)
                    }
                )
            }

            // Dark Overlay
            AnimatedVisibility(
                visible = state.isDialogVisible,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Color.Black.copy(alpha = 0.45f)
                        )
                )
            }

            // Dialog
            if (state.isDialogVisible) {

                DatePickerDialog(
                    state = state,
                    viewModel = viewModel,
                    onDismiss = {
                        viewModel.onEvent(DatePickerEvent.HideDialog)
                    },
                    onDateSelected = { date ->
                        viewModel.onEvent(
                            DatePickerEvent.SelectDate(date)
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun DatePickerButton(
    selectedDate: PersianDate?,
    onClick: () -> Unit
) {

    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .padding(16.dp)
            .height(56.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color(0x33FFFFFF),
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(16.dp)
    ) {

        Icon(
            imageVector = Icons.Default.CalendarToday,
            contentDescription = "انتخاب تاریخ",
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = selectedDate?.toDisplayString()
                ?: "انتخاب تاریخ",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun DatePickerDialog(
    state: DatePickerState,
    viewModel: DatePickerViewModel,
    onDismiss: () -> Unit,
    onDateSelected: (PersianDate) -> Unit
) {
//    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
    Dialog(
        onDismissRequest = onDismiss
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.45f))
                    .clickable { onDismiss() },
                contentAlignment = Alignment.Center
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .clip(RoundedCornerShape(32.dp))
                        .background(Color(0xFF1E1E1E))
                        .clickable(enabled = false) {}
                ) {

                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x40FFFFFF),
                                        Color(0x10FFFFFF)
                                    )
                                )
                            )
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {

                        DatePickerHeader(
                            year = state.currentYear,
                            month = state.currentMonth,
                            onYearClick = {
                                viewModel.onEvent(DatePickerEvent.ShowYearPicker)
                            },
                            onMonthClick = {
                                viewModel.onEvent(DatePickerEvent.ShowMonthPicker)
                            },
                            onPreviousMonth = {

                                val newMonth =
                                    if (state.currentMonth == 1) 12
                                    else state.currentMonth - 1

                                val newYear =
                                    if (state.currentMonth == 1)
                                        state.currentYear - 1
                                    else
                                        state.currentYear

                                viewModel.onEvent(
                                    DatePickerEvent.ChangeMonth(newMonth)
                                )

                                viewModel.onEvent(
                                    DatePickerEvent.ChangeYear(newYear)
                                )
                            },
                            onNextMonth = {

                                val newMonth =
                                    if (state.currentMonth == 12) 1
                                    else state.currentMonth + 1

                                val newYear =
                                    if (state.currentMonth == 12)
                                        state.currentYear + 1
                                    else
                                        state.currentYear

                                viewModel.onEvent(
                                    DatePickerEvent.ChangeMonth(newMonth)
                                )

                                viewModel.onEvent(
                                    DatePickerEvent.ChangeYear(newYear)
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        TextButton(
                            onClick = {
                                viewModel.onEvent(DatePickerEvent.GoToToday)
                            },
                            modifier = Modifier.align(Alignment.Start)
                        ) {

                            Text(
                                text = "برو به امروز",
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        AnimatedVisibility(
                            visible = state.yearPickerVisible,
                            enter = fadeIn() + scaleIn(),
                            exit = fadeOut() + scaleOut()
                        ) {

                            YearPicker(
                                currentYear = state.currentYear,
                                onYearSelected = { year ->
                                    viewModel.onEvent(
                                        DatePickerEvent.ChangeYear(year)
                                    )
                                }
                            )
                        }

                        AnimatedVisibility(
                            visible = state.monthPickerVisible,
                            enter = fadeIn() + scaleIn(),
                            exit = fadeOut() + scaleOut()
                        ) {

                            MonthPicker(
                                currentMonth = state.currentMonth,
                                onMonthSelected = { month ->
                                    viewModel.onEvent(
                                        DatePickerEvent.ChangeMonth(month)
                                    )
                                }
                            )
                        }

                        AnimatedVisibility(
                            visible = !state.yearPickerVisible &&
                                    !state.monthPickerVisible,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {

                            CalendarGrid(
                                year = state.currentYear,
                                month = state.currentMonth,
                                selectedDate = state.selectedDate,
                                getDaysInMonth = { y, m ->
                                    viewModel.getDaysInMonth(y, m)
                                },
                                getFirstDayOfMonth = { y, m ->
                                    viewModel.getFirstDayOfMonth(y, m)
                                },
                                onDateSelected = onDateSelected,
                                onNextMonth = {

                                    val newMonth =
                                        if (state.currentMonth == 12) 1
                                        else state.currentMonth + 1

                                    val newYear =
                                        if (state.currentMonth == 12)
                                            state.currentYear + 1
                                        else
                                            state.currentYear

                                    viewModel.onEvent(
                                        DatePickerEvent.ChangeMonth(newMonth)
                                    )

                                    viewModel.onEvent(
                                        DatePickerEvent.ChangeYear(newYear)
                                    )
                                },
                                onPreviousMonth = {

                                    val newMonth =
                                        if (state.currentMonth == 1) 12
                                        else state.currentMonth - 1

                                    val newYear =
                                        if (state.currentMonth == 1)
                                            state.currentYear - 1
                                        else
                                            state.currentYear

                                    viewModel.onEvent(
                                        DatePickerEvent.ChangeMonth(newMonth)
                                    )

                                    viewModel.onEvent(
                                        DatePickerEvent.ChangeYear(newYear)
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun DatePickerHeader(
    year: Int,
    month: Int,
    onYearClick: () -> Unit,
    onMonthClick: () -> Unit,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit
) {

    val persianMonths = listOf(
        "فروردین",
        "اردیبهشت",
        "خرداد",
        "تیر",
        "مرداد",
        "شهریور",
        "مهر",
        "آبان",
        "آذر",
        "دی",
        "بهمن",
        "اسفند"
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(
            onClick = onPreviousMonth
        ) {

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "ماه قبل",
                tint = Color.White
            )
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = persianMonths[month - 1],
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.clickable(
                    onClick = onMonthClick
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = year.toString(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.clickable(
                    onClick = onYearClick
                )
            )
        }

        IconButton(
            onClick = onNextMonth
        ) {

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "ماه بعد",
                tint = Color.White
            )
        }
    }
}

@Composable
fun CalendarGrid(
    year: Int,
    month: Int,
    selectedDate: PersianDate?,
    getDaysInMonth: (Int, Int) -> Int,
    getFirstDayOfMonth: (Int, Int) -> Int,
    onDateSelected: (PersianDate) -> Unit,
    onNextMonth: () -> Unit,
    onPreviousMonth: () -> Unit
) {

    val context = LocalContext.current

    val daysInMonth = getDaysInMonth(year, month)

    val startDay = getFirstDayOfMonth(year, month)

    val weekDays = listOf(
        "شنبه",
        "یکشنبه",
        "دوشنبه",
        "سه‌شنبه",
        "چهارشنبه",
        "پنجشنبه",
        "جمعه"
    )

    val days = buildList {

        repeat(startDay) {
            add(0)
        }

        for (d in 1..daysInMonth) {
            add(d)
        }
    }

    Column(
        modifier = Modifier
            .pointerInput(month) {

                detectHorizontalDragGestures { _, dragAmount ->

                    if (dragAmount > 40) {
                        onPreviousMonth()
                    }

                    if (dragAmount < -40) {
                        onNextMonth()
                    }
                }
            }
    ) {

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            weekDays.forEach { day ->

                Text(
                    text = day,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    color = Color(0xCCFFFFFF),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        AnimatedContent(
            targetState = month,
            transitionSpec = {
                slideInHorizontally(
                    animationSpec = tween(300),
                    initialOffsetX = { it }
                ) togetherWith slideOutHorizontally(
                    animationSpec = tween(300),
                    targetOffsetX = { -it }
                )
            },
            label = ""
        ) { _ ->

            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                userScrollEnabled = false
            ) {

                items(days) { day ->

                    if (day == 0) {

                        Spacer(
                            modifier = Modifier.aspectRatio(1f)
                        )

                    } else {

                        DayCell(
                            day = day,
                            isSelected = selectedDate?.let {

                                it.year == year &&
                                        it.month == month &&
                                        it.day == day

                            } ?: false,
                            onClick = {

                                onDateSelected(
                                    PersianDate(
                                        year,
                                        month,
                                        day
                                    )
                                )
                            },
                            onLongClick = {
                                Toast.makeText(
                                    context,
                                    "$year/$month/$day",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DayCell(
    day: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(
                if (isSelected)
                    Color(0xFF6200EE)
                else
                    Color.Transparent
            )
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = day.toString(),
            color =
                if (isSelected)
                    Color.White
                else
                    Color.White,
            fontSize = 14.sp,
            fontWeight =
                if (isSelected)
                    FontWeight.Bold
                else
                    FontWeight.Normal
        )
    }
}

@Composable
fun YearPicker(
    currentYear: Int,
    onYearSelected: (Int) -> Unit
) {

    val years = (1300..1450).toList()
    val listState = rememberLazyGridState()
    val selectedIndex = years.indexOf(currentYear)

    LaunchedEffect(Unit) {

        if (selectedIndex >= 0) {
            listState.animateScrollToItem(selectedIndex)
        }

    }



    LazyVerticalGrid(
        state = listState,
        columns = GridCells.Fixed(4),
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items(years) { year ->

            Box(
                modifier = Modifier
                    .aspectRatio(1.5f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (year == currentYear)
                            Color(0xFF6200EE)
                        else
                            Color(0x33FFFFFF)
                    )
                    .clickable {
                        onYearSelected(year)
                    },
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = year.toString(),
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight =
                        if (year == currentYear)
                            FontWeight.Bold
                        else
                            FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun MonthPicker(
    currentMonth: Int,
    onMonthSelected: (Int) -> Unit
) {

    val persianMonths = listOf(
        "فروردین",
        "اردیبهشت",
        "خرداد",
        "تیر",
        "مرداد",
        "شهریور",
        "مهر",
        "آبان",
        "آذر",
        "دی",
        "بهمن",
        "اسفند"
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items(persianMonths.size) { index ->

            val month = index + 1

            Box(
                modifier = Modifier
                    .aspectRatio(2f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (month == currentMonth)
                            Color(0xFF6200EE)
                        else
                            Color(0x33FFFFFF)
                    )
                    .clickable {
                        onMonthSelected(month)
                    },
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = persianMonths[index],
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight =
                        if (month == currentMonth)
                            FontWeight.Bold
                        else
                            FontWeight.Normal
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DatePickerPreview() {
    DatePickerScreen()
}
