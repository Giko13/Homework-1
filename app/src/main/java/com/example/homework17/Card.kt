package ge.gemini.homework17.data.model
import android.annotation.SuppressLint
import kotlinx.serialization.InternalSerializationApi
import java.io.Serializable as JavaSerializable
import kotlinx.serialization.Serializable as KotlinxSerializable

@KotlinxSerializable
data class Card(
    val id: String,
    val type: CardType,
    val lastFourDigits: String,
    val maskedNumber: String,
    val cardholderName: String,
    val expiryDate: String,
    val cvv: String? = null
) : JavaSerializable

@KotlinxSerializable
enum class CardType {
    VISA, MASTERCARD
}