package com.example.homework20

import com.example.homework20.api.RetrofitInstance
import com.example.homework20.api.models.AuthRequest

class AuthRepository {

    private val authService = RetrofitInstance.authService    suspend fun login(request: AuthRequest) = authService.loginUser(request)

    suspend fun register(request: AuthRequest) = authService.registerUser(request)
}
