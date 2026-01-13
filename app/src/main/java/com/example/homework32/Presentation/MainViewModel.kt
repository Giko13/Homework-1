package com.example.homework32.Presentation
import android.content.ContentResolver
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework32.data.FirebaseRepositoryImpl
import com.example.homework32.domain.ImageRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel : ViewModel() {
    private val repository: ImageRepository = FirebaseRepositoryImpl()
    private val _image = MutableLiveData<Bitmap?>()
    val image: LiveData<Bitmap?> = _image
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    fun handleImage(bitmap: Bitmap) {
        _image.postValue(bitmap)
    }
    fun processImageUri(uri: Uri, contentResolver: ContentResolver) {
        viewModelScope.launch {
            _loading.postValue(true)
            val bitmap = loadSampledBitmapFromUri(uri, contentResolver)
            _image.postValue(bitmap)
            _loading.postValue(false)
        }
    }
    private suspend fun loadSampledBitmapFromUri(uri: Uri, contentResolver: ContentResolver): Bitmap? = withContext(Dispatchers.IO) {
        try {
            contentResolver.openFileDescriptor(uri, "r")?.use { pfd ->
                val fileDescriptor = pfd.fileDescriptor
                val options = BitmapFactory.Options().apply {
                    inJustDecodeBounds = true
                }
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options)
                options.inSampleSize = calculateInSampleSize(options, 1024, 1024)
                options.inJustDecodeBounds = false
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _error.postValue(e.message ?: "Error loading image")
            null
        }
    }
    private fun calculateInSampleSize(options: BitmapFactory.Options, reqWidth: Int, reqHeight: Int): Int {
        val (height: Int, width: Int) = options.run { outHeight to outWidth }
        var inSampleSize = 1
        if (height > reqHeight || width > reqWidth) {
            val halfHeight: Int = height / 2
            val halfWidth: Int = width / 2
            while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2
            }
        }
        return inSampleSize
    }
    fun upload() {
        val bmp = _image.value ?: return
        _loading.postValue(true)
        repository.uploadImage(bmp, 
            { _loading.postValue(false) }, 
            { errorMessage ->
                _loading.postValue(false)
                _error.postValue(errorMessage)
            }
        )
    }
    fun clearError() {
        _error.value = null
    }
}