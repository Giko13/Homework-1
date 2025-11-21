package com.example.summery5.ui
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.summery5.R
import com.example.summery5.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigationListeners()
    }

    private fun setupBottomNavigationListeners() {
        binding.bottomNavigation.findViewById<android.widget.ImageView>(R.id.ic_heart).setOnClickListener {
            Toast.makeText(this, "Favorite Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.bottomNavigation.findViewById<android.widget.ImageView>(R.id.ic_home).setOnClickListener {
            Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.bottomNavigation.findViewById<android.widget.ImageView>(R.id.ic_chat_selected).setOnClickListener {
            Toast.makeText(this, "Chat Clicked", Toast.LENGTH_SHORT).show()
        }
    }
}