package com.example.homework8

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework8.databinding.ActivityAddUserBinding

class AddUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddUserBinding

    companion object {
        const val EXTRA_NEW_USER = "new_user_data"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListener()
    }
    private fun setupListener() {
        binding.btnConfirmAdd.setOnClickListener { confirmAdd() }
    }
    private fun displayMessage(message: String, isSuccess: Boolean) {
        binding.tvMessage.text = message
        binding.tvMessage.setTextColor(if (isSuccess) resources.getColor(android.R.color.holo_green_dark, theme) else resources.getColor(android.R.color.holo_red_dark, theme))
    }
    private fun getValidatedInput(): User? {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val ageText = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()

        if (firstName.isEmpty() || lastName.isEmpty() || ageText.isEmpty() || email.isEmpty()) {
            displayMessage(getString(R.string.err_fill_all_fields), false)
            return null
        }
        val age = ageText.toIntOrNull()
        if (age == null || age <= 0) {
            displayMessage(getString(R.string.err_age_invalid), false)
            return null
        }
        return User(firstName, lastName, age, email)
    }
    private fun confirmAdd() {
        val newUser = getValidatedInput()

        if (newUser != null) {
            val resultIntent = Intent().apply {
                putExtra(EXTRA_NEW_USER, newUser)
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}