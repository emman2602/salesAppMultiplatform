package org.aledul.com.shared.domain.repository

import kotlinx.coroutines.flow.Flow
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.domain.model.Product


interface ProductRepository {
    fun getProducts(): Flow<Resource<List<Product>>>
    suspend fun findProductByCode(code: String): Product
    suspend fun createProduct(product: Product): Product
    suspend fun updateProduct(code: String, product: Product): Product
    suspend fun deleteProduct(code: String)
}