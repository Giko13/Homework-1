package com.example.homework15.ui.orders
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework15.data.Order
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MyOrdersViewModel : ViewModel() {
    private val _activeOrders = MutableStateFlow<List<Order>>(emptyList())
    val activeOrders: StateFlow<List<Order>> = _activeOrders
    private val _completedOrders = MutableStateFlow<List<Order>>(emptyList())
    val completedOrders: StateFlow<List<Order>> = _completedOrders
    init {
        loadOrders()
    }

    private fun loadOrders() {
        viewModelScope.launch {
            val allOrders = dummyOrderData()
            _activeOrders.value = allOrders.filter { !it.isCompleted }
            _completedOrders.value = allOrders.filter { it.isCompleted }
        }
    }
    private fun dummyOrderData(): List<Order> {
        return listOf(
            Order(1, "Modern Wingback", 280.00, "Black", 2, "chair_black", true, true),
            Order(2, "Wooden Chair", 140.00, "Brown", 3, "chair_wooden", true, false),
            Order(3, "Mirrored Reflector", 90.00, "Black", 1, "reflector_black", true, false),
            Order(4, "Mini Bookshelf", 120.00, "Brown", 1, "bookshelf_brown", true, false),
            Order(5, "Cabinet Gold", 550.00, "Gold", 1, "cabinet_gold", false, false),
            Order(6, "Blue Fabric Chair", 320.00, "Blue", 1, "chair_blue_fabric", false, false)
        )
    }
}