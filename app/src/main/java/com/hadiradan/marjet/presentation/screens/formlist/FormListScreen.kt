package com.hadiradan.marjet.presentation.screens.formlist

import LocalStrings
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.domain.model.form.Form
import com.hadiradan.marjet.presentation.components.common.AppCard
import com.hadiradan.marjet.presentation.components.common.CustomTopAppBar
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.models.FormGroup
import com.hadiradan.marjet.presentation.models.FormListUiState
import com.hadiradan.marjet.presentation.theme.Teal
import com.hadiradan.marjet.presentation.theme.TertiaryColor
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormListScreen(
    onNavigateBack: () -> Unit,
    onFormClick: (Int) -> Unit,
    viewModel: FormListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val strings = LocalStrings.current

    Scaffold(
        topBar = {
            CustomTopAppBar(strings.forms, onNavigateBack )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is FormListUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is FormListUiState.Error -> {
                    ErrorContent(
                        message = state.message,
                        onRetry = { viewModel.loadForms() },
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is FormListUiState.Success -> {
                    FormListContent(
                        groups = state.groups,
                        ungroupedForms = state.ungroupedForms,
                        onFormClick = onFormClick
                    )
                }
            }
        }
    }
}

@Composable
private fun FormListContent(
    groups: List<FormGroup>,
    ungroupedForms: List<Form>,
    onFormClick: (Int) -> Unit
) {
    val strings = LocalStrings.current
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(groups, key = { it.groupId }) { group ->
            FormGroupCard(group = group, onFormClick = onFormClick)
        }

        if (ungroupedForms.isNotEmpty()) {
            item {
                Text(
                    text = strings.otherForms,
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.onSurface,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            items(ungroupedForms, key = { it.id }) { form ->
                FormItemCard(form = form, onClick = { onFormClick(form.id) })
            }
        }
    }
}

@Composable
fun getIconByName(iconName: String?): ImageVector {
    return when (iconName) {
        "filter-list-alt" -> Icons.AutoMirrored.Filled.List
        "check-circle" -> Icons.Default.CheckCircle
        "local-shipping" -> Icons.Default.LocalShipping
        "person" -> Icons.Default.Person
        else -> Icons.Default.Info // آیکون دیفالت
    }
}


@Composable
private fun FormGroupCard(group: FormGroup, onFormClick: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(true) }
    val strings = LocalStrings.current

    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(Teal, TertiaryColor)))
                    .clickable { expanded = !expanded }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = getIconByName(group.iconName),
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = group.groupName ?: strings.otherForms,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.White
                )
            }

            // Expanded content
            if (expanded) {
                Column(modifier = Modifier.padding(8.dp)) {
                    group.forms.forEach { form ->
                        FormItemRow(form = form, onClick = { onFormClick(form.id) })
                    }
                }
            }
        }
    }
}
@Composable
private fun FormItemCard(form: Form, onClick: () -> Unit) {
    AppCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        FormItemRow(form = form, onClick = onClick)
    }
}

@Composable
private fun FormItemRow(form: Form, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp)
            .background(colors.surface, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // باکس آیکون فرم
        Surface(
            modifier = Modifier.size(48.dp),
            shape = RoundedCornerShape(12.dp),
            color = colors.primaryContainer.copy(alpha = 0.2f)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = getIconByName(form.iconName),
                    contentDescription = null,
                    tint = colors.primary
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = form.name,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = colors.outline
        )
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.error
        )
        Button(onClick = onRetry) {
            Text(strings.retry)
        }
    }
}

/* ------------------------- PREVIEWS ------------------------- */

@Preview(showBackground = true, locale = "fa")
@Composable
fun PreviewFormListContent() {
    // ایجاد داده‌های تستی برای گروه‌ها
    val mockGroups = listOf(
        FormGroup(
            groupId = 1,
            groupName = "گروه‌های اداری",
            iconName = "folder_icon", // مقدار نمونه
            forms = listOf(
                Form(
                    id = 1,
                    name = "فرم درخواست مرخصی",
                    groupId = 1,
                    groupName = "گروه‌های اداری",
                    groupShowOrder = 1,
                    groupIconName = "folder",
                    showOrderInGroup = 1,
                    isPublic = true,
                    iconName = "person",
                    isActive = true
                ),
                Form(
                    id = 2,
                    name = "فرم تسویه حساب",
                    groupId = 1,
                    groupName = "گروه‌های اداری",
                    groupShowOrder = 1,
                    groupIconName = "folder",
                    showOrderInGroup = 2,
                    isPublic = true,
                    iconName = "money",
                    isActive = true
                )
            )
        )
    )

    // ایجاد داده‌های تستی برای فرم‌های بدون گروه
    val mockUngrouped = listOf(
        Form(
            id = 3,
            name = "فرم تماس با ما",
            groupId = null,
            groupName = "",
            groupShowOrder = 0,
            groupIconName = null,
            showOrderInGroup = 0,
            isPublic = true,
            iconName = "phone",
            isActive = true
        )
    )

    RtlPreview {
        Surface {
            FormListContent(
                groups = mockGroups,
                ungroupedForms = mockUngrouped,
                onFormClick = {}
            )
        }
    }
}@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, locale = "fa")
@Composable
fun PreviewFormListScreen() {
    // حالت فرضی موفقیت با داده‌های کامل برای مدل Form
    val mockGroups = listOf(
        FormGroup(
            groupId = 1,
            groupName = "گروه مالی",
            iconName = "account_balance",
            forms = listOf(
                Form(
                    id = 10,
                    name = "فرم درخواست وام",
                    groupId = 1,
                    groupName = "گروه مالی",
                    groupShowOrder = 1,
                    groupIconName = "account_balance",
                    showOrderInGroup = 1,
                    isPublic = true,
                    iconName = "request_quote",
                    isActive = true
                ),
                Form(
                    id = 11,
                    name = "فرم گزارش هزینه",
                    groupId = 1,
                    groupName = "گروه مالی",
                    groupShowOrder = 1,
                    groupIconName = "account_balance",
                    showOrderInGroup = 2,
                    isPublic = true,
                    iconName = "receipt_long",
                    isActive = true
                )
            )
        )
    )
    val mockUngrouped = listOf<Form>()

    RtlPreview {
        Scaffold(
            topBar = {
                CustomTopAppBar(
                    title = "فرم‌ها",
                    onBackClick = {}
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                FormListContent(
                    groups = mockGroups,
                    ungroupedForms = mockUngrouped,
                    onFormClick = {}
                )
            }
        }
    }
}
