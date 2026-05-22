package org.aledul.com.shared.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductSingleResponseDto(
    val success: Boolean,
    val data: ProductDto
)