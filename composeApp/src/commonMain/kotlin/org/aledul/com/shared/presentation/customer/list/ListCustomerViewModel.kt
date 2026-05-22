package org.aledul.com.shared.presentation.customer.list

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.aledul.com.shared.core.resource.Resource
import org.aledul.com.shared.domain.usecase.customer.ListCustomerUseCase

class ListCustomerViewModel(
    private val listCustomersUseCase: ListCustomerUseCase
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _uiState = MutableStateFlow(ListCustomerUiState())
    val uiState: StateFlow<ListCustomerUiState> = _uiState

    fun onEvent(event: ListCustomerUiEvent) {
        when (event) {
            ListCustomerUiEvent.LoadCustomers -> loadCustomers()
        }
    }

    private fun loadCustomers() {
        scope.launch {
            listCustomersUseCase().collect { result ->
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
                                customers = result.data,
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