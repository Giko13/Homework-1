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
import androidx.navigation.fragment.navArgs
import com.example.homework10.R
import com.example.homework10.databinding.FragmentUserDetailsBinding

class UserDetailsFragment : Fragment() {

    private var _binding: FragmentUserDetailsBinding? = null
    private val binding get() = _binding!!
    private val userViewModel: UserViewModel by activityViewModels()
    private val args: UserDetailsFragmentArgs by navArgs()
    private lateinit var currentUser: User

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        currentUser = args.userObject

        displayUserDetails(currentUser)
        binding.btnEditUser.setOnClickListener { showEditDialog() }
        binding.btnDeleteUser.setOnClickListener { showDeleteConfirmationDialog() }
    }
    private fun displayUserDetails(user: User) {
        binding.tvFullName.text = "${user.firstName} ${user.lastName}"
        binding.tvEmailDetails.text = "Email: ${user.email}"
        binding.tvAgeDetails.text = "Age: ${user.age}"
    }
    private fun showEditDialog() {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_user_crud, null)
        val etFirstName: EditText = dialogView.findViewById(R.id.et_dialog_first_name)
        val etLastName: EditText = dialogView.findViewById(R.id.et_dialog_last_name)
        val etAge: EditText = dialogView.findViewById(R.id.et_dialog_age)
        val etEmail: EditText = dialogView.findViewById(R.id.et_dialog_email)

        etFirstName.setText(currentUser.firstName)
        etLastName.setText(currentUser.lastName)
        etAge.setText(currentUser.age.toString())
        etEmail.setText(currentUser.email)
        etEmail.isEnabled = false

        val dialog = AlertDialog.Builder(requireContext())
            .setTitle("Edit User")
            .setView(dialogView)
            .setPositiveButton("Update") { dialog, _ ->
                val newFirstName = etFirstName.text.toString().trim()
                val newLastName = etLastName.text.toString().trim()
                val newAgeString = etAge.text.toString().trim()
                val newEmail = etEmail.text.toString().trim()
                val newAge = newAgeString.toIntOrNull()

                if (newFirstName.isEmpty() || newLastName.isEmpty() || newAge == null || newEmail.isEmpty()) {
                    Toast.makeText(requireContext(), "ყველა ველი უნდა იყოს შევსებული.", Toast.LENGTH_LONG).show()
                    return@setPositiveButton
                }
                val updatedUser = User(
                    firstName = newFirstName,
                    lastName = newLastName,
                    age = newAge,
                    email = newEmail
                )
                userViewModel.updateUser(updatedUser)
                currentUser = updatedUser
                displayUserDetails(updatedUser)
                Toast.makeText(requireContext(), "მომხმარებელი განახლდა!", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.cancel()
            }
            .create()

        dialog.show()
    }

    private fun showDeleteConfirmationDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("დადასტურება")
            .setMessage("ნამდვილად გსურთ ${currentUser.firstName}-ის წაშლა?")
            .setPositiveButton("წაშლა") { dialog, _ ->
                userViewModel.deleteUser(currentUser)

                Toast.makeText(requireContext(), "მომხმარებელი წაიშალა!", Toast.LENGTH_SHORT).show()

                findNavController().popBackStack()
                dialog.dismiss()
            }
            .setNegativeButton("გაუქმება") { dialog, _ ->
                dialog.cancel()
            }
            .show()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}