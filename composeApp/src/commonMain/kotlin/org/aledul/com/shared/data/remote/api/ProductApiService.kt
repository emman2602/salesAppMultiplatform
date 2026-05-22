package org.aledul.com.shared.data.remote.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.aledul.com.shared.core.constants.ApiConstants
import org.aledul.com.shared.data.remote.dto.ProductDto
import org.aledul.com.shared.data.remote.dto.ProductResponseDto
import org.aledul.com.shared.data.remote.dto.ProductSingleResponseDto

class ProductApiService(
    private val client: HttpClient
) {
    suspend fun getProducts(): List<ProductDto> {
        return client
            .get("${ApiConstants.BASE_URL}/products")
            .body<ProductResponseDto>()
            .data
    }

    suspend fun findProductByCode(code: String): ProductDto {
        return client
            .get("${ApiConstants.BASE_URL}/products/$code")
            .body<ProductSingleResponseDto>()
            .data
    }

    suspend fun saveProduct(product: ProductDto): ProductDto {
        return client.post("${ApiConstants.BASE_URL}/products") {
            contentType(ContentType.Application.Json)
            setBody(product)
        }.body<ProductSingleResponseDto>().data
    }

    suspend fun updateProduct(code: String, product: ProductDto): ProductDto {
        return client.put("${ApiConstants.BASE_URL}/products/$code") {
            contentType(ContentType.Application.Json)
            setBody(product)
        }.body<ProductSingleResponseDto>().data
    }

    suspend fun deleteProduct(code: String) {
        client.delete("${ApiConstants.BASE_URL}/products/$code")
    }
}