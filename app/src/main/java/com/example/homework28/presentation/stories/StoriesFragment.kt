package com.example.homework28.presentation.stories
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework28.MainApplication
import com.example.homework28.databinding.FragmentStoriesBinding
import com.example.homework28.presentation.utils.ViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class StoriesFragment : Fragment() {

    private var _binding: FragmentStoriesBinding? = null
    private val binding get() = _binding!!
    private val storiesAdapter = StoriesAdapter()
    private val viewModel: StoriesViewModel by viewModels {
        ViewModelFactory(
            (requireActivity().application as MainApplication).repository
        )
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStoriesBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupStoriesRecyclerView()
        observeStories()
    }
    private fun setupStoriesRecyclerView() {
        binding.rvStories.apply {
            adapter = storiesAdapter
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        }
    }
    private fun observeStories() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.storiesFlow.collectLatest {
                storiesAdapter.submitList(it)
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}