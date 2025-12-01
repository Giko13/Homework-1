package com.homework24.ui.main
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.paging.PagingData
import androidx.recyclerview.widget.LinearLayoutManager
import com.homework24.R
import com.homework24.data.datastore.UserSettingsManager
import com.homework24.data.repository.TokenManager
import com.homework24.databinding.FragmentHomeBinding
import com.homework24.ui.adapter.UserAdapter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val homeViewModel: HomeViewModel by viewModel()
    private lateinit var userAdapter: UserAdapter
    private lateinit var tokenManager: TokenManager
    private lateinit var userSettingsManager: UserSettingsManager
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tokenManager = TokenManager(requireContext())
        userSettingsManager = UserSettingsManager(requireContext())

        setupRecyclerView()
        setupListeners()
        observeData()
    }
    private fun setupRecyclerView() {
        userAdapter = UserAdapter()
        binding.userRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = userAdapter
        }
    }
    private fun setupListeners() {
        binding.logoutBtn.setOnClickListener {
            tokenManager.clearToken()
            findNavController().navigate(R.id.action_homeFragment_to_logInFragment)
        }
        binding.saveButton.setOnClickListener {
            saveUserSettings()
        }
        binding.readButton.setOnClickListener {
            readUserSettings()
        }
    }
    private fun saveUserSettings() {
        val firstName = binding.firstNameEditText.text.toString()
        val lastName = binding.lastNameEditText.text.toString()
        val email = binding.emailEditText.text.toString()

        if (firstName.isNotBlank() && lastName.isNotBlank() && email.isNotBlank()) {
            lifecycleScope.launch {
                userSettingsManager.saveSettings(firstName, lastName, email)
                Toast.makeText(requireContext(), "მონაცემები შენახულია DataStore-ში", Toast.LENGTH_SHORT).show()
                binding.firstNameEditText.setText("")
                binding.lastNameEditText.setText("")
                binding.emailEditText.setText("")
                binding.readDataTextView.text = ""
            }
        } else {
            Toast.makeText(requireContext(), "გთხოვთ, შეავსოთ ყველა ველი", Toast.LENGTH_SHORT).show()
        }
    }
    private fun readUserSettings() {
        lifecycleScope.launch {
            userSettingsManager.userSettingsFlow.collectLatest { settings ->
                val firstName = settings.firstName
                val lastName = settings.lastName
                val email = settings.email
                if (firstName.isEmpty() && lastName.isEmpty() && email.isEmpty()) {
                    binding.readDataTextView.text = "DataStore ცარიელია"
                    Toast.makeText(requireContext(), "DataStore ცარიელია", Toast.LENGTH_SHORT).show()
                } else {
                    binding.readDataTextView.text =
                        "შენახული მონაცემები:\n" +
                                "სახელი: $firstName\n" +
                                "გვარი: $lastName\n" +
                                "ელ.ფოსტა: $email"
                    binding.firstNameEditText.setText(firstName)
                    binding.lastNameEditText.setText(lastName)
                    binding.emailEditText.setText(email)
                }
            }
        }
    }
    private fun observeData() {
        lifecycleScope.launch {
            homeViewModel.usersFlow.collectLatest { pagingData ->
                userAdapter.submitData(PagingData.empty())
                userAdapter.submitData(pagingData)
            }
        }
        lifecycleScope.launch {
            userAdapter.loadStateFlow.collectLatest { loadStates ->
                val isLoading = loadStates.refresh is androidx.paging.LoadState.Loading
                binding.welcomeTitle.isVisible = !isLoading
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}