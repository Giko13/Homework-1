package com.example.homework8

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.homework8.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val userList = mutableListOf<User>()
    private var deletedUserCount = 0

    private lateinit var binding: ActivityMainBinding

    private val startAddUserActivity = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: android.content.Intent? = result.data
            val newUser = data?.getSerializableExtra(AddUserActivity.EXTRA_NEW_USER) as? User

            if (newUser != null) {
                val userExists = userList.any { it.email == newUser.email }

                if (userExists) {
                    displayMessage(getString(R.string.err_user_exists), false)
                } else {
                    userList.add(newUser)
                    displayMessage(getString(R.string.msg_user_added_success), true)
                    clearFields()
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        updateCountMessage(getString(R.string.msg_initial_app_status))
    }

    private fun setupListeners() {
        binding.btnAddUser.setOnClickListener {
            val intent = android.content.Intent(this, AddUserActivity::class.java)
            startAddUserActivity.launch(intent)
        }

        binding.btnRemoveUser.setOnClickListener { removeUser() }
        binding.btnUpdateUser.setOnClickListener { updateUser() }
    }

    private fun displayMessage(message: String, isSuccess: Boolean) {
        binding.tvMessage.text = message
        binding.tvMessage.setTextColor(if (isSuccess) Color.GREEN else Color.RED)

        binding.tvMessage.postDelayed({
            updateCountMessage(message)
        }, 1500)
    }

    private fun updateCountMessage(statusMessage: String) {
        val totalUsers = userList.size
        val countMessage = getString(R.string.status_count, totalUsers, deletedUserCount)

        if (!statusMessage.contains("successfully") && !statusMessage.contains("exists")) {
            binding.tvMessage.text = countMessage
        } else {
            binding.tvMessage.text = getString(R.string.status_combined, statusMessage, countMessage)
        }

        binding.tvMessage.setTextColor(Color.BLACK)
    }

    private fun clearFields() {
        binding.etFirstName.text.clear()
        binding.etLastName.text.clear()
        binding.etAge.text.clear()
        binding.etEmail.text.clear()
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

    private fun removeUser() {
        val emailToRemove = binding.etEmail.text.toString().trim()

        if (emailToRemove.isEmpty()) {
            displayMessage(getString(R.string.err_enter_email_to_remove), false)
            return
        }

        val initialSize = userList.size

        val wasRemoved = userList.removeAll { it.email == emailToRemove }

        if (wasRemoved) {
            deletedUserCount++
            displayMessage(getString(R.string.msg_user_deleted_success), true)
            clearFields()
        } else {
            displayMessage(getString(R.string.err_user_not_found), false)
        }
    }

    private fun updateUser() {
        val updatedData = getValidatedInput() ?: return
        val emailToUpdate = updatedData.email

        val index = userList.indexOfFirst { it.email == emailToUpdate }

        if (index != -1) {
            val updatedUser = User(
                firstName = updatedData.firstName,
                lastName = updatedData.lastName,
                age = updatedData.age,
                email = emailToUpdate
            )

            userList[index] = updatedUser

            displayMessage(getString(R.string.msg_user_updated_success), true)
            clearFields()
        } else {
            displayMessage(getString(R.string.err_user_not_found), false)
        }
    }
}