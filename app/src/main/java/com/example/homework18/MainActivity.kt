package com.example.homework18
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.homework18.R
import com.example.homework18.api.RetrofitClient
import com.example.homework18.fragments.WelcomeFragment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        RetrofitClient.initialize(applicationContext)
        CoroutineScope(Dispatchers.IO).launch {
            RetrofitClient.authService
        }
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, WelcomeFragment())
                .commit()
        }
    }
}