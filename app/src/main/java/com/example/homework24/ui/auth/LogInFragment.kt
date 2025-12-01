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
import com.homework24.data.model.LoginRequest
import com.homework24.data.repository.AuthRepository
import com.homework24.databinding.FragmentLogInBinding
import com.homework24.utils.Resource
import com.homework24.utils.TokenManager
import kotlinx.coroutines.launch
class LogInFragment : Fragment(R.layout.fragment_log_in) {
    private var _binding: FragmentLogInBinding? = null
    private val binding get() = _binding!!
    private lateinit var tokenManager: TokenManager
    private val repository by lazy {
        AuthRepository(RetrofitClient.authService)
    }
    private val viewModel: AuthViewModel by viewModels {
        AuthViewModelFactory(repository)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLogInBinding.bind(view)
        tokenManager = TokenManager(requireContext())
        binding.loginBtn.setOnClickListener {
            val email = binding.emailEt.text.toString()
            val password = binding.passwordEt.text.toString()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                viewModel.logIn(LoginRequest(email, password))
            } else {
                Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }
        binding.registerBtn.setOnClickListener {
            findNavController().navigate(R.id.action_logInFragment_to_registerFragment)
        }
        setupObservers()
    }
    private fun setupObservers() {
        viewModel.loginStatus.observe(viewLifecycleOwner) { result ->
            when (result) {
                is Resource.Loading -> {
                    // binding.progressBar.visibility = View.VISIBLE
                    binding.loginBtn.isEnabled = false
                }
                is Resource.Success -> {
                    // binding.progressBar.visibility = View.GONE
                    binding.loginBtn.isEnabled = true
                }
                is Resource.Error -> {
                    // binding.progressBar.visibility = View.GONE
                    binding.loginBtn.isEnabled = true
                    Toast.makeText(context, result.message, Toast.LENGTH_LONG).show()
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.navigateToHome.collect { token ->
                    tokenManager.saveToken(token)
                    findNavController().navigate(R.id.action_logInFragment_to_homeFragment)
                    Toast.makeText(context, "Successfully Logged In!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}