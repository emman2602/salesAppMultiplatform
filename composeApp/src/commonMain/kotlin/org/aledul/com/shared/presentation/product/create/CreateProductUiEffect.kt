package org.aledul.com.shared.presentation.product.create

sealed interface CreateProductUiEffect {
    data object NavigateBack : CreateProductUiEffect
    data class ShowError(val message: String) : CreateProductUiEffect
    data class ShowSuccess(val message: String) : CreateProductUiEffect
}