package com.example.homework13
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.IdRes
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs

class EditAddressFragment : Fragment() {
    private val args: EditAddressFragmentArgs by navArgs()
    private var selectedIconType: Int = R.drawable.ic_home_address
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_edit_address, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val receivedAddress = args.address
        val isNewAddress = receivedAddress == null
        val titleTextView: TextView = view.findViewById(R.id.text_view_title)
        val titleEditText: EditText = view.findViewById(R.id.edit_text_title)
        val addressEditText: EditText = view.findViewById(R.id.edit_text_full_address)
        val saveButton: Button = view.findViewById(R.id.save_button)
        val iconHome: ImageView = view.findViewById(R.id.icon_home)
        val iconOffice: ImageView = view.findViewById(R.id.icon_office)
        val allIcons = listOf(iconHome, iconOffice)
        fun selectIcon(@IdRes iconId: Int, iconResId: Int) {
            allIcons.forEach { it.isSelected = false }
            view.findViewById<ImageView>(iconId)?.isSelected = true
            selectedIconType = iconResId
        }
        iconHome.setOnClickListener { selectIcon(R.id.icon_home, R.drawable.ic_home_address) }
        iconOffice.setOnClickListener { selectIcon(R.id.icon_office, R.drawable.ic_business_office) }

        if (isNewAddress) {
            titleTextView.text = "Add New Address"
            saveButton.text = "ADD"
            selectIcon(R.id.icon_home, R.drawable.ic_home_address)
        } else {
            titleTextView.text = "Edit Address"
            saveButton.text = "SAVE CHANGES"
            titleEditText.setText(receivedAddress?.type)
            addressEditText.setText(receivedAddress?.fullAddress)
            val currentIconId = if (receivedAddress?.iconResId == R.drawable.ic_business_office) R.id.icon_office else R.id.icon_home
            selectIcon(currentIconId, receivedAddress?.iconResId ?: R.drawable.ic_home_address)
        }

        saveButton.setOnClickListener {
            val enteredTitle = titleEditText.text.toString().trim()
            val enteredAddress = addressEditText.text.toString().trim()

            if (enteredTitle.isEmpty() || enteredAddress.isEmpty()) {
                Toast.makeText(context, "Please enter both title and address.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val addressToReturn = if (isNewAddress) {
                Address(
                    id = 0,
                    type = enteredTitle,
                    fullAddress = enteredAddress,
                    isSelected = true,
                    iconResId = selectedIconType
                )
            } else {
                receivedAddress!!.copy(
                    type = enteredTitle,
                    fullAddress = enteredAddress,
                    iconResId = selectedIconType
                )
            }
            findNavController().previousBackStackEntry?.savedStateHandle?.set("new_address", addressToReturn)
            findNavController().popBackStack()
        }
    }
}