package com.example.homework15.ui.orders
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework15.R
import com.example.homework15.data.Order
import kotlinx.coroutines.launch

class OrderListFragment : Fragment(R.layout.fragment_order_list), OrderActionListener {
    private val viewModel: MyOrdersViewModel by viewModels({ requireParentFragment() })
    private lateinit var orderAdapter: OrderAdapter
    private val isCompleted: Boolean by lazy {
        arguments?.getBoolean(ARG_IS_COMPLETED) ?: false
    }
    override fun onViewCreated(view: View, savedInstanceStateState: Bundle?) {
        super.onViewCreated(view, savedInstanceStateState)
        orderAdapter = OrderAdapter(this)
        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recycler_view_orders)
        recyclerView.apply {
            adapter = orderAdapter
            layoutManager = LinearLayoutManager(context)
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                if (isCompleted) {
                    viewModel.completedOrders.collect { orderList ->
                        orderAdapter.submitList(orderList)
                    }
                } else {
                    viewModel.activeOrders.collect { orderList ->
                        orderAdapter.submitList(orderList)
                    }
                }
            }
        }
    }

    override fun onReviewClicked(order: Order) {
        ReviewFragment.newInstance(order.id).show(parentFragmentManager, "ReviewTag")
    }
    override fun onBuyAgainClicked(order: Order) {
    }
    companion object {
        private const val ARG_IS_COMPLETED = "is_completed_key"
        fun newInstance(isCompleted: Boolean): OrderListFragment {
            val fragment = OrderListFragment()
            val args = Bundle()
            args.putBoolean(ARG_IS_COMPLETED, isCompleted)
            fragment.arguments = args
            return fragment
        }
    }
}