package ge.gemini.homework17.data.repo
import android.content.Context
import ge.gemini.homework17.R
import ge.gemini.homework17.data.model.Card
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString
import java.io.BufferedReader
import java.io.InputStreamReader
class CardRepository(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }
    fun getCards(): List<Card> {
        return try {
            val inputStream = context.resources.openRawResource(R.raw.cards)
            val reader = BufferedReader(InputStreamReader(inputStream))
            val jsonString = reader.use { it.readText() }
            json.decodeFromString<List<Card>>(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
    fun addCard(card: Card) {
    }
}