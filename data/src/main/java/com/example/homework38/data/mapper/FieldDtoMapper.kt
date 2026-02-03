package com.example.homework38.data.mapper

import com.example.homework38.data.model.FieldDto
import com.example.homework38.domain.model.Field

fun FieldDto.toDomain(): Field {
    return Field(
        fieldId = fieldId,
        hint = hint,
        fieldType = fieldType,
        keyboard = keyboard,
        required = required,
        isActive = isActive,
        icon = icon
    )
}
