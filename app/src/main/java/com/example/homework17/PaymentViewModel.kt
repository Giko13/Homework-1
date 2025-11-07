package ge.gemini.homework17.ui.viewmodel
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import ge.gemini.homework17.data.model.Card
import ge.gemini.homework17.data.repo.CardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PaymentViewModel(private val repository: CardRepository) : ViewModel() {
    private val _cards = MutableStateFlow<List<Card>>(emptyList())
    val cards: StateFlow<List<Card>> = _cards.asStateFlow()
    private val _selectedCard = MutableStateFlow<Card?>(null)
    val selectedCard: StateFlow<Card?> = _selectedCard.asStateFlow()
    init {
        loadCards()
    }

    private fun loadCards() {
        viewModelScope.launch {
            _cards.value = repository.getCards()
            if (_cards.value.isNotEmpty()) {
                _selectedCard.value = _cards.value.first()
            }
        }
    }
    fun addNewCard(card: Card) {
        viewModelScope.launch {
            repository.addCard(card)
            _cards.update { it + card }
            _selectedCard.value = card
        }
    }
    fun setSelectedCard(card: Card) {
        _selectedCard.value = card
    }
    class Factory(private val context: Context) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(PaymentViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return PaymentViewModel(CardRepository(context)) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}