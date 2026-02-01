package com.example.homework38
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.homework38.presentation.registration.RegistrationScreen
import com.example.homework38.ui.theme.Homework38Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Homework38Theme {
                RegistrationScreen()
            }
        }
    }
}
