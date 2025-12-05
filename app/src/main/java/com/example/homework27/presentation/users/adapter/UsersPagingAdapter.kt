package com.homework27.presentation.users.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.homework27.R
import com.homework27.databinding.ItemUserBinding
import com.homework27.domain.model.User
import com.homework27.utils.ActivationStatusHelper

class UsersPagingAdapter :
    PagingDataAdapter<User, UsersPagingAdapter.UserViewHolder>(DiffCallback) {
    object DiffCallback : DiffUtil.ItemCallback<User>() {
        override fun areItemsTheSame(oldItem: User, newItem: User): Boolean =
            oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: User, newItem: User): Boolean =
            oldItem == newItem
    }
    inner class UserViewHolder(
        private val binding: ItemUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: User?) {
            if (item == null) return
            binding.tvName.text = item.fullName
            binding.tvEmail.text = item.email
            val activationUi = ActivationStatusHelper.mapStatus(item.activationStatus)
            binding.tvStatus.text = activationUi.label
            binding.tvStatus.setTextColor(activationUi.color)
            binding.ivAvatar.load(item.profileImageUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_avatar_placeholder)
                error(R.drawable.ic_avatar_error)
                fallback(R.drawable.ic_avatar_placeholder)
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
