package com.example.homework14
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework14.databinding.FragmentOrderListBinding
import com.google.android.material.button.MaterialButton

class OrderListFragment : Fragment() {
    private var _binding: FragmentOrderListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrderViewModel by activityViewModels()
    private lateinit var orderAdapter: OrderAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrderListBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupListeners()
        observeViewModel()
        updateFilterButtons(viewModel.currentFilterStatus)
    }
    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter(emptyList()) { orderId ->
            viewModel.updateOrderStatus(orderId)
            updateFilterButtons(viewModel.currentFilterStatus)
        }

        binding.recyclerViewOrders.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = orderAdapter
        }
    }
    private fun setupListeners() {
        binding.btnAll.setOnClickListener {
            viewModel.filterOrders(null)
            updateFilterButtons(null)
        }
        binding.btnPending.setOnClickListener {
            viewModel.filterOrders(OrderStatus.PENDING)
            updateFilterButtons(OrderStatus.PENDING)
        }
        binding.btnDelivered.setOnClickListener {
            viewModel.filterOrders(OrderStatus.DELIVERED)
            updateFilterButtons(OrderStatus.DELIVERED)
        }
        binding.btnCanceled.setOnClickListener {
            viewModel.filterOrders(OrderStatus.CANCELED)
            updateFilterButtons(OrderStatus.CANCELED)
        }
    }

    private fun observeViewModel() {
        viewModel.filteredOrders.observe(viewLifecycleOwner) { orders ->
            orderAdapter.updateOrders(orders)
        }
    }

    private fun updateFilterButtons(activeStatus: OrderStatus?) {
        val buttons = listOf(
            binding.btnAll to null,
            binding.btnPending to OrderStatus.PENDING,
            binding.btnDelivered to OrderStatus.DELIVERED,
            binding.btnCanceled to OrderStatus.CANCELED
        )
        val activeColor = Color.parseColor("#333333")
        val inactiveColor = Color.parseColor("#000000")
        for ((button, status) in buttons) {
            val isActive = (status == activeStatus)
            if (isActive) {
                button.setBackgroundColor(activeColor)
                button.setTextColor(Color.WHITE)
            } else {
                button.setBackgroundColor(Color.TRANSPARENT)
                button.setTextColor(inactiveColor)
                (button as? MaterialButton)?.setStrokeWidth(0)
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}