package ru.luna.products

import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import ru.luna.products.domain.Product
import ru.luna.products.usecases.addproduct.AddProductRequest
import ru.luna.products.usecases.addproduct.AddProductUseCase
import ru.luna.products.usecases.listproduct.ListProductsUseCase

@RestController
@RequestMapping("/products")
class ProductController(
    private val listProductsUseCase: ListProductsUseCase,
    private val addProductUseCase: AddProductUseCase,
) {

    @GetMapping
    fun getProducts(@RequestParam(required = false) id: Int?): List<Product> =
        listProductsUseCase.getProducts(id)


    @PostMapping("/add")
    fun addProduct(@Valid @RequestBody products: List<AddProductRequest>) =
        addProductUseCase.addProducts(products = products)
}
