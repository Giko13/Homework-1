package com.example.homework14
object OrderDataSource {

    private val orderList = mutableListOf(
        Order("1524", "13/05/2021", "IK287368838", 2, "$110", OrderStatus.PENDING),
        Order("1679", "12/05/2021", "IK2873218897", 3, "$230", OrderStatus.PENDING),
        Order("1671", "10/05/2021", "IK237668820", 5, "$490", OrderStatus.PENDING),
        Order("1525", "14/05/2021", "IK287368839", 1, "$90", OrderStatus.DELIVERED),
        Order("1829", "15/05/2021", "IK287368831", 2, "$210", OrderStatus.CANCELED),
        Order("1824", "16/05/2021", "IK292918812", 4, "$120", OrderStatus.CANCELED),
    )

    fun getOrders(): List<Order> {
        return orderList.toList().reversed()
    }
    fun updateOrderStatus(orderId: String) {
        val index = orderList.indexOfFirst { it.id == orderId }
        if (index != -1) {
            val currentOrder = orderList[index]
            val newStatus = when (currentOrder.status) {
                OrderStatus.PENDING -> OrderStatus.DELIVERED
                OrderStatus.DELIVERED -> OrderStatus.PENDING
                OrderStatus.CANCELED -> OrderStatus.PENDING
            }
            orderList[index] = currentOrder.copy(status = newStatus)
        }
    }
}