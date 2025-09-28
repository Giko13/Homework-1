package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var numberInput: EditText
    private lateinit var convertButton: Button
    private lateinit var resultText: TextView
    private lateinit var languageToggle: Switch

    private val converter = ConverterLogic()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        numberInput = findViewById(R.id.number_input)
        convertButton = findViewById(R.id.convert_button)
        resultText = findViewById(R.id.result_text)
        languageToggle = findViewById(R.id.language_toggle)

        convertButton.setOnClickListener {
            startConversion()
        }
    }

    private fun startConversion() {
        val inputString = numberInput.text.toString()

        if (inputString.isEmpty()) {
            Toast.makeText(this, "გთხოვთ, შეიყვანეთ რიცხვი", Toast.LENGTH_SHORT).show()
            return
        }

        val number = inputString.toIntOrNull()

        if (number == null) {
            Toast.makeText(this, "არასწორი ფორმატი", Toast.LENGTH_SHORT).show()
            return
        }

        val isEnglish = languageToggle.isChecked

        val result = converter.convertNumber(number, isEnglish)

        resultText.text = result
    }
}

