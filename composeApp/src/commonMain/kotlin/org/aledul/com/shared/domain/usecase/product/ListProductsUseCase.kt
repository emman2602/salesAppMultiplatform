package org.aledul.com.shared.domain.usecase.product

import kotlinx.coroutines.flow.Flow
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.domain.model.Product
import org.aledul.com.shared.domain.repository.ProductRepository

class ListProductsUseCase(
    private val repository: ProductRepository
) {

    operator fun invoke(): Flow<Resource<List<Product>>> {
        return repository.getProducts()
    }
}