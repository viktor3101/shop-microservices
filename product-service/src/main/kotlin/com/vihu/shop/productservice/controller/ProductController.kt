package com.vihu.shop.productservice.controller

import com.vihu.shop.productservice.dto.ProductRequest
import com.vihu.shop.productservice.model.Product
import com.vihu.shop.productservice.service.ProductService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/products")
class ProductController(private val productService: ProductService) {

    @GetMapping
    fun getAll(@RequestParam(required = false) category: String?): List<Product> =
        if (category == null) productService.getAll()
        else productService.getByCategory(category)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Product = productService.getById(id) ?: throw ResponseStatusException(
        HttpStatus.NOT_FOUND,
        "No product with id $id exists"
    )

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody request: ProductRequest): Product =
        productService.create(request)


    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: ProductRequest): Product =
        productService.update(id, request) ?: throw ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "No product with id $id exists"
        )

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        val itemDeleted: Boolean = productService.delete(id)
        if (!itemDeleted) throw ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "No product with id $id exists"
        )
    }
}