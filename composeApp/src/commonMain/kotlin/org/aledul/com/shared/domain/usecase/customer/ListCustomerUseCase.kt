package org.aledul.com.shared.domain.usecase.customer

import kotlinx.coroutines.flow.Flow
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.domain.model.Customer
import org.aledul.com.shared.domain.repository.CustomerRepository

class ListCustomerUseCase (
    private val repository: CustomerRepository
){
    operator fun invoke(): Flow<Resource<List<Customer>>>{
        return repository.getCustomers()
    }
}
