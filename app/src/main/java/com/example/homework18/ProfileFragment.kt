package com.example.homework18.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.homework18.R
import com.example.homework18.data.TokenManager
import com.example.homework18.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var tokenManager: TokenManager
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tokenManager = TokenManager(requireContext())
        binding.btnLogout.setOnClickListener {
            handleLogout()
        }
        CoroutineScope(Dispatchers.Main).launch {
            val token = tokenManager.getToken()
            binding.tvTokenStatus.text = if (token != null) {
                "Token-ი წარმატებით ინახება DataStore-ში."
            } else {
                "შეცდომა: Token-ი ვერ მოიძებნა."
            }
        }
    }

    private fun handleLogout() {
        CoroutineScope(Dispatchers.IO).launch {
            tokenManager.clearToken()
            CoroutineScope(Dispatchers.Main).launch {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, WelcomeFragment())
                    .commit()
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}