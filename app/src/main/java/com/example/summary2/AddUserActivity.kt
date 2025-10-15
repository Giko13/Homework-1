package com.example.summary2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.summary2.databinding.ActivityAddUserBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddUserBinding
    companion object {
        const val EXTRA_NEW_USER = "new_user_data"
        const val DATE_FORMAT = "dd MM yyyy"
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
    private fun isBirthDayValid(date: String): Boolean {
        return try {
            val formatter = SimpleDateFormat(DATE_FORMAT, Locale.getDefault())
            formatter.isLenient = false
            formatter.parse(date)
            true
        } catch (e: Exception) {
            false
        }
    }
    private fun generateDefaultDesc(): String {
        val currentDate = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault()).format(Date())
        return "მონაცემები დაემატა $currentDate თარიღით"
    }
    private fun getValidatedInput(): User? {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val birthDay = binding.etBirthDay.text.toString().trim()
        val address = binding.etAddress.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()

        if (firstName.isEmpty() || lastName.isEmpty() || birthDay.isEmpty() || address.isEmpty() || email.isEmpty()) {
            displayMessage(getString(R.string.err_fill_all_fields), false)
            return null
        }
        if (!isBirthDayValid(birthDay)) {
            displayMessage(getString(R.string.err_birth_day_invalid), false)
            return null
        }
        if (!email.contains("@")) {
            displayMessage(getString(R.string.err_email_invalid), false)
            return null
        }

        val desc = generateDefaultDesc()

        return User(
            id = 0,
            firstName = firstName,
            lastName = lastName,
            birthDay = birthDay,
            address = address,
            email = email,
            desc = desc
        )
    }
    private fun confirmAdd() {
        val newUser = getValidatedInput()

        newUser?.let { user ->
            val resultIntent = Intent().apply {
                putExtra(MainActivity.EXTRA_NEW_USER, user)
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}