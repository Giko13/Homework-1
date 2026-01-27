package com.example.homework36
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import com.example.homework36.data.DestinationRepositoryImpl
import com.example.homework36.domain.use_case.GetDestinationUseCase
import com.example.homework36.ui.screen.DestinationScreen
import com.example.homework36.ui.theme.Homework36Theme
import com.example.homework36.ui.viewmodel.DestinationViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = DestinationRepositoryImpl()
        val useCase = GetDestinationUseCase(repository)
        val viewModel = DestinationViewModel(useCase)
        setContent {
            Homework36Theme(darkTheme = isSystemInDarkTheme()) {
                DestinationScreen(viewModel)
            }
        }
    }
}