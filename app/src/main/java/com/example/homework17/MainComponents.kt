package ge.gemini.homework17.ui.main
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ge.gemini.homework17.R
import ge.gemini.homework17.data.model.Card
import ge.gemini.homework17.data.model.CardType
import ge.gemini.homework17.databinding.*
import ge.gemini.homework17.ui.viewmodel.PaymentViewModel
import kotlinx.coroutines.launch
import java.util.UUID
import java.io.Serializable as JavaSerializable

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, PaymentFragment())
                .commit()
        }
    }
}
class PaymentFragment : Fragment() {
    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PaymentViewModel by lazy {
        ViewModelProvider(this, PaymentViewModel.Factory(requireContext())).get(PaymentViewModel::class.java)
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = CardPagerAdapter(requireActivity())
        binding.viewPager.adapter = adapter
        binding.indicator.setViewPager2(binding.viewPager)
        binding.viewPager.registerOnPageChangeCallback(object : androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val card = adapter.getCardAt(position)
                card?.let { viewModel.setSelectedCard(it) }
            }
        })
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.cards.collect { cards ->
                adapter.submitList(cards)
            }
        }
        binding.addNewButton.setOnClickListener {
            val addCardSheet = AddCardBottomSheetFragment()
            addCardSheet.show(parentFragmentManager, "AddCardSheet")
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
class CardDisplayFragment : Fragment() {
    private var _binding: FragmentCardDisplayBinding? = null
    private val binding get() = _binding!!

    private val card: Card by lazy {
        arguments?.getSerializable(ARG_CARD) as Card
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCardDisplayBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.cardNumberText.text = card.maskedNumber
        binding.cardholderNameText.text = card.cardholderName.uppercase()
        binding.expiryDateText.text = card.expiryDate
        val backgroundColor = when (card.type) {
            CardType.VISA -> R.color.visa_blue
            CardType.MASTERCARD -> R.color.mastercard_orange
        }
        binding.cardBackground.setBackgroundResource(backgroundColor)
        val logoResource = when (card.type) {
            CardType.VISA -> R.drawable.ic_visa_logo
            CardType.MASTERCARD -> R.drawable.ic_mastercard_logo
        }
        binding.cardLogo.setImageResource(logoResource)
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    companion object {
        private const val ARG_CARD = "card_object"
        fun newInstance(card: Card): CardDisplayFragment {
            val fragment = CardDisplayFragment()
            val args = Bundle()
            args.putSerializable(ARG_CARD, card)
            fragment.arguments = args
            return fragment
        }
    }
}

class CardPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    private var cards: List<Card> = emptyList()
    fun submitList(newCards: List<Card>) {
        cards = newCards
        notifyDataSetChanged()
    }
    fun getCardAt(position: Int): Card? {
        return cards.getOrNull(position)
    }
    override fun getItemCount(): Int = cards.size

    override fun createFragment(position: Int): Fragment {
        return CardDisplayFragment.newInstance(cards[position])
    }
}
class AddCardBottomSheetFragment : BottomSheetDialogFragment() {
    private var _binding: FragmentAddCardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PaymentViewModel by lazy {
        ViewModelProvider(requireActivity(), PaymentViewModel.Factory(requireContext())).get(PaymentViewModel::class.java)
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddCardBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.addCardButton.setOnClickListener {
            addCard()
        }
        binding.radioGroup.check(binding.radioMastercard.id)
    }
    private fun addCard() {
        val number = binding.cardNoInput.text.toString().replace(" ", "")
        val name = binding.cardholderNameInput.text.toString()
        val expiry = binding.expiryDateInput.text.toString()
        val cvv = binding.cvvInput.text.toString()
        if (number.length != 16 || name.isBlank() || expiry.isBlank() || cvv.isBlank()) {
            Toast.makeText(context, "Please fill all fields correctly (Card number must be 16 digits).", Toast.LENGTH_SHORT).show()
            return
        }
        val cardType = if (binding.radioMastercard.isChecked) {
            CardType.MASTERCARD
        } else {
            CardType.VISA
        }
        val newCard = Card(
            id = UUID.randomUUID().toString(),
            type = cardType,
            lastFourDigits = number.takeLast(4),
            maskedNumber = number.chunked(4).joinToString(" "),
            cardholderName = name.uppercase(),
            expiryDate = expiry,
            cvv = cvv
        )
        viewModel.addNewCard(newCard)
        dismiss()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}