package com.example.homework20.ui.fragments
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework20.R
import com.example.homework20.api.models.AuthRequest
import com.example.homework20.databinding.FragmentRegisterBinding
import com.example.homework20.ui.viewmodels.auth.AuthEffect
import com.example.homework20.ui.viewmodels.auth.AuthEvent
import com.example.homework20.ui.viewmodels.auth.AuthViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
class RegisterFragment : Fragment(R.layout.fragment_register) {
    private lateinit var viewModel: AuthViewModel
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRegisterBinding.bind(view)
        viewModel = ViewModelProvider(this).get(AuthViewModel::class.java)
        setupListeners()
        observeState()
        observeEffect()
    }
    private fun setupListeners() {
        binding.registerButton.setOnClickListener {
            val email = binding.emailEditText.text.toString()
            val password = binding.passwordEditText.text.toString()
            val repeatPassword = binding.repeatPasswordEditText.text.toString()
            if (email.isNotEmpty() && password.isNotEmpty() && repeatPassword.isNotEmpty()) {
                if (password == repeatPassword) {
                    val request = AuthRequest(email, password)
                    viewModel.onEvent(AuthEvent.RegisterClicked(request))
                } else {
                    Toast.makeText(requireContext(), "პაროლები არ ემთხვევა", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "შეავსეთ ყველა ველი", Toast.LENGTH_SHORT).show()
            }
        }
        binding.backToLoginText.setOnClickListener {
            findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
        }
    }
    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
                binding.registerButton.isEnabled = !state.isLoading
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
                        findNavController().navigate(R.id.action_registerFragment_to_homeFragment)
                    }
                    AuthEffect.NavigateToLogin -> {}
                }
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}