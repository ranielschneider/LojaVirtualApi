package com.ranielschneider.lojavirtualapi

data class Product(
    val category: String,
    val description: String,
    val discountPercentage: Double,
    val id: Int,
    val price: Double,
    val rating: Double,
    val stock: Int,
    val tags: List<String>,
    val thumbnail: String,
    val title: String
)