package com.vihu.shop.productservice.dto

data class CreateProductRequest(
    val name: String,
    val price: Double,
    val category: String
)
