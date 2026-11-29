package com.vihu.shop.productservice.service

import com.vihu.shop.productservice.dto.CreateProductRequest
import com.vihu.shop.productservice.model.Product
import com.vihu.shop.productservice.repository.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.data.repository.findByIdOrNull

@Service
class ProductService(private val productRepository: ProductRepository) {


    fun getAll(): List<Product> = productRepository.findAll()

    fun getById(id: Long): Product? = productRepository.findByIdOrNull(id)

    fun getByCategory(category: String): List<Product> = productRepository.findByCategoryIgnoreCase(category)

    fun create(request: CreateProductRequest): Product =
        productRepository.save(
            Product(
                name = request.name,
                price = request.price,
                category = request.category
            )
        )
}