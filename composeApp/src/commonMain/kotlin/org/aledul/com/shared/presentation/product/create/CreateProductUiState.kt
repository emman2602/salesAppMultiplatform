package org.aledul.com.shared.presentation.product.create

data class CreateProductUiState(
    val code: String = "",
    val name: String = "",
    val description: String = "",
    val category: String = "",
    val price: String = "",
    val stock: String = "",
    val taxable: Boolean = false,
    val isLoading: Boolean = false
)