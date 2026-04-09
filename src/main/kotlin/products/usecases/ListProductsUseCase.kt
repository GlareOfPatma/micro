package ru.luna.products.usecases

import org.springframework.jdbc.core.DataClassRowMapper
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.luna.products.domain.Product

@Service
class ListProductsUseCase(private val jdbcTemplate: JdbcTemplate) {

    private val mapper = DataClassRowMapper.newInstance(Product::class.java)

    @Transactional(readOnly = true)
    fun getProducts(id: Int?): List<Product> {
        return if (id == null) {
            jdbcTemplate.query(
                "select id, product_name as productName, price, count, created_at as createdAt from products",
                mapper
            )
        } else {
            jdbcTemplate.query(
                "select id, product_name as productName, price, count, created_at as createdAt from products where id = ?",
                mapper,
                id
            )
        }
    }
}