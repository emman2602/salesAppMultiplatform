package org.aledul.com.shared.presentation.customer.create

sealed interface CreateCustomerUiEffect {
    data object NavigateBack : CreateCustomerUiEffect

    data class ShowError(
        val message: String
    ) : CreateCustomerUiEffect

    data class ShowSuccess(
        val message: String
    ) : CreateCustomerUiEffect
}