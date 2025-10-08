package com.example.homework6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = "Andes Mountain"
        val location = "South, America"
        val imageId = R.drawable.photo

        val imageDetail: ImageView = findViewById(R.id.image_detail)
        val textDetailName: TextView = findViewById(R.id.text_detail_name)
        val textDetailLocation: TextView = findViewById(R.id.text_detail_location)
        val iconBack: ImageView = findViewById(R.id.icon_back)

        if (imageId != 0) {
            imageDetail.setImageResource(imageId)
        }
        textDetailName.text = name
        textDetailLocation.text = location

        iconBack.setOnClickListener {
            onBackPressed()
        }
    }
}