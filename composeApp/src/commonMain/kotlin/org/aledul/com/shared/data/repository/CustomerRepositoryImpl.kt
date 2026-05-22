package org.aledul.com.shared.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.data.remote.api.CustomerApiService
import org.aledul.com.shared.data.remote.mapper.toDomain
import org.aledul.com.shared.data.remote.mapper.toDto
import org.aledul.com.shared.domain.model.Customer
import org.aledul.com.shared.domain.repository.CustomerRepository

class CustomerRepositoryImpl(
    private val api: CustomerApiService
) : CustomerRepository {

    override fun getCustomers(): Flow<Resource<List<Customer>>> = flow {
        emit(Resource.Loading)

        try {
            val customers = api.getCustomers().map { it.toDomain() }
            emit(Resource.Success(customers))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Error al obtener clientes"))
        }
    }

    override suspend fun saveCustomer(customer: Customer): Customer {
        return api.saveCustomer(customer.toDto()).toDomain()
    }

    override suspend fun findCustomerById(idCustomer: String): Customer? {
        return try {
            api.findCustomerById(idCustomer).toDomain()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun updateCustomer(
        idCustomer: String,
        customer: Customer
    ): Customer {
        return api.updateCustomer(
            id = idCustomer,
            customer = customer.toDto()
        ).toDomain()
    }

    override suspend fun deleteCustomer(idCustomer: String) {
        api.deleteCustomer(idCustomer)
    }
}