package com.example.homework13
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AddressListFragment : Fragment() {

    private var addressesList = mutableListOf(
        Address(
            id = 1,
            type = "My Office",
            fullAddress = "Pekini ave 5",
            isSelected = true,
            iconResId = R.drawable.ic_business_office
        ),
        Address(
            id = 2,
            type = "My Home",
            fullAddress = "4 Mikro district",
            isSelected = false,
            iconResId = R.drawable.ic_home_address
        ),
        Address(
            id = 3,
            type = "Friends House",
            fullAddress = "Gorki street 12",
            isSelected = false,
            iconResId = R.drawable.ic_home_address
        )
    )
    private lateinit var adapter: AddressAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_address_list, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView: RecyclerView = view.findViewById(R.id.recycler_view_addresses)
        val addButton: Button = view.findViewById(R.id.add_new_address_button)
        adapter = AddressAdapter(
            addressList = addressesList,
            onAddressClick = { selectedAddress ->
                handleAddressSelection(selectedAddress)
            },
            onEditClick = { editAddress ->
                val action = AddressListFragmentDirections.actionAddressListFragmentToEditAddressFragment(
                    address = editAddress
                )
                findNavController().navigate(action)
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter
        addButton.setOnClickListener {
            val action = AddressListFragmentDirections.actionAddressListFragmentToEditAddressFragment(
                address = null
            )
            findNavController().navigate(action)
        }
        findNavController().currentBackStackEntry?.savedStateHandle?.getLiveData<Address>("new_address")?.observe(viewLifecycleOwner) { newOrUpdatedAddress ->
            if (newOrUpdatedAddress != null) {
                handleAddressUpdate(newOrUpdatedAddress)
                findNavController().currentBackStackEntry?.savedStateHandle?.remove<Address>("new_address")
            }
        }
    }
    private fun handleAddressUpdate(address: Address) {
        val existingIndex = addressesList.indexOfFirst { it.id == address.id }
        if (existingIndex != -1) {
            addressesList[existingIndex] = address
        } else {
            val newId = (addressesList.maxOfOrNull { it.id } ?: 0) + 1
            val newAddressWithId = address.copy(id = newId)
            addressesList.add(newAddressWithId)
        }
        handleAddressSelection(address)
    }
    private fun handleAddressSelection(selectedAddress: Address) {
        addressesList.replaceAll {
            it.copy(isSelected = (it.id == selectedAddress.id))
        }
        adapter.notifyDataSetChanged()
    }
}