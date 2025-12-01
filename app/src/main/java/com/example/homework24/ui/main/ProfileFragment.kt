package com.homework24.ui.main
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.homework24.R
import com.homework24.databinding.FragmentProfileBinding
import com.homework24.utils.TokenManager
class ProfileFragment : Fragment(R.layout.fragment_profile) {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var tokenManager: TokenManager
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProfileBinding.bind(view)
        tokenManager = TokenManager(requireContext())
        binding.logoutBtn.setOnClickListener {
            tokenManager.clearToken()
            findNavController().navigate(R.id.action_profileFragment_to_logInFragment)
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}