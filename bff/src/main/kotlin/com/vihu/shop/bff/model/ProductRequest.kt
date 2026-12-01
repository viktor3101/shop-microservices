package com.vihu.shop.bff.model

data class ProductRequest(
    val name: String,
    val price: Double,
    val category: String
)