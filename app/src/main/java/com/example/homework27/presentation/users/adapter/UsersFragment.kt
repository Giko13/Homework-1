package com.homework27.presentation.users
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.paging.LoadState
import com.example.homework27.databinding.FragmentUsersBinding
import com.homework27.presentation.users.adapter.UsersPagingAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UsersFragment : Fragment() {
    private var _binding: FragmentUsersBinding? = null
    private val binding get() = _binding!!
    private val viewModel: UsersViewModel by viewModels()
    private lateinit var adapter: UsersPagingAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUsersBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
        observeUsers()
        observeLoaderAndError()
    }
    private fun setupAdapter() {
        adapter = UsersPagingAdapter()
        binding.recyclerView.adapter = adapter
    }
    private fun observeUsers() {
        lifecycleScope.launch {
            viewModel.users.collect { pagingData ->
                adapter.submitData(pagingData)
            }
        }
    }
    private fun observeLoaderAndError() {

        adapter.addLoadStateListener { loadState ->

            // Loader
            binding.progressBar.visibility =
                if (loadState.refresh is LoadState.Loading) View.VISIBLE else View.GONE

            // Error
            val error = loadState.refresh as? LoadState.Error
            if (error != null) {
                binding.tvError.visibility = View.VISIBLE
                binding.tvError.text = error.error.localizedMessage
            } else {
                binding.tvError.visibility = View.GONE
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
