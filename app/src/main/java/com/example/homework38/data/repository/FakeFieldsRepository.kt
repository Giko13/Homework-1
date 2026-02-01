package com.example.homework38.data.repository
import com.example.homework38.data.model.Field
import com.example.homework38.domain.repository.FieldsRepository

class FakeFieldsRepository : FieldsRepository {
    override suspend fun getFields(): List<List<Field>> {
        return listOf(
            listOf(
                Field(1, "Username", "input", "text", true, true, "icon_person"),
                Field(2, "Email", "input", "email", true, true, "icon_email"),
                Field(3, "Phone", "input", "number", true, true, "icon_phone")
            ),
            listOf(
                Field(4, "Full Name", "input", "text", true, true, "icon_person"),
                Field(89, "Birthday", "chooser", null, false, true, "icon_birthday"),
                Field(898, "Gender", "chooser", null, false, true, "icon_gender")
            ),
            listOf(
                Field(5, "PIN", "input", "password", true, true, "icon_pin"),
                Field(6, "CONFIRM PIN", "input", "password", true, true, "icon_pin")
            )
        )
    }
}
