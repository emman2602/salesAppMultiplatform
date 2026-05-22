package org.aledul.com.shared.domain.repository

import kotlinx.coroutines.flow.Flow
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.domain.model.Customer

interface CustomerRepository {
    fun getCustomers(): Flow<Resource<List<Customer>>>
    suspend fun saveCustomer(customer: Customer): Customer
    suspend fun findCustomerById(idCustomer: String): Customer?
    suspend fun updateCustomer(idCustomer: String, customer: Customer): Customer
    suspend fun deleteCustomer(idCustomer: String)

}