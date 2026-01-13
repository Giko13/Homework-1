package com.example.homework32.domain
import android.graphics.Bitmap

interface ImageRepository {
    fun uploadImage(bitmap: Bitmap, onSuccess: () -> Unit, onFailure: (String) -> Unit)
}
