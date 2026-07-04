package com.hadiradan.marjet.presentation.screens.formdetail

import LocalStrings
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hadiradan.marjet.domain.model.form.FormDetail
import com.hadiradan.marjet.domain.model.form.FormSection
import com.hadiradan.marjet.domain.model.form.FormStep
import com.hadiradan.marjet.presentation.components.form.DynamicFormField
import com.hadiradan.marjet.presentation.models.FormDetailUiState

import androidx.compose.ui.tooling.preview.Preview
import com.hadiradan.marjet.presentation.components.common.CustomTopAppBar
import com.hadiradan.marjet.presentation.components.RtlPreview
import com.hadiradan.marjet.presentation.components.common.AppCard
import com.hadiradan.marjet.presentation.components.common.AppMessageBanner
import com.hadiradan.marjet.presentation.components.common.BannerMessage
import com.hadiradan.marjet.presentation.components.common.BannerType
import com.hadiradan.marjet.presentation.components.form.StepIndicator
import com.hadiradan.marjet.presentation.components.form.dynamic_fields.SectionMessageBanner
import com.hadiradan.marjet.presentation.models.SubmitState
import com.hadiradan.marjet.presentation.theme.BackgroundEnd
import com.hadiradan.marjet.presentation.theme.BackgroundStart
import kotlinx.coroutines.delay
import com.hadiradan.marjet.presentation.theme.AppTheme.colors



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDetailScreen(
    onNavigateBack: () -> Unit,
    viewModel: FormDetailViewModel = hiltViewModel()
) {
    val strings = LocalStrings.current
    val uiState by viewModel.uiState.collectAsState()
    var banner by remember { mutableStateOf<BannerMessage?>(null) }

    // هندل کردن submitState
    val submitState = (uiState as? FormDetailUiState.Success)?.submitState
    LaunchedEffect(submitState) {
        when (submitState) {
            is SubmitState.Success -> {
                banner = BannerMessage(
                    message = submitState.message ?: strings.submitSuccessMessage,
                    type = BannerType.SUCCESS,
                )
                delay(1000L)
                onNavigateBack()
                viewModel.resetSubmitState()
            }
            is SubmitState.Error -> {
                banner = BannerMessage(
                    message = submitState.message,
                    type = BannerType.ERROR
                )
                viewModel.resetSubmitState()
            }
            else -> Unit
        }
    }
    Scaffold(
        topBar = {
            val title = (uiState as? FormDetailUiState.Success)
                ?.formDetail?.name ?: strings.form
            CustomTopAppBar(title, onNavigateBack)
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is FormDetailUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is FormDetailUiState.Error -> {
                    ErrorContent(
                        message = state.message,
                        onRetry = { viewModel.loadFormDetail() },
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is FormDetailUiState.Success -> {
                    FormDetailContent(
                        state = state,
                        onFieldValueChanged = viewModel::onFieldValueChanged,
                        onNextStep = viewModel::goToNextStep,
                        onPreviousStep = viewModel::goToPreviousStep,
                        onSubmit = viewModel::onSubmit,
                        onResetSubmitState = viewModel::resetSubmitState

                    )
                    // loading overlay
                    if (state.submitState is SubmitState.Loading) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.3f)),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
            AppMessageBanner(
                banner = banner,
                onDismiss = { banner = null },
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}

@Composable
private fun FormDetailContent(
    state: FormDetailUiState.Success,
    onFieldValueChanged: (Int, String) -> Unit,
    onNextStep: () -> Unit,
    onPreviousStep: () -> Unit,
    onSubmit: () -> Unit,
    onResetSubmitState: () -> Unit

) {
    val detail = state.formDetail
    val isMultiStep = detail.steps.isNotEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        if (isMultiStep) {
            StepIndicator(
                steps = detail.steps,
                currentIndex = state.currentStepIndex,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        // Determine which sections to show
        val sectionsToShow: List<FormSection> = if (isMultiStep) {
            detail.steps
                .getOrNull(state.currentStepIndex)
                ?.sections ?: emptyList()
        } else {
            // No steps — show all sections directly
            detail.sections
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(sectionsToShow, key = { it.id }) { section ->
                SectionCard(
                    section = section,
                    fieldValues = state.fieldValues,
                    fieldErrors = state.fieldErrors,
                    onFieldValueChanged = onFieldValueChanged
                )
            }
        }

        // Navigation buttons
        NavigationBar(
            isMultiStep = isMultiStep,
            currentStepIndex = state.currentStepIndex,
            totalSteps = detail.steps.size,
            onPreviousStep = onPreviousStep,
            onNextStep = onNextStep,
            onSubmit = onSubmit
        )
    }
}


@Composable
private fun SectionCard(
    section: FormSection,
    fieldValues: Map<Int, String>,
    fieldErrors: Map<Int, String>,
    onFieldValueChanged: (Int, String) -> Unit
) {

    val gradientColors: List<Color> = listOf(
        BackgroundStart, BackgroundEnd
    )
    val brush = Brush.linearGradient(
        colors = gradientColors,
        start = Offset(0f, 0f),
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    AppCard(
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth(),

        shape = RoundedCornerShape(32.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (section.title.isNotBlank()) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.onSurface
                )
                HorizontalDivider()
            }

            // ── نمایش پیام‌های section ──
            section.sectionMessages.forEach { sectionMessage ->
                SectionMessageBanner(sectionMessage)
            }

            section.fields.forEach { field ->
                DynamicFormField(
                    field = field,
                    value = fieldValues[field.id] ?: "",
                    error = fieldErrors[field.id],
                    onValueChange = { onFieldValueChanged(field.id, it) }
                )
            }
        }
    }
}

@Composable
private fun NavigationBar(
    isMultiStep: Boolean,
    currentStepIndex: Int,
    totalSteps: Int,
    onPreviousStep: () -> Unit,
    onNextStep: () -> Unit,
    onSubmit: () -> Unit
) {
    val strings = LocalStrings.current
    val isLastStep = !isMultiStep || currentStepIndex == totalSteps - 1

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        if (isMultiStep && currentStepIndex > 0) {
            NavigationButton(
                text = "مرحله قبل",
                icon = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                onClick = onPreviousStep,
                isRightSide = true,
                isPrimary = false
            )
        } else {
            Spacer(modifier = Modifier.width(1.dp))
        }

        NavigationButton(
            text = if (isLastStep) strings.submitForm else strings.nextStep,
            icon = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            onClick = if (isLastStep) onSubmit else onNextStep,
            isRightSide = false,
            isPrimary = true
        )
    }
}

@Composable
fun NavigationButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    isRightSide: Boolean,
    isPrimary: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val baseColor = if (isPrimary) colors.surface
    else colors.surfaceVariant

    val backgroundColor = if (isPressed) baseColor.copy(alpha = 0.7f) else baseColor

    Row(
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(36.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 24.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isRightSide) {
            Icon(icon, null, modifier = Modifier.size(20.dp), tint = colors.onSurface)
        }

        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 8.dp),
            color = Color.White
        )

        if (!isRightSide) {
            Icon(icon, null, modifier = Modifier.size(20.dp), tint = colors.onSurface)
        }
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


@Preview(showBackground = true, locale = "fa")
@Composable
fun PreviewFormDetailContent() {
    RtlPreview {
        val mockSections = listOf(
            FormSection(
                id = 1,
                stepId = 1,
                title = "مشخصات فردی",
                showOrder = 1,
                isActive = true,
                fields = emptyList(), // یا mockFields
                sectionMessages = emptyList()
            )
        )

        val mockSteps = listOf(
            FormStep(
                id = 1,
                formId = 1,
                title = "اطلاعات شخصی",
                iconName = "person",
                showOrder = 1,
                isActive = true,
                sections = mockSections
            ),
            FormStep(
                id = 2,
                formId = 1,
                title = "اطلاعات تماس",
                iconName = "phone",
                showOrder = 2,
                isActive = true,
                sections = emptyList()
            ),
            FormStep(
                id = 3,
                formId = 1,
                title = "تایید نهایی",
                iconName = "check",
                showOrder = 3,
                isActive = true,
                sections = emptyList()
            )
        )

        val mockState = FormDetailUiState.Success(
            formDetail = FormDetail(
                id = 1,
                name = "فرم ثبت‌نام",
                steps = mockSteps,
                sections = emptyList(), // چون استپ داریم، معمولاً این خالی است
                groupId = 1,
                groupName = "عمومی",
                isPublic = true,
                iconName = "form_icon",
                isActive = true
            ),
            currentStepIndex = 0,
            fieldValues = mapOf(),
            fieldErrors = mapOf()
        )

        FormDetailContent(
            state = mockState,
            onFieldValueChanged = { _, _ -> },
            onNextStep = {},
            onPreviousStep = {},
            onSubmit = {},
            onResetSubmitState = {}

        )
    }
}
