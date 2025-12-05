package com.example.summery6.presentation.home
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.summery6.data.repository.WorkspaceRepositoryImpl
import com.example.summery6.databinding.FragmentHomeBinding
import com.example.summery6.presentation.adapters.WorkspaceAdapter
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private val repository = WorkspaceRepositoryImpl()
    private lateinit var adapter: WorkspaceAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = WorkspaceAdapter()
        binding.rvWorkspaces.adapter = adapter
        binding.rvWorkspaces.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        loadData()
    }

    private fun loadData() {
        lifecycleScope.launch {
            val list = repository.getWorkspaces()
            adapter.submitList(list)
        }
    }
}
