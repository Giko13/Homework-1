package com.example.homework28.presentation.posts
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.homework28.data.models.PostModel
import com.example.homework28.databinding.ItemPostBinding
import com.example.homework28.presentation.utils.toFormattedDate
import coil.load
class PostPagingAdapter : PagingDataAdapter<PostModel, PostPagingAdapter.PostViewHolder>(PostDiffCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }
    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        getItem(position)?.let {
            holder.bind(it)
        }
    }
    class PostViewHolder(private val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(post: PostModel) {
            val context = binding.root.context
            binding.avatarImage.load(post.avatar)
            binding.commentAvatarImage.load(post.avatar)
            binding.nameText.text = "${post.firstName} ${post.lastName}"
            binding.dateText.text = post.postDate.toFormattedDate("MMM dd, HH:mm")
            binding.descriptionText.text = post.postDesc
            binding.likesText.text = context.getString(com.example.homework28.R.string.likes_count_format, post.likesCount)
            binding.commentsText.text = context.getString(com.example.homework28.R.string.comments_count_format, post.commentsCount)
            val images = post.images
            binding.postImage1.visibility = View.GONE
            binding.postImage2.visibility = View.GONE
            binding.postImage3.visibility = View.GONE
            binding.imageContainerLayout.visibility = if (images.isEmpty()) View.GONE else View.VISIBLE
            when (images.size) {
                1 -> {
                    binding.postImage1.visibility = View.VISIBLE
                    binding.postImage1.load(images[0])
                }
                2 -> {
                    binding.postImage1.visibility = View.VISIBLE
                    binding.postImage2.visibility = View.VISIBLE
                    binding.postImage1.load(images[0])
                    binding.postImage2.load(images[1])
                }
                3 -> {
                    binding.postImage1.visibility = View.VISIBLE
                    binding.postImage2.visibility = View.VISIBLE
                    binding.postImage3.visibility = View.VISIBLE
                    binding.postImage1.load(images[0])
                    binding.postImage2.load(images[1])
                    binding.postImage3.load(images[2])
                }
            }
        }
    }
    class PostDiffCallback : DiffUtil.ItemCallback<PostModel>() {
        override fun areItemsTheSame(oldItem: PostModel, newItem: PostModel): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(oldItem: PostModel, newItem: PostModel): Boolean {
            return oldItem == newItem
        }
    }
}
