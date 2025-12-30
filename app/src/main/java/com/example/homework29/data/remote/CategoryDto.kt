package com.example.homework29.data.remote
import com.google.gson.annotations.SerializedName

data class CategoryDto(
    val id: String,
    val name: String,
    @SerializedName("children") val children: List<CategoryDto>?
)