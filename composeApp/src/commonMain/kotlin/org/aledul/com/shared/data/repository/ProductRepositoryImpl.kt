package org.aledul.com.shared.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.data.remote.api.ProductApiService
import org.aledul.com.shared.data.remote.mapper.toDomain
import org.aledul.com.shared.data.remote.mapper.toDto
import org.aledul.com.shared.domain.model.Product
import org.aledul.com.shared.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: ProductApiService
) : ProductRepository {

    override fun getProducts(): Flow<Resource<List<Product>>> = flow {
        emit(Resource.Loading)

        try {
            val products = api.getProducts().map { it.toDomain() }
            emit(Resource.Success(products))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Error al obtener productos"))
        }
    }

    override suspend fun findProductByCode(code: String): Product {
        return api.findProductByCode(code).toDomain()
    }

    override suspend fun createProduct(product: Product): Product {
        return api.saveProduct(product.toDto()).toDomain()
    }

    override suspend fun updateProduct(code: String, product: Product): Product {
        return api.updateProduct(code, product.toDto()).toDomain()
    }

    override suspend fun deleteProduct(code: String) {
        api.deleteProduct(code)
    }
}