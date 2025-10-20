package com.example.homework10

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework10.databinding.FragmentUserListBinding

class UserListFragment : Fragment(), UserAdapter.OnClickListener {

    private val userViewModel: UserViewModel by activityViewModels()
    private lateinit var userAdapter: UserAdapter

    private var _binding: FragmentUserListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserListBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        userAdapter = UserAdapter(mutableListOf(), this)
        binding.recyclerViewUsers.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = userAdapter
        }
        userViewModel.userList.observe(viewLifecycleOwner) { list ->
            binding.tvUserCount.text = "მომხმარებლების რაოდენობა: ${list.size}"
            userAdapter.updateUserList(list)
        }
        binding.btnAddUser.setOnClickListener { handleAddUser() }
        binding.btnRemoveUser.setOnClickListener { handleRemoveUser() }
        binding.btnUpdateUser.setOnClickListener { handleUpdateUser() }
    }

    override fun onClick(user: User) {
        // SafeArgs-ით ნავიგაცია
        val action = UserListFragmentDirections.actionUserListFragmentToUserDetailsFragment(userObject = user)
        findNavController().navigate(action)
    }
    private fun handleAddUser() {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val ageString = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val age = ageString.toIntOrNull()

        if (firstName.isEmpty() || lastName.isEmpty() || age == null || email.isEmpty()) {
            Toast.makeText(requireContext(), "შეავსეთ ყველა ველი დამატებისთვის", Toast.LENGTH_LONG).show()
            return
        }

        userViewModel.addUser(User(firstName = firstName, lastName = lastName, age = age, email = email))
        Toast.makeText(requireContext(), "მომხმარებელი დამატებულია!", Toast.LENGTH_SHORT).show()
        clearInputFields()
    }
    private fun handleRemoveUser() {
        val email = binding.etEmail.text.toString().trim()
        if (email.isEmpty()) {
            Toast.makeText(requireContext(), "მიუთითეთ Email წასაშლელად", Toast.LENGTH_LONG).show()
            return
        }
        userViewModel.deleteUser(User(firstName = "", lastName = "", age = 0, email = email))
        Toast.makeText(requireContext(), "მომხმარებელი წაშლილია!", Toast.LENGTH_SHORT).show()
        clearInputFields()
    }
    private fun handleUpdateUser() {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val ageString = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val age = ageString.toIntOrNull()
        if (firstName.isEmpty() || lastName.isEmpty() || age == null || email.isEmpty()) {
            Toast.makeText(requireContext(), "შეავსეთ ყველა ველი განახლებისთვის", Toast.LENGTH_LONG).show()
            return
        }
        userViewModel.updateUser(User(firstName = firstName, lastName = lastName, age = age, email = email))
        Toast.makeText(requireContext(), "მომხმარებელი განახლებულია!", Toast.LENGTH_SHORT).show()
        clearInputFields()
    }
    private fun clearInputFields() {
        binding.etFirstName.text.clear()
        binding.etLastName.text.clear()
        binding.etAge.text.clear()
        binding.etEmail.text.clear()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}