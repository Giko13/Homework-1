package com.example.homework18.fragments
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.homework18.R
import com.example.homework18.api.RetrofitClient
import com.example.homework18.databinding.FragmentLoginBinding
import com.example.homework18.models.AuthErrorResponse
import com.example.homework18.models.AuthRequest

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnLogin.setOnClickListener {
            handleLogin()
        }
    }

    private fun handleLogin() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(requireContext(), "გთხოვთ შეავსოთ ყველა ველი", Toast.LENGTH_SHORT).show()
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val request = AuthRequest(email = email, password = password)
                val response = RetrofitClient.authService.loginUser(request)

                CoroutineScope(Dispatchers.Main).launch {
                    if (response.isSuccessful && response.body() != null) {
                        val token = response.body()!!.token
                        showHomeFragment(token)
                    } else {
                        val errorBody = response.errorBody()?.string()
                        val errorResponse = Gson().fromJson(errorBody, AuthErrorResponse::class.java)
                        val errorMessage = errorResponse?.error ?: "ავტორიზაციის შეცდომა"
                        Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_LONG).show()
                    }
                }
            } catch (e: Exception) {
                Log.e("LoginFragment", "Login failed: ${e.message}")
                CoroutineScope(Dispatchers.Main).launch {
                    Toast.makeText(requireContext(), "ქსელური შეცდომა: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun showHomeFragment(token: String) {
        val homeFragment = HomeFragment().apply {
            arguments = Bundle().apply {
                putString("AUTH_TOKEN", token)
            }
        }
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, homeFragment)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}