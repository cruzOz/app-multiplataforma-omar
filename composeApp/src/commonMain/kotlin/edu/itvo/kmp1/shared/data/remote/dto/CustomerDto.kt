package edu.itvo.kmp1.shared.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CustomerDto(
    @SerialName("id")
    val code: String,
    val name: String,
    val phone: String,
    val email: String,
    val address: String
)