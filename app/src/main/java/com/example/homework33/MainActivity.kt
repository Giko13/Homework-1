package com.example.homework33

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.homework33.ui.navigation.AppNavGraph
import com.example.homework33.ui.theme.Homework33Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // საშუალებას აძლევს UI-ს გაიშალოს მთელ ეკრანზე (სტატუს ბარის ქვეშაც)
        enableEdgeToEdge()

        setContent {
            Homework33Theme {
                // აქ ვიძახებთ ნავიგაციას, რომელიც მართავს 4-ვე ეკრანს
                AppNavGraph()
            }
        }
    }
}