package org.aledul.com.shared.domain.usecase.customer

import org.aledul.com.shared.domain.model.Customer
import org.aledul.com.shared.domain.repository.CustomerRepository

class CreateCustomerUseCase(
    private val repository: CustomerRepository
) {
    suspend operator fun invoke (customer: Customer) {
        val existing = repository.findCustomerById(customer.id)
        require(existing == null) {
            "Customer ${customer.name} with ${customer.id} already exists"
        }
        repository.saveCustomer(customer)
    }
}