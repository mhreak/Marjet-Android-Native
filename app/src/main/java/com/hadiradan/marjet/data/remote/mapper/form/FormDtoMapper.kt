package com.hadiradan.marjet.data.remote.mapper.form

import com.hadiradan.marjet.data.remote.dto.form.FormDetailDto
import com.hadiradan.marjet.data.remote.dto.form.FormFieldDto
import com.hadiradan.marjet.data.remote.dto.form.FormListItemDto
import com.hadiradan.marjet.data.remote.dto.form.FormSectionDto
import com.hadiradan.marjet.data.remote.dto.form.FormStepDto
import com.hadiradan.marjet.data.remote.dto.form.SectionMessageDto
import com.hadiradan.marjet.domain.model.form.FieldType
import com.hadiradan.marjet.domain.model.form.Form
import com.hadiradan.marjet.domain.model.form.FormDetail
import com.hadiradan.marjet.domain.model.form.FormField
import com.hadiradan.marjet.domain.model.form.FormSection
import com.hadiradan.marjet.domain.model.form.FormStep
import com.hadiradan.marjet.domain.model.form.SectionMessage

fun FormFieldDto.toDomain(): FormField = FormField(
    id = formFieldId,
    sectionId = formStepSectionId,
    name = fieldName,
    type = FieldType.fromId(fieldType),
    dependsToId = dependsToId,
    defaultValue = defaultValue,
    minValue = minValue,
    maxValue = maxValue,
    message = message,
    setting = setting,
    isRequired = isRequired,
    showOrder = showOrder,
    isActive = active
)

fun FormSectionDto.toDomain(): FormSection = FormSection(
    id = formStepSectionId,
    stepId = formStepId,
    title = title,
    showOrder = showOrder,
    isActive = active,
    fields = formFieldList
        .orEmpty()
        .filter { it.active }
        .sortedBy { it.showOrder }
        .map { it.toDomain() },
    sectionMessages = sectionMessageList.orEmpty().map { it.toDomain() }
)

fun FormStepDto.toDomain(): FormStep = FormStep(
    id = formStepId,
    formId = formId,
    title = title,
    iconName = iconName,
    showOrder = showOrder,
    isActive = active,
    sections = stepSectionList
        .orEmpty()
        .filter { it.active }
        .sortedBy { it.showOrder }
        .map { it.toDomain() }
)

fun FormDetailDto.toDomain(): FormDetail = FormDetail(
    id = formId,
    name = formName,
    groupId = formGroupId,
    groupName = formGroupName.orEmpty(),
    isPublic = publicOrPrivate,
    iconName = iconName,
    isActive = active,
    steps = formStepList
        .orEmpty()
        .filter { it.active }
        .sortedBy { it.showOrder }
        .map { it.toDomain() },
    sections = formStepList
        .orEmpty()
        .filter { it.active }
        .sortedBy { it.showOrder }
        .flatMap { step ->
            step.stepSectionList
                .orEmpty()
                .filter { it.active }
                .sortedBy { it.showOrder }
                .map { it.toDomain() }
        }
)

fun FormListItemDto.toDomain(): Form = Form(
    id = formId,
    name = formName,
    groupId = formGroupId,
    groupName = formGroupName.orEmpty(),
    groupShowOrder = formGroupShowOrder,
    groupIconName = formGroupIconName,
    showOrderInGroup = showOrderInGroup,
    isPublic = publicOrPrivate,
    iconName = iconName,
    isActive = active
)
fun SectionMessageDto.toDomain(): SectionMessage = SectionMessage(
    message = message,
    type = type
)