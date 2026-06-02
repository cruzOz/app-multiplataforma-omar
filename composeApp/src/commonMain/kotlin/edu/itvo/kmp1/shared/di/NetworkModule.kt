package edu.itvo.kmp1.shared.di

import edu.itvo.kmp1.shared.data.remote.api.CustomerApiService
import edu.itvo.kmp1.shared.data.remote.api.ProductApiResponse
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class NetworkModule {

    private val baseUrl = "http://192.168.0.160/api-kmp"

    val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                }
            )
        }

        install(Logging)
    }

    val customerApiService = CustomerApiService(
        client = httpClient,
        baseUrl = baseUrl
    )

    val productApiService = ProductApiResponse(
        client = httpClient,
        baseUrl = baseUrl
    )
}