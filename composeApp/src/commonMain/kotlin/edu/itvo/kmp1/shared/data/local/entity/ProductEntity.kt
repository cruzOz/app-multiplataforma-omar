package edu.itvo.kmp1.shared.data.local.entity

data class ProductEntity(
    val code: String,
    val description: String,
    val category: String,
    val price: Double,
    val stock: Int,
    val taxable: Boolean
)