package com.example.homework20.api.models
import com.google.gson.annotations.SerializedName
data class ResourceData(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("year")
    val year: Int? = null,
    @SerializedName("color")
    val color: String? = null,
    @SerializedName("pantone_value")
    val pantoneValue: String? = null
)