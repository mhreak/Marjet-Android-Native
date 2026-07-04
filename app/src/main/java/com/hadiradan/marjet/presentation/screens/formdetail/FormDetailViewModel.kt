package com.hadiradan.marjet.presentation.screens.formdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hadiradan.marjet.data.remote.common.ErrorHandler
import com.hadiradan.marjet.domain.model.form.FormSection
import com.hadiradan.marjet.domain.usecase.forms.FormValidator
import com.hadiradan.marjet.domain.usecase.forms.GetFormDetailUseCase
import com.hadiradan.marjet.domain.usecase.forms.SubmitFormUseCase
import com.hadiradan.marjet.presentation.models.FormDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.hadiradan.marjet.presentation.models.SubmitState

@HiltViewModel
class FormDetailViewModel @Inject constructor(
    private val getFormDetailUseCase: GetFormDetailUseCase,
    private val submitFormUseCase: SubmitFormUseCase,

    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val formId: Int = checkNotNull(savedStateHandle["formId"])

    private val _uiState = MutableStateFlow<FormDetailUiState>(FormDetailUiState.Loading)
    val uiState: StateFlow<FormDetailUiState> = _uiState.asStateFlow()

    init {
        loadFormDetail()
    }

    fun loadFormDetail() {
        viewModelScope.launch {
            _uiState.value = FormDetailUiState.Loading
            getFormDetailUseCase(formId)
                .onSuccess { detail ->
                    _uiState.value = FormDetailUiState.Success(formDetail = detail)
                }
                .onFailure { error ->
                    _uiState.value = FormDetailUiState.Error(
                        error.message ?: "خطا در دریافت جزئیات فرم"
                    )
                }
        }
    }

    fun onFieldValueChanged(fieldId: Int, value: String) {
        val current = _uiState.value as? FormDetailUiState.Success ?: return
        _uiState.value = current.copy(
            fieldValues = current.fieldValues + (fieldId to value),
            // خطای این فیلد رو فوری پاک کن (real-time feedback)
            fieldErrors = current.fieldErrors - fieldId
        )
    }

    fun goToNextStep() {
        val current = _uiState.value as? FormDetailUiState.Success ?: return

        // validate مرحله فعلی
        val currentSections = getCurrentSections(current)
        val errors = FormValidator.validateSections(currentSections, current.fieldValues)

        if (errors.isNotEmpty()) {
            // خطاها رو نشون بده، جایی نرو
            _uiState.value = current.copy(fieldErrors = errors)
            return
        }

        val maxStep = current.formDetail.steps.size - 1
        if (current.currentStepIndex < maxStep) {
            _uiState.value = current.copy(
                currentStepIndex = current.currentStepIndex + 1,
                fieldErrors = emptyMap()
            )
        }
    }

    fun goToPreviousStep() {
        val current = _uiState.value as? FormDetailUiState.Success ?: return
        if (current.currentStepIndex > 0) {
            _uiState.value = current.copy(
                currentStepIndex = current.currentStepIndex - 1,
                fieldErrors = emptyMap()
            )
        }
    }

/*    fun onSubmit() {
        val current = _uiState.value as? FormDetailUiState.Success ?: return

        val sectionsToValidate = getCurrentSections(current)
        val errors = FormValidator.validateSections(sectionsToValidate, current.fieldValues)

        if (errors.isNotEmpty()) {
            _uiState.value = current.copy(fieldErrors = errors)
            return
        }

        // TODO: ارسال داده به سرور
    }*/

    fun onSubmit() {
        val current = _uiState.value as? FormDetailUiState.Success ?: return

        val sectionsToValidate = getCurrentSections(current)
        val errors = FormValidator.validateSections(sectionsToValidate, current.fieldValues)

        if (errors.isNotEmpty()) {
            _uiState.value = current.copy(fieldErrors = errors)
            return
        }

        viewModelScope.launch {
            _uiState.value = current.copy(submitState = SubmitState.Loading)

            submitFormUseCase(
                formId = current.formDetail.id,
                fieldValues = current.fieldValues
            ).onSuccess { result ->
                _uiState.value = (_uiState.value as? FormDetailUiState.Success)?.copy(
                    submitState = SubmitState.Success(result.message)
                ) ?: _uiState.value
            }.onFailure { error ->
                val message = ErrorHandler.getUserFriendlyMessage(error)
                _uiState.value = (_uiState.value as? FormDetailUiState.Success)?.copy(
                    submitState = SubmitState.Error(message)
                ) ?: _uiState.value
            }
        }
    }

    fun resetSubmitState() {
        val current = _uiState.value as? FormDetailUiState.Success ?: return
        _uiState.value = current.copy(submitState = SubmitState.Idle)
    }

    private fun getCurrentSections(state: FormDetailUiState.Success): List<FormSection> {
        val detail = state.formDetail
        return if (detail.steps.isNotEmpty()) {
            detail.steps.getOrNull(state.currentStepIndex)?.sections ?: emptyList()
        } else {
            detail.sections
        }
    }
}