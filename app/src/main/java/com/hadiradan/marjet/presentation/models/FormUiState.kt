package com.hadiradan.marjet.presentation.models

import com.hadiradan.marjet.domain.model.form.Form
import com.hadiradan.marjet.domain.model.form.FormDetail

sealed interface FormListUiState {
    data object Loading : FormListUiState
    data class Success(
        val groups: List<FormGroup>,
        val ungroupedForms: List<Form>
    ) : FormListUiState
    data class Error(val message: String) : FormListUiState
}

data class FormGroup(
    val groupId: Int,
    val groupName: String,
    val iconName: String?,
    val forms: List<Form>
)

sealed interface FormDetailUiState {
    data object Loading : FormDetailUiState
    data class Success(
        val formDetail: FormDetail,
        val currentStepIndex: Int = 0,
        val fieldValues: Map<Int, String> = emptyMap(),
        val fieldErrors: Map<Int, String> = emptyMap(),
        val submitState: SubmitState = SubmitState.Idle
    ) : FormDetailUiState
    data class Error(val message: String) : FormDetailUiState
}

sealed interface SubmitState {
    data object Idle : SubmitState
    data object Loading : SubmitState
    data class Success(val message: String?) : SubmitState
    data class Error(val message: String) : SubmitState
}