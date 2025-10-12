package com.example.homework8

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val userList = mutableListOf<User>()

    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var etAge: EditText
    private lateinit var etEmail: EditText
    private lateinit var tvMessage: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupListeners()
        updateCountMessage(" მომხმარებლების რაოდენობა: ${userList.size}")
    }

    private fun initializeViews() {
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        etAge = findViewById(R.id.etAge)
        etEmail = findViewById(R.id.etEmail)
        tvMessage = findViewById(R.id.tvMessage)
    }

    private fun setupListeners() {
        findViewById<Button>(R.id.btnAddUser).setOnClickListener { addUser() }
        findViewById<Button>(R.id.btnRemoveUser).setOnClickListener { removeUser() }
        findViewById<Button>(R.id.btnUpdateUser).setOnClickListener { updateUser() }
    }

    private fun displayMessage(message: String, isSuccess: Boolean) {
        tvMessage.text = message
        tvMessage.setTextColor(if (isSuccess) Color.GREEN else Color.RED)

        tvMessage.postDelayed({
            updateCountMessage("მომხმარებლების რაოდენობა: ${userList.size}")
        }, 1500)
    }

    private fun updateCountMessage(message: String) {
        tvMessage.text = message
        tvMessage.setTextColor(Color.BLACK)
    }

    private fun clearFields() {
        etFirstName.text.clear()
        etLastName.text.clear()
        etAge.text.clear()
        etEmail.text.clear()
    }

    private fun getValidatedInput(): User? {
        val firstName = etFirstName.text.toString().trim()
        val lastName = etLastName.text.toString().trim()
        val ageText = etAge.text.toString().trim()
        val email = etEmail.text.toString().trim()

        if (firstName.isEmpty() || lastName.isEmpty() || ageText.isEmpty() || email.isEmpty()) {
            displayMessage("შეავსეთ ყველა ველი!", false)
            return null
        }

        val age = ageText.toIntOrNull()
        if (age == null || age <= 0) {
            displayMessage("ასაკი არასწორია!", false)
            return null
        }

        return User(firstName, lastName, age, email)
    }

    private fun addUser() {
        val newUser = getValidatedInput() ?: return

        val userExists = userList.any { it.email == newUser.email }

        if (userExists) {
            displayMessage("User already exists", false)
        } else {
            userList.add(newUser)
            displayMessage("User added successfully", true)
            clearFields()
        }
    }

    private fun removeUser() {
        val emailToRemove = etEmail.text.toString().trim()

        if (emailToRemove.isEmpty()) {
            displayMessage("შეიყვანეთ ელ.ფოსტა წასაშლელად!", false)
            return
        }

        val initialSize = userList.size
        userList.removeAll { it.email == emailToRemove }
        val removed = userList.size < initialSize

        if (removed) {
            displayMessage("User deleted successfully", true)
            clearFields()
        } else {
            displayMessage("User does not exits", false)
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

            displayMessage("User updated successfully", true)
            clearFields()
        } else {
            displayMessage("User does not exits", false)
        }
    }
}