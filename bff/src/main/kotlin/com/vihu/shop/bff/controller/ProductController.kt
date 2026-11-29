package com.vihu.shop.bff.controller

import com.vihu.shop.bff.client.ProductClient
import com.vihu.shop.bff.model.CreateProductRequest
import com.vihu.shop.bff.model.Product
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/products")
class ProductController(private val productClient: ProductClient) {
    @GetMapping
    fun getAll(): List<Product> = productClient.getAll()

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody request: CreateProductRequest): Product =
        productClient.create(request)
}