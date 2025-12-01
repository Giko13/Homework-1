package com.homework24.data.api
import com.homework24.data.model.UserListResponse
import retrofit2.http.GET
import retrofit2.http.Query
interface UserService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int = 6
    ): UserListResponse
}