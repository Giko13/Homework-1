import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.homework16.R
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(com.example.homework16.R.layout.activity_main)
        supportActionBar?.hide()
    }
}