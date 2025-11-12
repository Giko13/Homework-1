package com.example.homework18.models
data class AuthRequest(
    val email: String,
    val password: String
)
data class AuthSuccessResponse(
    val token: String
)
data class AuthErrorResponse(
    val error: String
)