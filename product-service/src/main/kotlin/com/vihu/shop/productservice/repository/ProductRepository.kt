package com.vihu.shop.productservice.repository

import com.vihu.shop.productservice.model.Product
import org.springframework.data.jpa.repository.JpaRepository

interface ProductRepository : JpaRepository<Product, Long> {
    fun findByCategoryIgnoreCase(category: String): List<Product>
}