package org.aledul.com.shared.presentation.customer.list

sealed interface ListCustomerUiEvent {
    data object LoadCustomers : ListCustomerUiEvent
}