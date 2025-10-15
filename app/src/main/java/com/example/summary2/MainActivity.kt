package com.example.summary2

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.summary2.databinding.ActivityMainBinding
import java.io.Serializable
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val userList = mutableListOf(
        User(
            id = 1,
            firstName = "გრიშა",
            lastName = "ონიანი",
            birthDay = "24 10 1980",
            address = "სტალინის სახლმუზეუმი",
            email = "grisha@mail.ru",
        ),
        User(
            id = 2,
            firstName = "Jemal",
            lastName = "Kakauridze",
            birthDay = "26 08 2024",
            address = "თბილისი ლილოს მიტოვებული ქარხანა",
            email = "jemal@gmail.com",
        ),
        User(
            id = 3,
            firstName = "Omger",
            lastName = "Kakauridze",
            birthDay = "24 08 2024",
            address = "თბილისი, ასათიანი 18",
            email = "omger@gmail.com",
        ),
        User(
            id = 4,
            firstName = "ბორის",
            lastName = "გარუჩავა",
            birthDay = "11 06 2024",
            address = "თბილისი, იაშვილი 14",
            email = ""
        ),
        User(
            id = 5,
            firstName = "აბთო",
            lastName = "სიხარულიძე",
            birthDay = "13 03 2024",
            address = "ფოთი",
            email = "tebzi@gmail.com",
            desc = null
        )
    )
    private var deletedUserCount = 0
    private var nextUserId = userList.maxOfOrNull { it.id }?.plus(1) ?: 6

    private lateinit var binding: ActivityMainBinding

    companion object {
        const val EXTRA_NEW_USER = "new_user_data"
        const val DATE_FORMAT = "dd MM yyyy"
        const val USER_LIST_KEY = "USER_LIST"
    }

    private val startAddUserActivity = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val newUser = result.data?.getSerializableExtra(EXTRA_NEW_USER) as? User

            newUser?.let {
                val userExists = userList.any { user -> user.email == it.email }

                if (userExists) {
                    displayMessage(getString(R.string.err_user_exists), false)
                } else {
                    userList.add(it.copy(id = nextUserId++))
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
            val intent = Intent(this, AddUserActivity::class.java)
            startAddUserActivity.launch(intent)
        }

        binding.btnRemoveUser.setOnClickListener { removeUser() }
        binding.btnUpdateUser.setOnClickListener { updateUser() }
        binding.btnViewUserList.setOnClickListener { viewUserList() }
    }

    private fun viewUserList() {
        val intent = Intent(this, UserListActivity::class.java).apply {
            putExtra(USER_LIST_KEY, userList as Serializable)
        }
        startActivity(intent)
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

        if (!statusMessage.contains("successfully") && !statusMessage.contains("exists") && !statusMessage.contains("not found")) {
            binding.tvMessage.text = countMessage
        } else {
            binding.tvMessage.text = getString(R.string.status_combined, statusMessage, countMessage)
        }

        binding.tvMessage.setTextColor(Color.BLACK)
    }
    private fun clearFields() {
        with(binding) {
            etFirstName.text.clear()
            etLastName.text.clear()
            etBirthDay.text.clear()
            etAddress.text.clear()
            etEmail.text.clear()
        }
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
    private fun getValidatedInput(isEmailRequiredOnly: Boolean = false): User? {
        val email = binding.etEmail.text.toString().trim()
        if (email.isEmpty()) {
            displayMessage(getString(R.string.err_enter_email), false)
            return null
        }
        if (isEmailRequiredOnly) {
            return User(0, "", "", "", "", email, null)
        }
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val birthDay = binding.etBirthDay.text.toString().trim()
        val address = binding.etAddress.text.toString().trim()

        if (firstName.isEmpty() || lastName.isEmpty() || birthDay.isEmpty() || address.isEmpty()) {
            displayMessage(getString(R.string.err_fill_all_fields), false)
            return null
        }

        if (!isBirthDayValid(birthDay)) {
            displayMessage(getString(R.string.err_birth_day_invalid), false)
            return null
        }
        return User(
            id = 0,
            firstName = firstName,
            lastName = lastName,
            birthDay = birthDay,
            address = address,
            email = email,
            desc = null
        )
    }
    private fun removeUser() {
        val emailData = getValidatedInput(isEmailRequiredOnly = true) ?: return
        val emailToRemove = emailData.email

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
            userList[index].apply {
                firstName = updatedData.firstName
                lastName = updatedData.lastName
                birthDay = updatedData.birthDay
                address = updatedData.address
            }

            displayMessage(getString(R.string.msg_user_updated_success), true)
            clearFields()
        } else {
            displayMessage(getString(R.string.err_user_not_found), false)
        }
    }
}
