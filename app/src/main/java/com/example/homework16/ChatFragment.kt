import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework16.databinding.FragmentChatBinding
import java.text.SimpleDateFormat
import java.util.*
class ChatFragment : Fragment() {
    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!
    private val messageList = mutableListOf<Message>()
    private lateinit var chatAdapter: ChatAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        messageList.add(Message("Hello! Can I help you?", "Today, 7:02pm", isUserMessage = false))
        messageList.add(Message("Hi! I have a question about my order", "Today, 7:02pm", isUserMessage = true))
        chatAdapter = ChatAdapter(messageList)
        binding.recyclerView.apply {
            adapter = chatAdapter
            layoutManager = LinearLayoutManager(context).apply {
                stackFromEnd = true
            }
        }
        binding.buttonSend.setOnClickListener {
            sendMessage()
        }
    }
    private fun sendMessage() {
        val text = binding.editTextMessage.text.toString().trim()
        if (text.isNotEmpty()) {
            val isUser = (messageList.size % 2 != 0)
            val timeString = getCurrentChatTime()
            val newMessage = Message(
                text = text,
                time = timeString,
                isUserMessage = isUser
            )
            chatAdapter.addMessage(newMessage, insertAtStart = false)
            binding.editTextMessage.setText("")
            binding.recyclerView.scrollToPosition(chatAdapter.itemCount - 1)
        }
    }
    private fun getCurrentChatTime(): String {
        val timeFormat = SimpleDateFormat("h:mma", Locale.ENGLISH)
        val time = timeFormat.format(Date()).lowercase(Locale.ENGLISH)
        return "Today, $time"
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}