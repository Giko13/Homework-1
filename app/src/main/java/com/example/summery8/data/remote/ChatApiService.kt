package com.example.summery8.data.remote
import retrofit2.http.GET

interface ChatApiService {
    @GET("v1/d7d9436b-21c5-43f7-82f9-2334163351cf")
    suspend fun getChats(): List<ChatUserDto>
    companion object {
        const val BASE_URL = "https://mocki.io/"
    }
}