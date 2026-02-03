package com.example.homework38.domain.repository

import com.example.homework38.domain.model.Field

interface FieldsRepository {
    suspend fun getFields(): List<List<Field>>
}
