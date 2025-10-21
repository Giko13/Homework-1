package com.example.homework10
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework10.databinding.ItemUserBinding

class UserAdapter(
    private var userList: MutableList<User>,
    private val listener: OnOnClickListener
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    interface OnOnClickListener {
        fun onClick(user: User)
        fun onLongClick(user: User): Boolean
    }
    inner class UserViewHolder(private val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(user: User) {
            binding.tvFullName.text = "${user.firstName} ${user.lastName}"
            binding.tvEmailAndAge.text = "Email: ${user.email} | Age: ${user.age}"
            binding.root.setOnClickListener {
                listener.onClick(user)
            }
            binding.root.setOnLongClickListener {
                listener.onLongClick(user)
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(userList[position])
    }
    override fun getItemCount(): Int = userList.size

    fun updateUserList(newList: List<User>) {
        userList.clear()
        userList.addAll(newList)
        notifyDataSetChanged()
    }
}