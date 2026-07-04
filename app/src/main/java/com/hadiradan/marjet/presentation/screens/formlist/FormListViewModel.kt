package com.hadiradan.marjet.presentation.screens.formlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hadiradan.marjet.domain.usecase.forms.GetActiveFormsUseCase
import com.hadiradan.marjet.presentation.models.FormGroup
import com.hadiradan.marjet.presentation.models.FormListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormListViewModel @Inject constructor(
    private val getActiveFormsUseCase: GetActiveFormsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<FormListUiState>(FormListUiState.Loading)
    val uiState: StateFlow<FormListUiState> = _uiState.asStateFlow()

    init {
        loadForms()
    }

    fun loadForms() {
        viewModelScope.launch {
            _uiState.value = FormListUiState.Loading
            getActiveFormsUseCase()
                .onSuccess { forms ->
                    val grouped = forms
                        .filter { it.groupId != null }
                        .groupBy { it.groupId!! }
                        .map { (_, groupForms) ->
                            val first = groupForms.first()
                            FormGroup(
                                groupId = first.groupId!!,
                                groupName = first.groupName,
                                iconName = first.groupIconName,
//                                forms = groupForms
                                forms = groupForms.sortedBy { it.showOrderInGroup }
                            )
                        }
                        .sortedBy { it.forms.first().groupShowOrder }

                    val ungrouped = forms.filter { it.groupId == null }

                    val finalGroups = if (ungrouped.isNotEmpty()) {
                        val otherFormsGroup = FormGroup(
                            groupId = -1, // ID اختصاصی برای سایر فرم‌ها
                            groupName = "سایر فرم‌ها",
                            iconName = "list", // آیکون پیش‌فرض برای سایر
                            forms = ungrouped
                        )
                        grouped + otherFormsGroup
                    } else {
                        grouped
                    }

                    _uiState.value = FormListUiState.Success(
                        groups = finalGroups,
                        ungroupedForms = emptyList()
                    )
                }
                .onFailure { error ->
                    _uiState.value = FormListUiState.Error(
                        error.message ?: "خطا در دریافت فرم‌ها"
                    )
                }
        }
    }
}
