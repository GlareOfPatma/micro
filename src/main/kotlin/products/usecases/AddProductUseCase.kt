package ru.luna.products.usecases

import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.luna.products.domain.Product

@Service
class AddProductUseCase(private val jdbcTemplate: JdbcTemplate) {
    @Transactional
    fun addProducts(products: List<Product>) {
        if (products.isEmpty()) return

        val batchSize = minOf(products.size, 1000)

        val preparedQuery = """
            INSERT INTO products (product_name, price, count)
            VALUES (?, ?, ?)
            """.trimIndent()

        jdbcTemplate.batchUpdate(
            preparedQuery,
            products,
            batchSize
        ) { preparedStatement, product ->
            preparedStatement.setString(1, product.productName)
            preparedStatement.setBigDecimal(2, product.price)
            preparedStatement.setInt(3, product.count)
        }
    }
}