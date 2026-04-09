package ru.luna.orders.domain

import java.math.BigDecimal
import java.util.Date

data class Order(
    val id: Int,
    val state: OrderStates,
    val total_price: BigDecimal,
    val created_at: Date,
)