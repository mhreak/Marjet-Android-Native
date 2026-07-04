package com.hadiradan.marjet.presentation.components.form

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hadiradan.marjet.domain.model.form.FormStep
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.theme.AppTheme
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@Composable
fun StepIndicator(
    steps: List<FormStep>,
    currentIndex: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Transparent),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        steps.forEachIndexed { index, step ->
            val isDone = index < currentIndex
            val isCurrent = index == currentIndex

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // دایره اصلی
                StepNode(step = step, isDone = isDone, isCurrent = isCurrent, index = index)

                Spacer(modifier = Modifier.height(8.dp))

                // متن عنوان
                Text(
                    text = step.title,
                    fontSize = 12.sp,
                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                    color = if (isCurrent || isDone) colors.primary else colors.surfaceContainer,
                    textAlign = TextAlign.Center,
                    maxLines = 2
                )
            }

            // خط اتصال
            if (index < steps.size - 1) {
                val lineColor by animateColorAsState(
                    targetValue = if (isDone) colors.primary else colors.outlineVariant,
                    label = "lineColor"
                )
                HorizontalDivider(
                    modifier = Modifier
                        .padding(top = 30.dp)
                        .width(20.dp),
                    thickness = 2.dp,
                    color = lineColor
                )
            }
        }
    }
}

@Composable
private fun StepNode(step: FormStep, isDone: Boolean, isCurrent: Boolean, index: Int) {
    val backgroundColor by animateColorAsState(
        targetValue = when {
            isDone -> colors.primary
            isCurrent -> colors.primary
            else -> colors.surfaceContainer
        }, label = "bg"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(60.dp)
            .clip(CircleShape)
            .background(backgroundColor)
    ) {
        if (isDone) {
            Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(20.dp))
        } else {
            // استفاده از تابع تبدیل نام به آیکون
            val icon = getIconByName(step.iconName)
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isCurrent) colors.onPrimary else colors.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

// تابع تبدیل رشته به آیکون (شما می‌توانید نام‌های بیشتری اضافه کنید)
private fun getIconByName(iconName: String?): ImageVector {
    return when (iconName?.lowercase()) {
        "person" -> Icons.Default.Person
        "phone" -> Icons.Default.Phone
        "check" -> Icons.Default.Check
        "info" -> Icons.Default.Info
        else -> Icons.Default.Edit // آیکون پیش‌فرض
    }
}

@Preview(showBackground = true, locale = "fa")
@Composable
fun PreviewModernStepIndicatorFull() {
    RtlPreview {
        val mockSteps = listOf(
            FormStep(1, 1, "شخصی", "person", 1, true, emptyList()),
            FormStep(2, 1, "تماس", "phone", 2, true, emptyList()),
            FormStep(3, 1, "تایید", "check", 3, true, emptyList())
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            StepIndicator(steps = mockSteps, currentIndex = 1)
        }
    }
}
