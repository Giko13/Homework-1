package com.example.homework29.data.remote
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface CategoryService {
    @GET("v1/0c08be03-49c2-493b-951c-6ba8a397dc72")
    suspend fun getCategories(): List<CategoryDto>
}
object RetrofitClient {
    private const val BASE_URL = "https://mocki.io/"
    val service: CategoryService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CategoryService::class.java)
    }
}