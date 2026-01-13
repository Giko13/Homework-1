package com.example.homework32.data
import android.graphics.Bitmap
import com.example.homework32.domain.ImageRepository
import com.google.firebase.storage.FirebaseStorage
import java.io.ByteArrayOutputStream

class FirebaseRepositoryImpl : ImageRepository {
    override fun uploadImage(bitmap: Bitmap, onSuccess: () -> Unit, onFailure: (String) -> Unit) {
        val storageRef = FirebaseStorage.getInstance().reference.child("images/${System.currentTimeMillis()}.jpg")
        val baos = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, baos)
        val data = baos.toByteArray()
        storageRef.putBytes(data)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { e -> onFailure(e.message ?: "Unknown error") }
    }
}