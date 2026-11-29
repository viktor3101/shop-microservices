package com.vihu.shop.productservice.service

import com.vihu.shop.productservice.model.Product
import org.springframework.stereotype.Service

@Service
class ProductService {

    private val products = listOf(
        Product(1, "Tuna steak", 8.5, "food"),
        Product(2, "Air fryer", 120.0, "kitchen"),
        Product(3, "Kombucha lime", 2.5, "drinks")
    )

    fun getAll(): List<Product> = products

    fun getById(id: Long): Product? = products.find { it.id == id }

    fun getByCategory(category: String): List<Product> = products.filter { it.category.equals(category, ignoreCase = true) }
}