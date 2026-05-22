package org.aledul.com.shared.data.remote.mapper

import org.aledul.com.shared.data.remote.dto.ProductDto
import org.aledul.com.shared.domain.model.Product
import kotlin.code
import kotlin.text.category

fun ProductDto.toDomain(): Product {
    return Product(
        code,
        name,
        description,
        category,
        price,
        stock,
        taxable
    )
}

fun Product.toDto(): ProductDto {
    return ProductDto(
        code,
        name,
        description,
        category,
        price,
        stock,
        taxable
    )
}