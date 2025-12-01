package com.homework24.data.api
import com.homework24.data.model.LoginRequest
import com.homework24.data.model.LoginResponse
import com.homework24.data.model.RegisterRequest
import com.homework24.data.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
interface AuthService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
    @POST("register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>
}