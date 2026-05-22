package org.aledul.com.shared.presentation.product.list

import org.aledul.com.shared.domain.model.Product

data class ListProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)