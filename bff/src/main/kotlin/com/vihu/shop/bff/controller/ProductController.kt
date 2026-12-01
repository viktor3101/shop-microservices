package com.vihu.shop.bff.controller

import com.vihu.shop.bff.client.ProductClient
import com.vihu.shop.bff.model.ProductRequest
import com.vihu.shop.bff.model.Product
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/products")
class ProductController(private val productClient: ProductClient) {
    @GetMapping
    fun getAll(): List<Product> = productClient.getAll()

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody request: ProductRequest): Product =
        productClient.create(request)


    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: ProductRequest) =
        productClient.update(id, request) ?: throw ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "No product with id $id exists"
        )

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        val itemDeleted: Boolean = productClient.delete(id)
        if (!itemDeleted) throw ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "No product with id $id exists"
        )
    }
}