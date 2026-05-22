package org.aledul.com.shared.domain.usecase.product

import org.aledul.com.shared.domain.model.Product
import org.aledul.com.shared.domain.repository.ProductRepository

class CreateProductUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(product: Product): Product {
        val existing = repository.findProductByCode(product.code)

        require(existing == null) {
            "El producto ${product.name} con código ${product.code} ya existe"
        }

        return repository.createProduct(product)
    }
}