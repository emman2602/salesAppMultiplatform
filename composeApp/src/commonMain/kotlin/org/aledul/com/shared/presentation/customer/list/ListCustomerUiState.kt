package org.aledul.com.shared.presentation.customer.list

import org.aledul.com.shared.domain.model.Customer

data class ListCustomerUiState(
    val isLoading: Boolean = false,
    val customers: List<Customer> = emptyList(),
    val error: String? = null
)