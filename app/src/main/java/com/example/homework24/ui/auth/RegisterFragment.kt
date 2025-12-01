package com.homework24.ui.auth
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.homework24.R
import com.homework24.data.api.RetrofitClient
import com.homework24.data.model.RegisterRequest
import com.homework24.data.repository.AuthRepository
import com.homework24.databinding.FragmentRegisterBinding
import com.homework24.utils.Resource
import kotlinx.coroutines.launch
class RegisterFragment : Fragment(R.layout.fragment_register) {
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private val repository by lazy {
        AuthRepository(RetrofitClient.authService)
    }
    private val viewModel: AuthViewModel by viewModels {
        AuthViewModelFactory(repository)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRegisterBinding.bind(view)
        binding.registerBtn.setOnClickListener {
            val email = binding.emailEt.text.toString()
            val password = binding.passwordEt.text.toString()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                viewModel.register(RegisterRequest(email, password))
            } else {
                Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }

        setupObservers()
    }
    private fun setupObservers() {
        viewModel.registerStatus.observe(viewLifecycleOwner) { result ->
            when (result) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.registerBtn.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.registerBtn.isEnabled = true
                    Toast.makeText(context, "Registration successful!", Toast.LENGTH_SHORT).show()
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.registerBtn.isEnabled = true
                    Toast.makeText(context, result.message, Toast.LENGTH_LONG).show()
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.navigateToLoginFromRegister.collect { shouldNavigate ->
                    if (shouldNavigate) {
                        findNavController().navigate(R.id.action_registerFragment_to_logInFragment)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}