package com.example.homework7.ui.login // თქვენი პაკეტის სახელი

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.homework7.R

class RegisterStep2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_step2)

        val email = intent.getStringExtra("EXTRA_EMAIL")
        val password = intent.getStringExtra("EXTRA_PASSWORD")

        val usernameEditText: EditText = findViewById(R.id.edit_text_username)
        val signUpButton: Button = findViewById(R.id.button_sign_up)

        signUpButton.setOnClickListener {
            val username = usernameEditText.text.toString()

            val finalMessage = """
                რეგისტრაცია წარმატებით დასრულდა!
                Email: $email
                Password: $password
                Username: $username
            """.trimIndent()

            Toast.makeText(this, finalMessage, Toast.LENGTH_LONG).show()
        }
    }
}