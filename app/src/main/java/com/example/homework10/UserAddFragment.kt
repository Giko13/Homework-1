package com.example.homework10
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.homework10.databinding.FragmentUserAddBinding

class UserAddFragment : Fragment() {
    private val userViewModel: UserViewModel by activityViewModels()
    private var _binding: FragmentUserAddBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserAddBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnAddUser.setOnClickListener { handleAddUser() }
    }
    private fun handleAddUser() {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val ageString = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val age = ageString.toIntOrNull()

        if (firstName.isEmpty() || lastName.isEmpty() || age == null || email.isEmpty()) {
            Toast.makeText(requireContext(), "შეავსეთ ყველა ველი", Toast.LENGTH_LONG).show()
            return
        }
        val newUser = User(
            firstName = firstName,
            lastName = lastName,
            age = age,
            email = email
        )
        if (userViewModel.userList.value?.any { it.email == newUser.email } == true) {
            Toast.makeText(requireContext(), "მომხმარებელი ამ ელფოსტით უკვე არსებობს", Toast.LENGTH_LONG).show()
            return
        }
        userViewModel.addUser(newUser)
        Toast.makeText(requireContext(), "მომხმარებელი დამატებულია!", Toast.LENGTH_SHORT).show()
        findNavController().popBackStack()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}