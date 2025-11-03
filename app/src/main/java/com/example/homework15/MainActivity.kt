package com.example.homework15
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework15.ui.orders.MyOrdersFragment
import com.example.homework15.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, MyOrdersFragment())
                .commit()
        }
    }
}