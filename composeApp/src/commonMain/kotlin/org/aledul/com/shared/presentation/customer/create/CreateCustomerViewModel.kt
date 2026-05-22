package org.aledul.com.shared.presentation.customer.create

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.aledul.com.shared.domain.model.Customer
import org.aledul.com.shared.domain.usecase.customer.CreateCustomerUseCase

class CreateCustomerViewModel(
    private val createCustomerUseCase: CreateCustomerUseCase
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _state = MutableStateFlow(CreateCustomerUiState())
    val state: StateFlow<CreateCustomerUiState> = _state

    private val _effect = MutableSharedFlow<CreateCustomerUiEffect>()
    val effect: SharedFlow<CreateCustomerUiEffect> = _effect

    fun onEvent(event: CreateCustomerUiEvent) {
        when (event) {
            is CreateCustomerUiEvent.IdChanged -> {
                updateState { copy(id = event.value) }
            }

            is CreateCustomerUiEvent.NameChanged -> {
                updateState { copy(name = event.value) }
            }

            is CreateCustomerUiEvent.EmailChanged -> {
                updateState { copy(email = event.value) }
            }

            CreateCustomerUiEvent.SaveClicked -> {
                saveCustomer()
            }
        }
    }

    private fun updateState(
        update: CreateCustomerUiState.() -> CreateCustomerUiState
    ) {
        _state.update(update)
    }

    private fun saveCustomer() {
        val currentState = state.value

        if (currentState.id.isBlank()) {
            sendEffect(CreateCustomerUiEffect.ShowError("El ID es obligatorio"))
            return
        }

        if (currentState.name.isBlank()) {
            sendEffect(CreateCustomerUiEffect.ShowError("El nombre es obligatorio"))
            return
        }

        if (currentState.email.isBlank()) {
            sendEffect(CreateCustomerUiEffect.ShowError("El correo es obligatorio"))
            return
        }

        scope.launch {
            updateState { copy(isLoading = true) }

            try {
                val customer = Customer(
                    id = currentState.id.trim(),
                    name = currentState.name.trim(),
                    email = currentState.email.trim()
                )

                createCustomerUseCase(customer)

                sendEffect(CreateCustomerUiEffect.ShowSuccess("Cliente creado correctamente"))
                sendEffect(CreateCustomerUiEffect.NavigateBack)
            } catch (e: Exception) {
                sendEffect(
                    CreateCustomerUiEffect.ShowError(
                        e.message ?: "Error al crear el cliente"
                    )
                )
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun sendEffect(effect: CreateCustomerUiEffect) {
        scope.launch {
            _effect.emit(effect)
        }
    }

    fun clear() {
        scope.cancel()
    }
}