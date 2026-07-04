package com.hadiradan.marjet.presentation.screens.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material3.Card
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.vector.ImageVector
import com.hadiradan.marjet.domain.model.home.HomeItem
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.home.HomeCardItem
import sh.calvin.reorderable.ReorderableItem
import sh.calvin.reorderable.rememberReorderableLazyGridState

@Composable
fun HomeScreen(
    viewModel: HomeItemViewModel = hiltViewModel()
) {
    val items by viewModel.homeItems
    val isSaved by viewModel.isSaved
    var isDragging by remember { mutableStateOf(false) }

    HomeScreenContent(
        items = items,
        isDragging = isDragging,
        hasUnsavedChanges = !isSaved && items.isNotEmpty(),
        onMove = { from, to ->
            val newList = items.toMutableList().apply {
                add(to, removeAt(from))
            }
            viewModel.reorderItems(newList)
        },
        onConfirm = {
            viewModel.confirmOrder()
            isDragging = false
        },
        onDragStarted = { isDragging = true },
        onDragStopped = { isDragging = false }
    )
}

@Composable
fun HomeScreenContent(
    items: List<HomeItem>,
    isDragging: Boolean,
    hasUnsavedChanges: Boolean,
    onMove: (from: Int, to: Int) -> Unit,
    onConfirm: () -> Unit,
    onDragStarted: () -> Unit = {},
    onDragStopped: () -> Unit = {}
) {
    val lazyGridState = rememberLazyGridState()
    val reorderableLazyGridState = rememberReorderableLazyGridState(
        lazyGridState = lazyGridState,
        onMove = { from, to -> onMove(from.index, to.index) }
    )

    Box(modifier = Modifier.fillMaxSize()) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            state = lazyGridState
        ) {
            items(items, key = { it.id }) { item ->
                ReorderableItem(
                    state = reorderableLazyGridState,
                    key = item.id
                ) { isDraggingThis ->
                    HomeCardItem(
                        item = item,
                        showDashedBorder = isDraggingThis || isDragging,
                        modifier = Modifier.longPressDraggableHandle(
                            onDragStarted = { onDragStarted() },
                            onDragStopped = { onDragStopped() }
                        )
                    )
                    /*                    HomeItemCard(
                                            item = item,
                                            showDashedBorder = isDraggingThis || isDragging,
                                            modifier = Modifier.longPressDraggableHandle(
                                                onDragStarted = { onDragStarted() },
                                                onDragStopped = { onDragStopped() }
                                            )
                                        )*/
                }
            }
        }

        AnimatedVisibility(
            visible = isDragging || hasUnsavedChanges,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        ) {
            FloatingActionButton(onClick = onConfirm) {
                Icon(Icons.Filled.Check, contentDescription = "تایید")
            }
        }
    }
}

@Composable
fun HomeItemCard(
    item: HomeItem,
    showDashedBorder: Boolean,
    modifier: Modifier = Modifier
) {
    val borderModifier = if (showDashedBorder) {
        Modifier.drawBehind {
            drawRoundRect(
                color = Color.Gray,
                style = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(
                        floatArrayOf(10f, 10f), 0f
                    )
                ),
                cornerRadius = CornerRadius(8.dp.toPx())
            )
        }
    } else Modifier

    Card(
        modifier = modifier
            .padding(8.dp)
            .then(borderModifier)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.name,
                modifier = Modifier.size(40.dp)
            )
            Text(text = item.name)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    RtlPreview {
        HomeScreenContent(
            items = listOf(
                HomeItem(1, "فاکتورها", Icons.Filled.Description, ""),
                HomeItem(2, "صدور فاکتور جدید", Icons.Filled.Receipt, ""),
            ),
            isDragging = false,
            hasUnsavedChanges = false,
            onMove = { _, _ -> },
            onConfirm = {}
        )
    }
}