package org.aledul.com.shared.data.remote.mapper

import org.aledul.com.shared.data.remote.dto.CustomerDto
import org.aledul.com.shared.domain.model.Customer


fun CustomerDto.toDomain(): Customer {
    return Customer(
        id,
        name,
        email
    )
}

fun Customer.toDto(): CustomerDto{
    return CustomerDto(
        id,
        name,
        email
    )
}