package com.vihu.shop.bff.client

import com.vihu.shop.bff.model.ProductRequest
import com.vihu.shop.bff.model.Product
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.HttpClientErrorException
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

    fun create(request: ProductRequest): Product =
        restClient.post()
            .uri("/products")
            .body(request)
            .retrieve()
            .body<Product>() ?: error("Product service returned an empty response")

    fun update(id: Long, request: ProductRequest): Product? =
        try {
            restClient.put()
                .uri("/products/{id}", id)
                .body(request)
                .retrieve()
                .body<Product>() ?: error("Product service returned an empty response")
        } catch (e: HttpClientErrorException.NotFound) {
            null
        }

    fun delete(id: Long): Boolean {
        try {
            restClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .toBodilessEntity()
            return true
        } catch(e: HttpClientErrorException.NotFound) {
            return false
        }
    }

}