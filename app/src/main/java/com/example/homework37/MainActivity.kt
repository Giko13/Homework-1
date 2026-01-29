package com.example.homework37
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import com.example.homework37.data.remote.RetrofitClient
import com.example.homework37.data.repository.PostRepositoryImpl
import com.example.homework37.domain.usecase.GetPostsUseCase
import com.example.homework37.domain.usecase.GetStoriesUseCase
import com.example.homework37.presentation.navigation.NavGraph
import com.example.homework37.presentation.screen.home.HomeViewModel
import com.example.homework37.ui.theme.Homework37Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val apiService = RetrofitClient.apiService
        val repository = PostRepositoryImpl(apiService)
        val getPostsUseCase = GetPostsUseCase(repository)
        val getStoriesUseCase = GetStoriesUseCase(repository)
        val viewModel = HomeViewModel(getPostsUseCase, getStoriesUseCase)

        setContent {
            Homework37Theme(isDarkTheme = isSystemInDarkTheme()) {
                NavGraph(viewModel = viewModel)
            }
        }
    }
}