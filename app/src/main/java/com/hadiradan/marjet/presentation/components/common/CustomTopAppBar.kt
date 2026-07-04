package com.hadiradan.marjet.presentation.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardBackspace
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.presentation.theme.AppTheme.colors

@Composable
fun CustomTopAppBar(
    title: String,
    onBackClick: () -> Unit
) {


    val backInteractionSource = remember { MutableInteractionSource() }
    val isBackPressed by backInteractionSource.collectIsPressedAsState()

    val backBgColor = if (isBackPressed) {
        colors.secondaryBackground.copy(alpha = 0.6f)
    } else {
        Color.Transparent
//        colors.secondaryBackground
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(start = 4.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 4.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(

                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = backBgColor,
                            shape = RoundedCornerShape(36.dp),
                        )
                        .clickable(
                            interactionSource = backInteractionSource,
                            indication = null
                        ) { onBackClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardBackspace,
                        contentDescription = "filterBtn",
                        tint = colors.onSurface,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))


                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.Black
                )
            }
    }
}


@Preview(showBackground = true)
@Composable
fun CustomTopAppBarPreview() {
    _root_ide_package_.com.hadiradan.marjet.presentation.components.RtlPreview {
        CustomTopAppBar("فاکتور ها", {})
    }
}