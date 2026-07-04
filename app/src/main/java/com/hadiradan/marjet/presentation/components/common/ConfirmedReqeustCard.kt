package com.hadiradan.marjet.presentation.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FactCheck
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hadiradan.marjet.presentation.theme.AppTheme

@Composable
fun ConfirmedRequestCard(
    message: String
) {
    val customColors = AppTheme.colors


    AppCard(
        modifier = Modifier.background(Color.Transparent),
        shape = RoundedCornerShape(32.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(48.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {

            Row(

            ) {
                Icon(
                    modifier = Modifier.size(40.dp),
                    imageVector = Icons.Default.CheckCircleOutline,
                    tint =customColors.priceColor ,
                    contentDescription = "check"
                )

            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(

            ) {
                Text(text = message ,
                    /*, color = customColors.priceColor*/
                    style = MaterialTheme.typography.titleMedium

                    )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConfirmedRequestCardPreview() {
    _root_ide_package_.com.hadiradan.marjet.presentation.components.RtlPreview {
        ConfirmedRequestCard(
            message = "salam daei"
        )
    }
}