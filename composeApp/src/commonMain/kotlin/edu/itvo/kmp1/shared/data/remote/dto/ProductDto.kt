package edu.itvo.kmp1.shared.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val code: String,
    val description: String,
    val category: String,
    val price: Double,
    val stock: Int,
    val taxable: Boolean
)