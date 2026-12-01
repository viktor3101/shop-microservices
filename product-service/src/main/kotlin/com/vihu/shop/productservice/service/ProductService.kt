package com.vihu.shop.productservice.service

import com.vihu.shop.productservice.dto.ProductRequest
import com.vihu.shop.productservice.model.Product
import com.vihu.shop.productservice.repository.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.data.repository.findByIdOrNull

@Service
class ProductService(private val productRepository: ProductRepository) {


    fun getAll(): List<Product> = productRepository.findAll()

    fun getById(id: Long): Product? = productRepository.findByIdOrNull(id)

    fun getByCategory(category: String): List<Product> = productRepository.findByCategoryIgnoreCase(category)

    fun create(request: ProductRequest): Product =
        productRepository.save(
            Product(
                name = request.name,
                price = request.price,
                category = request.category
            )
        )

    fun update(id: Long, request: ProductRequest): Product? {
        val product = productRepository.findByIdOrNull(id) ?: return null
        product.name = request.name
        product.price = request.price
        product.category = request.category
        return productRepository.save(product)
    }

    fun delete(id: Long): Boolean {
        val product = productRepository.findByIdOrNull(id) ?: return false
        productRepository.delete(product)
        return true
    }
}
