package com.example.homework20.api.models
import com.google.gson.annotations.SerializedName
data class AuthResponse(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("token")
    val token: String? = null,
    @SerializedName("error")
    val error: String? = null
)