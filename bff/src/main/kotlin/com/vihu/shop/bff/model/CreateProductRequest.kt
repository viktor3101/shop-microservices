package com.vihu.shop.bff.model

data class CreateProductRequest(
    val name: String,
    val price: Double,
    val category: String
)