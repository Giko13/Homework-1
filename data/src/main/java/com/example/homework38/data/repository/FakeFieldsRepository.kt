package com.example.homework38.data.repository

import com.example.homework38.data.mapper.toDomain
import com.example.homework38.data.model.FieldDto
import com.example.homework38.domain.model.Field
import com.example.homework38.domain.repository.FieldsRepository

class FakeFieldsRepository : FieldsRepository {
    override suspend fun getFields(): List<List<Field>> {
        return listOf(
            listOf(
                FieldDto(1, "Username", "input", "text", true, true, "icon_person"),
                FieldDto(2, "Email", "input", "email", true, true, "icon_email"),
                FieldDto(3, "Phone", "input", "number", true, true, "icon_phone")
            ),
            listOf(
                FieldDto(4, "Full Name", "input", "text", true, true, "icon_person"),
                FieldDto(89, "Birthday", "chooser", null, false, true, "icon_birthday"),
                FieldDto(898, "Gender", "chooser", null, false, true, "icon_gender")
            ),
            listOf(
                FieldDto(5, "PIN", "input", "password", true, true, "icon_pin"),
                FieldDto(6, "CONFIRM PIN", "input", "password", true, true, "icon_pin")
            )
        ).map { list -> list.map { it.toDomain() } }
    }
}
