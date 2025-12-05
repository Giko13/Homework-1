package com.example.summery6.presentation.adapters
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.summery6.databinding.ItemWorkspaceBinding
import com.example.summery6.domain.model.Workspace

class WorkspaceAdapter :
    ListAdapter<Workspace, WorkspaceAdapter.ViewHolder>(Diff()) {

    inner class ViewHolder(val binding: ItemWorkspaceBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWorkspaceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)

        holder.binding.apply {
            tvTitle.text = item.title
            tvLocation.text = item.location
            tvAltitude.text = "${item.altitude} m"
            tvPrice.text = "${item.price}$"
            tvStars.text = "⭐️ ${item.stars}"

            Glide.with(img.context)
                .load(item.image)
                .into(img)
        }
    }

    class Diff : DiffUtil.ItemCallback<Workspace>() {
        override fun areItemsTheSame(oldItem: Workspace, newItem: Workspace) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Workspace, newItem: Workspace) =
            oldItem == newItem
    }
}
