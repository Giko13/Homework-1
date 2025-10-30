package com.example.homework14
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework14.databinding.ListItemOrderBinding

class OrderAdapter(
    private var orders: List<Order>,
    private val onDetailsClicked: (String) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(val binding: ListItemOrderBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(order: Order) {
            binding.tvOrderId.text = "Order #${order.id}"
            binding.tvOrderDate.text = order.date
            binding.tvTrackingNumber.text = "Tracking Number: ${order.trackingNumber}"
            binding.tvQuantity.text = order.quantity.toString()
            binding.tvSubtotal.text = order.subtotal
            binding.btnStatus.text = order.status.name
            val statusColor = when (order.status) {
                OrderStatus.PENDING -> Color.parseColor("#FFC107")
                OrderStatus.DELIVERED -> Color.parseColor("#4CAF50")
                OrderStatus.CANCELED -> Color.parseColor("#F44336")
            }
            binding.btnStatus.setTextColor(statusColor)
            binding.btnDetails.setOnClickListener {
                onDetailsClicked(order.id)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ListItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }
    override fun getItemCount() = orders.size
    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position])
    }
    fun updateOrders(newOrders: List<Order>) {
        orders = newOrders
        notifyDataSetChanged()
    }
}