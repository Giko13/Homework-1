package com.example.homework20.ui.fragments
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework20.R
import com.example.homework20.databinding.FragmentHomeBinding
import com.example.homework20.ui.adapters.UserAdapter
import com.example.homework20.ui.viewmodels.home.HomeEffect
import com.example.homework20.ui.viewmodels.home.HomeEvent
import com.example.homework20.ui.viewmodels.home.HomeViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
class HomeFragment : Fragment(R.layout.fragment_home) {
    private lateinit var viewModel: HomeViewModel
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val userAdapter by lazy { UserAdapter(emptyList()) }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)
        viewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        setupRecyclerView()
        setupListeners()
        observeState()
        observeEffect()
    }

    private fun setupRecyclerView() {
        binding.userRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = userAdapter
        }
    }

    private fun setupListeners() {
        binding.logoutButton.setOnClickListener {
            viewModel.onEvent(HomeEvent.LogoutClicked)
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                if (state.hasLoadedAllData) {
                    userAdapter.updateData(state.users)

                    state.profileUser?.let { user ->
                        binding.profileNameTextView.text =
                            getString(R.string.user_full_name, user.firstName, user.lastName)
                        binding.profileEmailTextView.text = user.email
                    }
                    binding.resourceCountTextView.text =
                        getString(R.string.resource_count, state.resources.size)
                }
            }
        }
    }

    private fun observeEffect() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.effect.collectLatest { effect ->
                when (effect) {
                    is HomeEffect.ShowToast -> {
                        Toast.makeText(requireContext(), effect.message, Toast.LENGTH_LONG).show()
                    }

                    HomeEffect.NavigateToLogin -> {
                        findNavController().navigate(R.id.action_homeFragment_to_loginFragment)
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