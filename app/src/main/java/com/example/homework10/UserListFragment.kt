package com.example.homework10
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework10.databinding.FragmentUserListBinding

class UserListFragment : Fragment(), UserAdapter.OnOnClickListener {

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
        binding.btnAddUser.setOnClickListener {
            handleAddUser()
        }
    }
    override fun onClick(user: User) {
        val action = UserListFragmentDirections.actionUserListFragmentToUserDetailsFragment(userObject = user)
        findNavController().navigate(action)

    }
    override fun onLongClick(user: User): Boolean {
        showEditDialog(user)
        return true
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
        clearInputFields()
    }
    private fun clearInputFields() {
        binding.etFirstName.text?.clear()
        binding.etLastName.text?.clear()
        binding.etAge.text?.clear()
        binding.etEmail.text?.clear()
    }
    private fun showEditDialog(userToEdit: User) {
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_user_crud, null)
        val etFirstName: EditText = dialogView.findViewById(R.id.et_dialog_first_name)
        val etLastName: EditText = dialogView.findViewById(R.id.et_dialog_last_name)
        val etAge: EditText = dialogView.findViewById(R.id.et_dialog_age)
        val etEmail: EditText = dialogView.findViewById(R.id.et_dialog_email)
        etFirstName.setText(userToEdit.firstName)
        etLastName.setText(userToEdit.lastName)
        etAge.setText(userToEdit.age.toString())
        etEmail.setText(userToEdit.email)
        etEmail.isEnabled = false

        AlertDialog.Builder(requireContext())
            .setTitle("Edit User")
            .setView(dialogView)
            .setPositiveButton("Update") { dialog, _ ->
                val newFirstName = etFirstName.text.toString().trim()
                val newLastName = etLastName.text.toString().trim()
                val newAgeString = etAge.text.toString().trim()
                val newAge = newAgeString.toIntOrNull()

                if (newFirstName.isEmpty() || newLastName.isEmpty() || newAge == null) {
                    Toast.makeText(requireContext(), "შეავსეთ ყველა ველი.", Toast.LENGTH_LONG).show()
                    return@setPositiveButton
                }
                val updatedUser = User(
                    firstName = newFirstName,
                    lastName = newLastName,
                    age = newAge,
                    email = userToEdit.email
                )
                userViewModel.updateUser(updatedUser)
                Toast.makeText(requireContext(), "მომხმარებელი განახლდა!", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
            .setNeutralButton("Delete") { dialog, _ ->
                showDeleteConfirmationDialog(userToEdit)
                dialog.dismiss()
            }
            .setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }
            .show()
    }
    private fun showDeleteConfirmationDialog(userToDelete: User) {
        AlertDialog.Builder(requireContext())
            .setTitle("დადასტურება")
            .setMessage("ნამდვილად გსურთ ${userToDelete.firstName}-ის წაშლა?")
            .setPositiveButton("წაშლა") { dialog, _ ->
                userViewModel.deleteUser(userToDelete)
                Toast.makeText(requireContext(), "მომხმარებელი წაიშალა!", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
            .setNegativeButton("გაუქმება") { dialog, _ -> dialog.cancel() }
            .show()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}