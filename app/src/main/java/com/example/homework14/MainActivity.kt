package com.example.homework14
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework14.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(binding.fragmentContainer.id, OrderListFragment())
                .commit()
        }
        setupHeaderListeners()
    }
    private fun setupHeaderListeners() {
        binding.btnMenu.setOnClickListener {
        }
        binding.btnNotification.setOnClickListener{

        }
    }
}
