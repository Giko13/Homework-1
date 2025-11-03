package com.example.homework15.ui.orders
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework15.R
import com.example.homework15.data.Order

interface OrderActionListener {
    fun onReviewClicked(order: Order)
    fun onBuyAgainClicked(order: Order)
}
class OrderAdapter(private val listener: OrderActionListener) :
    ListAdapter<Order, OrderAdapter.OrderViewHolder>(OrderDiffCallback()) {
    inner class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgProduct: ImageView = itemView.findViewById(R.id.img_product)
        private val tvProductName: TextView = itemView.findViewById(R.id.tv_product_name)
        private val tvProductPrice: TextView = itemView.findViewById(R.id.tv_product_price)
        private val tvDetails: TextView = itemView.findViewById(R.id.tv_details)
        private val tvStatus: TextView = itemView.findViewById(R.id.tv_status)
        private val btnAction: Button = itemView.findViewById(R.id.btn_action)

        fun bind(order: Order) {
            tvProductName.text = order.name
            tvProductPrice.text = "$${String.format("%.2f", order.price)}"
            tvDetails.text = "${order.color} | Qty = ${order.quantity}"
            val imageResId = itemView.context.resources.getIdentifier(
                order.imageUrl, "drawable", itemView.context.packageName
            )
            if (imageResId != 0) {
                imgProduct.setImageResource(imageResId)
            } else {
                imgProduct.setImageResource(android.R.drawable.ic_menu_gallery)
            }
            imgProduct.setBackgroundResource(R.drawable.rounded_bg)

            if (order.isCompleted) {
                tvStatus.text = "Completed"
                tvStatus.visibility = View.VISIBLE
                tvStatus.setBackgroundResource(R.drawable.chip_background)

                if (order.canReview) {
                    btnAction.text = "Leave Review"
                    btnAction.visibility = View.VISIBLE
                    btnAction.setBackgroundResource(R.drawable.button_outline_bg)
                    btnAction.setOnClickListener { listener.onReviewClicked(order) }
                } else {
                    btnAction.text = "Buy Again"
                    btnAction.visibility = View.VISIBLE
                    btnAction.setBackgroundResource(R.drawable.button_outline_bg)
                    btnAction.setOnClickListener { listener.onBuyAgainClicked(order) }
                }
            } else {
                tvStatus.text = "Active"
                tvStatus.visibility = View.VISIBLE
                tvStatus.setBackgroundResource(R.drawable.chip_background)
                btnAction.visibility = View.GONE
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }
    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
class OrderDiffCallback : DiffUtil.ItemCallback<Order>() {
    override fun areItemsTheSame(oldItem: Order, newItem: Order): Boolean {
        return oldItem.id == newItem.id
    }
    override fun areContentsTheSame(oldItem: Order, newItem: Order): Boolean {
        return oldItem == newItem
    }
}