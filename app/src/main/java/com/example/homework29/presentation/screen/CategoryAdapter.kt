package com.example.homework29.presentation.screen
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework29.databinding.ItemCategoryBinding
import com.example.homework29.domain.model.CategoryEntity

class CategoryAdapter : ListAdapter<CategoryEntity, CategoryAdapter.ViewHolder>(DiffCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    class ViewHolder(private val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(category: CategoryEntity) {
            binding.tvCategoryName.text = category.name
            val depth = category.depth
            val dotCount = if (depth > 4) 4 else depth
            binding.dot1.isVisible = dotCount >= 1
            binding.dot2.isVisible = dotCount >= 2
            binding.dot3.isVisible = dotCount >= 3
            binding.dot4.isVisible = dotCount >= 4
        }
    }
    class DiffCallback : DiffUtil.ItemCallback<CategoryEntity>() {
        override fun areItemsTheSame(oldItem: CategoryEntity, newItem: CategoryEntity): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(oldItem: CategoryEntity, newItem: CategoryEntity): Boolean {
            return oldItem == newItem
        }
    }
}