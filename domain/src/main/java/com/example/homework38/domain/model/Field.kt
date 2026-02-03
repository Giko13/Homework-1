package com.example.homework38.domain.model

data class Field(
    val fieldId: Int,
    val hint: String,
    val fieldType: String,
    val keyboard: String?,
    val required: Boolean,
    val isActive: Boolean,
    val icon: String
)
