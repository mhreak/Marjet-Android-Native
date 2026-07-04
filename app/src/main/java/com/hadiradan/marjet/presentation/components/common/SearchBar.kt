package com.hadiradan.marjet.presentation.components.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.R
import com.hadiradan.marjet.presentation.theme.AppTheme
import com.hadiradan.marjet.presentation.theme.SearchBarButtons
import com.hadiradan.marjet.presentation.theme.Surface
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun SearchBar(
    placeholderTxt : String,
    query: String,
    onQueryChanged: (String) -> Unit,
    onSearchClick: () -> Unit,
    onFilterClick: (() -> Unit)? = null,
    onClearClick: () -> Unit = {},
) {
    val filterInteractionSource = remember { MutableInteractionSource() }
    val isFilterPressed by filterInteractionSource.collectIsPressedAsState()

    val searchInteractionSource = remember { MutableInteractionSource() }
    val isSearchPressed by searchInteractionSource.collectIsPressedAsState()

    val searchBgColor = if (isSearchPressed) {
        colors.surface.copy(alpha = 0.6f)
    } else {
        colors.surface
    }

    val filterBgColor = if (isFilterPressed) {
        colors.surface.copy(alpha = 0.6f)
    } else {
        colors.surface
    }

    val clearInteractionSource = remember { MutableInteractionSource() }
    val isClearPressed by clearInteractionSource.collectIsPressedAsState()

    val clearBgColor = if (isClearPressed) {
        colors.surface.copy(alpha = 0.6f)
    } else {
        colors.surface
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppCard(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.Transparent
            ),
            shape = RoundedCornerShape(32.dp),
            border = BorderStroke(1.dp, AppTheme.colors.dividerColor)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = query,
                    onValueChange = onQueryChanged,
                    placeholder = {
                        Text(
                            placeholderTxt,
                            style = MaterialTheme.typography.bodySmall,
                            color = AppTheme.colors.invoiceDetailsTitle
                        )
                    },

                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = { onSearchClick() }
                    ),
                    trailingIcon = {
                        AnimatedVisibility(visible = query.isNotEmpty()) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "clear",
                                modifier = Modifier
                                    .size(18.dp)
                                    .clickable(
                                        interactionSource = clearInteractionSource,
                                        indication = null
                                    ) {
                                        onClearClick()
                                    },
                                tint = colors.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                )

                // بخش دکمه جستجو (Search)
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = searchBgColor,
                            shape = RoundedCornerShape(24.dp),
                        )
                        .clickable(
                            interactionSource = searchInteractionSource,
                            indication = null
                        ) {     onSearchClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "search",
                        tint = colors.onSurface
                    )
                }
                if (onFilterClick != null) {
                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = filterBgColor,
                                shape = RoundedCornerShape(24.dp),
                            )
                            .clickable(
                                interactionSource = filterInteractionSource,
                                indication = null
                            ) {
                                onFilterClick()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.FilterAlt,
                            contentDescription = "filter",
                            tint = colors.onSurface
                        )
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SearchBarPreview() {
    _root_ide_package_.com.hadiradan.marjet.presentation.components.RtlPreview {
        SearchBar("جستجو در فاکتور ها ...", "", {}, {})
    }
}
