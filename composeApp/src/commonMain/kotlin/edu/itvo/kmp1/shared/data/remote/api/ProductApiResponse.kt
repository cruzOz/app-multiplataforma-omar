package edu.itvo.kmp1.shared.data.remote.api

import edu.itvo.kmp1.shared.data.remote.dto.ProductDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ProductApiResponse(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getProducts(): List<ProductDto> =
        client.get("$baseUrl/products.php").body()

    suspend fun saveProduct(product: ProductDto): ProductDto =
        client.post("$baseUrl/products.php") {
            contentType(ContentType.Application.Json)
            setBody(product)
        }.body()

    suspend fun updateProduct(id: String, product: ProductDto): ProductDto =
        client.put("$baseUrl/products.php") {
            parameter("id", id)
            contentType(ContentType.Application.Json)
            setBody(product)
        }.body()

    suspend fun deleteProduct(id: String) {
        client.delete("$baseUrl/products.php") {
            parameter("id", id)
        }
    }
}