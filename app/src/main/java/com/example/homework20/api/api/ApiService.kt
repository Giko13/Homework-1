package com.example.homework20.api
import com.example.homework20.api.models.AuthRequest
import com.example.homework20.api.models.AuthResponse
import com.example.homework20.api.models.User
import com.example.homework20.api.models.UserListResponse
import com.example.homework20.api.models.ResourceListResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query
interface ApiService {
    @POST("login")
    suspend fun login(@Body request: AuthRequest): Response<AuthResponse>
    @POST("register")
    suspend fun register(@Body request: AuthRequest): Response<AuthResponse>
    @GET("users")
    suspend fun getUsers(@Query("page") page: Int = 1): Response<UserListResponse>
    @GET("unknown")
    suspend fun getResources(): Response<ResourceListResponse>
    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: Int): Response<User>
}