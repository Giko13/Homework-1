package com.example.homework13
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AddressAdapter(
    private val addressList: List<Address>,
    private val onAddressClick: (Address) -> Unit,
    private val onEditClick: (Address) -> Unit
) : RecyclerView.Adapter<AddressAdapter.AddressViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_address, parent, false)
        return AddressViewHolder(view)
    }

    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {
        holder.bind(addressList[position])
    }
    override fun getItemCount(): Int = addressList.size

    inner class AddressViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val radioBtn: RadioButton = itemView.findViewById(R.id.radio_button_select)
        private val iconImageView: ImageView = itemView.findViewById(R.id.image_view_icon)
        private val typeText: TextView = itemView.findViewById(R.id.text_view_type)
        private val fullAddressText: TextView = itemView.findViewById(R.id.text_view_address)
        private val editButton: TextView = itemView.findViewById(R.id.text_view_edit)

        fun bind(address: Address) {
            typeText.text = address.type
            fullAddressText.text = address.fullAddress
            radioBtn.isChecked = address.isSelected
            iconImageView.setImageResource(address.iconResId)
            itemView.setOnClickListener {
                onAddressClick(address)
            }
            editButton.setOnClickListener {
                onEditClick(address)
            }
        }
    }
}