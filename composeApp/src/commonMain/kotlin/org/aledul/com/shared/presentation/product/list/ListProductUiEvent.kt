package org.aledul.com.shared.presentation.product.list

sealed interface ListProductUiEvent {
    data object LoadProducts : ListProductUiEvent
}