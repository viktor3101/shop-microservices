package com.vihu.shop.bff.client

import com.vihu.shop.bff.model.CreateProductRequest
import com.vihu.shop.bff.model.Product
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body

@Component
class ProductClient(
    builder: RestClient.Builder,
    @Value("\${product-service.url}") baseUrl: String
) {
    private val restClient = builder.baseUrl(baseUrl).build()

    fun getAll(): List<Product> =
        restClient.get()
            .uri("/products")
            .retrieve()
            .body<List<Product>>() ?: emptyList()

    fun create(request: CreateProductRequest): Product =
        restClient.post()
            .uri("/products")
            .body(request)
            .retrieve()
            .body<Product>() ?: error("Product service returned an empty response")
}