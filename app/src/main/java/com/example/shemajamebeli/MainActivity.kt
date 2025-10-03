package com.example.shenamamebeli

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast

import com.example.shenamamebeli.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val inputWords = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        updateOutputText()
    }

    private fun setupListeners() {

        binding.buttonSave.setOnClickListener {
            saveWord()
        }

        binding.buttonOutput.setOnClickListener {
            groupAnagrams()
        }

        binding.buttonClear.setOnClickListener {
            clearData()
        }
    }

    private fun saveWord() {

        val word = binding.editTextEnterAnagram.text.toString().trim().lowercase()

        if (word.isNotEmpty()) {
            inputWords.add(word)
            binding.editTextEnterAnagram.text.clear()
            Toast.makeText(this, "Saved: $word", Toast.LENGTH_SHORT).show()
            updateOutputText()
        } else {
            Toast.makeText(this, "Please enter a word", Toast.LENGTH_SHORT).show()
        }
    }

    private fun groupAnagrams() {
        if (inputWords.isEmpty()) {
            Toast.makeText(this, "No words to group", Toast.LENGTH_SHORT).show()
            return
        }

        val anagramMap = mutableMapOf<String, MutableList<String>>()

        for (word in inputWords) {
            val sortedWord = word.toCharArray().sorted().joinToString("")
            anagramMap.getOrPut(sortedWord) { mutableListOf() }.add(word)
        }

        val resultGroups = anagramMap.values.filter { it.isNotEmpty() }

        val resultText = StringBuilder()
        resultText.append("Input Data: [${inputWords.joinToString(", ")}]\n\n")
        resultText.append("Anagram Groups (${resultGroups.size} groups):\n")

        resultGroups.forEachIndexed { index, group ->
            resultText.append("\nGroup ${index + 1}: [${group.joinToString(", ")}]")
        }

        binding.textViewAnagrams.text = resultText.toString()
    }

    private fun clearData() {
        inputWords.clear()
        binding.editTextEnterAnagram.text.clear()
        updateOutputText()
        Toast.makeText(this, "Cleared all data", Toast.LENGTH_SHORT).show()
    }

    private fun updateOutputText() {
        val initialText = "Input Data: [${inputWords.joinToString(", ")}]\n\nAnagram Groups:"
        binding.textViewAnagrams.text = initialText
    }
}