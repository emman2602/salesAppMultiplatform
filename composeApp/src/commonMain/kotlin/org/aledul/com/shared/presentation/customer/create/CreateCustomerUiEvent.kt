package org.aledul.com.shared.presentation.customer.create

sealed interface CreateCustomerUiEvent {
    data class IdChanged(val value: String) : CreateCustomerUiEvent
    data class NameChanged(val value: String) : CreateCustomerUiEvent
    data class EmailChanged(val value: String) : CreateCustomerUiEvent
    data object SaveClicked : CreateCustomerUiEvent
}