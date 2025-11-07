package com.example.summary4.model
import com.google.gson.annotations.SerializedName
data class FormField(
    @SerializedName("field_id")
    val fieldId: Int,
    @SerializedName("hint")
    val hint: String,
    @SerializedName("field_type")
    val fieldType: String,
    @SerializedName("keyboard")
    val keyboardType: String?,
    @SerializedName("required")
    val isRequired: Boolean,
    @SerializedName("is_active")
    val isActive: Boolean,
    @SerializedName("options")
    val options: List<String>?
)