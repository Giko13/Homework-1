package com.example.summery5.ui
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.example.summery5.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val ownerName = intent.getStringExtra("OWNER_NAME")

        val titleView = findViewById<TextView>(R.id.tv_details_title)
        titleView.text = "Chat with $ownerName"
    }
}