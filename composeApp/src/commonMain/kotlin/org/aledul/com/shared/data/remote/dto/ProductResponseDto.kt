package org.aledul.com.shared.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductResponseDto(
    val success: Boolean,
    val data: List<ProductDto>
)