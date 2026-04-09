package ru.luna.products.domain

import java.math.BigDecimal
import java.util.Date

data class Product(
    val id: Int?,
    val productName: String,
    val price: BigDecimal,
    val count: Int,
    val createdAt: Date?,
)