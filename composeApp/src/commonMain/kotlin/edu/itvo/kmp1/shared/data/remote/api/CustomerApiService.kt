package edu.itvo.kmp1.shared.data.remote.api

import edu.itvo.kmp1.shared.data.remote.dto.CustomerDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType

class CustomerApiService(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getCustomers(): List<CustomerDto> =
        client.get("$baseUrl/customers.php").body()

    suspend fun saveCustomer(customer: CustomerDto): CustomerDto =
        client.post("$baseUrl/customers.php") {
            contentType(ContentType.Application.Json)
            setBody(customer)
        }.body()

    suspend fun updateCustomer(id: String, customer: CustomerDto): CustomerDto =
        client.put("$baseUrl/customers.php") {
            parameter("id", id)
            contentType(ContentType.Application.Json)
            setBody(customer)
        }.body()

    suspend fun deleteCustomer(id: String) {
        client.delete("$baseUrl/customers.php") {
            parameter("id", id)
        }
    }
}