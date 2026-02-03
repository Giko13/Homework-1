package com.example.homework38

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.homework38.data.repository.FakeFieldsRepository
import com.example.homework38.presentation.registration.RegistrationScreen
import com.example.homework38.presentation.registration.RegistrationViewModel
import com.example.homework38.ui.theme.Homework38Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Homework38Theme {
                val repository = FakeFieldsRepository()
                val viewModel = RegistrationViewModel(repository)
                RegistrationScreen(
                    viewModel = viewModel,
                    getIconResource = ::getIconResource
                )
            }
        }
    }

    private fun getIconResource(iconName: String): Int? {
        return when (iconName) {
            "icon_person" -> R.drawable.ic_person
            "icon_email" -> R.drawable.ic_email
            "icon_phone" -> R.drawable.ic_phone
            "icon_birthday" -> R.drawable.ic_birthday
            "icon_gender" -> R.drawable.ic_gender
            "icon_pin" -> R.drawable.ic_pin
            else -> null
        }
    }
}
