package com.example.homework7.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.homework7.R

class RegisterStep1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_step1)

        val emailEditText: EditText = findViewById(R.id.edit_text_email)
        val passwordEditText: EditText = findViewById(R.id.edit_text_password)
        val nextButton: Button = findViewById(R.id.button_next)

        nextButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            val intent = Intent(this, RegisterStep2Activity::class.java)

            intent.putExtra("EXTRA_EMAIL", email)
            intent.putExtra("EXTRA_PASSWORD", password)
            startActivity(intent)
        }
    }
}