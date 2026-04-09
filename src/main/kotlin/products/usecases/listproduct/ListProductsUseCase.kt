package ru.luna.products.usecases.listproduct

import org.springframework.jdbc.core.DataClassRowMapper
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.luna.products.domain.Product

@Service
class ListProductsUseCase(private val jdbcTemplate: JdbcTemplate) {

    private val mapper = DataClassRowMapper.newInstance(Product::class.java)

    @Transactional(readOnly = true)
    fun getProducts(id: Int? = null): List<Product> {
        val sql = buildString {
            append("SELECT id, product_name as productName, price, count, created_at as createdAt FROM products")
            if (id != null) append(" WHERE id = ?")
        }

        return if (id != null) {
            jdbcTemplate.query(sql, mapper, id)
        } else {
            jdbcTemplate.query(sql, mapper)
        }
    }
}