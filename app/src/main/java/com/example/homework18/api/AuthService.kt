package com.example.homework18.api
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import com.example.homework18.models.AuthRequest
import com.example.homework18.models.AuthSuccessResponse

interface AuthService {
    @POST("api/login")
    suspend fun loginUser(@Body request: AuthRequest): Response<AuthSuccessResponse>
    @POST("api/register")
    suspend fun registerUser(@Body request: AuthRequest): Response<AuthSuccessResponse>
}