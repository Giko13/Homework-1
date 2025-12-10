package com.example.homework28
import android.app.Application
import com.example.homework28.data.network.RetrofitClient
import com.example.homework28.data.repository.AppRepository

class MainApplication : Application() {
    val apiService by lazy { RetrofitClient.apiService }
    val repository by lazy { AppRepository(apiService) }
}