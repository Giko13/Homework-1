package com.example.homework32.Presentation
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.homework32.R
import java.io.File

class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels()
    private lateinit var iv: ImageView
    private lateinit var pb: ProgressBar
    private lateinit var tvStatus: TextView
    private var latestTmpUri: Uri? = null

    private val gallery = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            viewModel.processImageUri(it, contentResolver)
        }
    }
    private val camera = registerForActivityResult(ActivityResultContracts.TakePicture()) { isSuccess ->
        if (isSuccess) {
            latestTmpUri?.let {
                viewModel.processImageUri(it, contentResolver)
            }
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        iv = findViewById(R.id.ivSelectedImage)
        pb = findViewById(R.id.loader)
        tvStatus = findViewById(R.id.tvStatus)
        supportFragmentManager.setFragmentResultListener(ImagePickerBottomSheet.REQUEST_KEY, this) { _, bundle ->
            val fromCamera = bundle.getBoolean(ImagePickerBottomSheet.CHOICE_KEY)
            if (fromCamera) launchCamera() else gallery.launch("image/*")
        }
        findViewById<Button>(R.id.btnAddImage).setOnClickListener {
            ImagePickerBottomSheet.newInstance().show(supportFragmentManager, "Picker")
        }
        findViewById<Button>(R.id.btnUpload).setOnClickListener { viewModel.upload() }
        viewModel.image.observe(this) { bitmap ->
            if (bitmap != null) {
                iv.setImageBitmap(bitmap)
                tvStatus.visibility = View.GONE
            } else {
                tvStatus.visibility = View.VISIBLE
            }
        }
        viewModel.loading.observe(this) { pb.visibility = if (it) View.VISIBLE else View.GONE }
        viewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                viewModel.clearError()
            }
        }
    }
    private fun launchCamera() {
        getTmpFileUri().let { uri ->
            latestTmpUri = uri
            camera.launch(uri)
        }
    }
    private fun getTmpFileUri(): Uri {
        val tmpFile = File.createTempFile("tmp_image_file", ".png", cacheDir).apply {
            createNewFile()
            deleteOnExit()
        }
        return FileProvider.getUriForFile(applicationContext, "${applicationContext.packageName}.provider", tmpFile)
    }
}