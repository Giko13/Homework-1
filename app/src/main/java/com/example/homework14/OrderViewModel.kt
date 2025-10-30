package com.example.homework14
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class OrderViewModel : ViewModel() {
    var currentFilterStatus: OrderStatus? = null
    private val _filteredOrders = MutableLiveData<List<Order>>()
    val filteredOrders: LiveData<List<Order>> = _filteredOrders
    init {
        filterOrders(null)
    }
    fun filterOrders(status: OrderStatus?) {
        currentFilterStatus = status
        val filteredList = if (status == null) {
            OrderDataSource.getOrders()
        } else {
            OrderDataSource.getOrders().filter { it.status == status }
        }
        _filteredOrders.value = filteredList
    }
    fun updateOrderStatus(orderId: String) {
        OrderDataSource.updateOrderStatus(orderId)
        filterOrders(currentFilterStatus)
    }
}