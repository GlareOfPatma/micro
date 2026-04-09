package ru.luna.products.usecases.addproduct

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal

data class AddProductRequest(
    @field:NotBlank
    val productName: String,
    @field:PositiveOrZero
    val price: BigDecimal,
    @field:PositiveOrZero
    val count: Int,
)