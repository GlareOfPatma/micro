package ru.luna.products.usecases.addproduct

import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AddProductUseCase(private val jdbcTemplate: JdbcTemplate) {
    @Transactional
    fun addProducts(products: List<AddProductRequest>) {
        if (products.isEmpty()) return

        val batchSize = minOf(products.size, 1000)

        val preparedQuery = """
            INSERT INTO products (product_name, price, count)
            VALUES (?, ?, ?)
            ON CONFLICT (product_name) 
            DO UPDATE SET 
                count = products.count + EXCLUDED.count,
                price = EXCLUDED.price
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