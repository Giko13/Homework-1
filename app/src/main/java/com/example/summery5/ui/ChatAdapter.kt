package com.example.summery5.ui
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.summery5.R
import com.example.summery5.data.ChatItem
import com.example.summery5.databinding.ItemChatBinding

class ChatAdapter(private val onItemClick: (ChatItem) -> Unit) :
    ListAdapter<ChatItem, ChatAdapter.ChatViewHolder>(ChatDiffCallback()) {

    inner class ChatViewHolder(private val binding: ItemChatBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ChatItem) {
            binding.root.setOnClickListener { onItemClick(item) }

            Glide.with(binding.root.context)
                .load(item.image)
                .placeholder(R.drawable.ic_placeholder_avatar)
                .error(R.drawable.ic_placeholder_avatar)
                .circleCrop()
                .into(binding.ivAvatar)

            binding.tvOwnerName.text = item.owner
            binding.tvLastActive.text = item.lastActive

            if (item.isTyping) {
                binding.tvLastMessage.text = "typing..."
                binding.tvLastMessage.setTextAppearance(R.style.TypingTextStyle)
            } else {
                binding.tvLastMessage.text = item.lastMessage
                binding.tvLastMessage.setTextAppearance(R.style.NormalTextStyle)
            }

            if (item.unreadMessages > 0) {
                binding.tvUnreadCount.visibility = View.VISIBLE
                binding.tvUnreadCount.text = item.unreadMessages.toString()
            } else {
                binding.tvUnreadCount.visibility = View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

class ChatDiffCallback : DiffUtil.ItemCallback<ChatItem>() {
    override fun areItemsTheSame(oldItem: ChatItem, newItem: ChatItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: ChatItem, newItem: ChatItem): Boolean {
        return oldItem == newItem
    }
}
