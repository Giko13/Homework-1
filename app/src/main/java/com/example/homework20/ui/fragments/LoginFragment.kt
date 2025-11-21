package com.example.homework20.ui.fragments
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework20.R
import com.example.homework20.api.models.AuthRequest
import com.example.homework20.databinding.FragmentLoginBinding
import com.example.homework20.ui.viewmodels.auth.AuthEffect
import com.example.homework20.ui.viewmodels.auth.AuthEvent
import com.example.homework20.ui.viewmodels.auth.AuthViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class LoginFragment : Fragment(R.layout.fragment_login) {

    private lateinit var viewModel: AuthViewModel
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLoginBinding.bind(view)
        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]

        setupListeners()
        observeState()
        observeEffect()
    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                val request = AuthRequest(email = email, password = password)
                viewModel.onEvent(AuthEvent.LoginClicked(request))
            } else {
                Toast.makeText(requireContext(), "შეავსეთ ყველა ველი", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvRegister.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_registerFragment)
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                binding.progressBar.isVisible = state.isLoading
                binding.btnLogin.isEnabled = !state.isLoading
            }
        }
    }

    private fun observeEffect() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.effect.collectLatest { effect ->
                when (effect) {
                    is AuthEffect.ShowSnackbar -> {
                        Toast.makeText(requireContext(), effect.message, Toast.LENGTH_LONG).show()
                    }
                    AuthEffect.NavigateToHome -> {
                        findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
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
