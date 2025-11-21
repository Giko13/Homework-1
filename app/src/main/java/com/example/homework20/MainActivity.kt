package com.example.homework20

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.homework20.di.ServiceLocator

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ServiceLocator.initializeTokenManager(applicationContext)
    }
}
