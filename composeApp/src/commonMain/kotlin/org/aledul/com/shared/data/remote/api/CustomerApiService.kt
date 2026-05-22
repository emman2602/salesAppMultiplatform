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
import org.aledul.com.shared.data.remote.dto.CustomerDto




class CustomerApiService(
    private val client: HttpClient
) {
    suspend fun getCustomers(): List<CustomerDto> {
        return client
            .get("${ApiConstants.BASE_URL}/customers")
            .body<List<CustomerDto>>()
    }

    suspend fun findCustomerById(id: String): CustomerDto {
        return client
            .get("${ApiConstants.BASE_URL}/customers/$id")
            .body<CustomerDto>()
    }

    suspend fun saveCustomer(customer: CustomerDto): CustomerDto {
        return client.post("${ApiConstants.BASE_URL}/customers") {
            contentType(ContentType.Application.Json)
            setBody(customer)
        }.body<CustomerDto>()
    }

    suspend fun updateCustomer(id: String, customer: CustomerDto): CustomerDto {
        return client.put("${ApiConstants.BASE_URL}/customers/$id") {
            contentType(ContentType.Application.Json)
            setBody(customer)
        }.body<CustomerDto>()
    }

    suspend fun deleteCustomer(id: String) {
        client.delete("${ApiConstants.BASE_URL}/customers/$id")
    }
}