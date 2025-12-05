package com.homework27.data.remote.api
import com.homework27.data.remote.dto.UserDto
import retrofit2.http.GET

interface UserApi {
    @GET("v1/3668d139-e182-4fe2-b909-6259524117cb")
    suspend fun getUsers(): List<UserDto>
}
