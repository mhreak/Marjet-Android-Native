package com.hadiradan.marjet.presentation.components.invoice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.domain.model.StatusItem
import com.hadiradan.marjet.domain.model.invoice.StatusType


@Composable
fun StatusCarousel(
    items: List<StatusItem>,
    selectedStatusId: Int?,
    onItemClick: (Int?) -> Unit
)
{
    var selectedType by remember {
        mutableStateOf<StatusType?>(null) }
    Column(modifier = Modifier.wrapContentHeight(), horizontalAlignment = Alignment.CenterHorizontally) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items(items) { item ->
                StatusCard(    item = item,
                    isSelected = item.id == selectedStatusId,
                    onClick = {
                        onItemClick(item.id)
                    }
                )
            }
        }
    }
}
