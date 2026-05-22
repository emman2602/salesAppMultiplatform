package org.aledul.com.shared.presentation.product.list

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.domain.usecase.product.ListProductsUseCase

class ListProductViewModel(
    private val listProductsUseCase: ListProductsUseCase
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _uiState = MutableStateFlow(ListProductUiState())
    val uiState: StateFlow<ListProductUiState> = _uiState

    fun onEvent(event: ListProductUiEvent) {
        when (event) {
            ListProductUiEvent.LoadProducts -> loadProducts()
        }
    }

    private fun loadProducts() {
        scope.launch {
            listProductsUseCase().collect { result ->
                when (result) {
                    Resource.Loading -> {
                        _uiState.update {
                            it.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }

                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                products = result.data,
                                error = null
                            )
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            }
        }
    }

    fun clear() {
        scope.cancel()
    }
}