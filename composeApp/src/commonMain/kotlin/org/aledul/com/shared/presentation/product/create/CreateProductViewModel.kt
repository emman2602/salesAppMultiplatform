package org.aledul.com.shared.presentation.product.create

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
import org.aledul.com.shared.domain.model.Product
import org.aledul.com.shared.domain.usecase.product.CreateProductUseCase

class CreateProductViewModel(
    private val createProductUseCase: CreateProductUseCase
) {
    private val _state = MutableStateFlow(CreateProductUiState())
    val state: StateFlow<CreateProductUiState> = _state

    private val _effect = MutableSharedFlow<CreateProductUiEffect>()
    val effect: SharedFlow<CreateProductUiEffect> = _effect

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    fun onEvent(event: CreateProductUiEvent) {
        when (event) {
            is CreateProductUiEvent.CodeChanged ->
                updateState { copy(code = event.value) }

            is CreateProductUiEvent.NameChanged ->
                updateState { copy(name = event.value) }

            is CreateProductUiEvent.DescriptionChanged ->
                updateState { copy(description = event.value) }

            is CreateProductUiEvent.CategoryChanged ->
                updateState { copy(category = event.value) }

            is CreateProductUiEvent.PriceChanged ->
                updateState { copy(price = event.value) }

            is CreateProductUiEvent.StockChanged ->
                updateState { copy(stock = event.value) }

            is CreateProductUiEvent.TaxableChanged ->
                updateState { copy(taxable = event.value) }

            CreateProductUiEvent.SaveClicked ->
                saveProduct()
        }
    }

    private fun updateState(update: CreateProductUiState.() -> CreateProductUiState) {
        _state.update(update)
    }

    private fun saveProduct() {
        val currentState = state.value

        if (currentState.code.isBlank()) {
            sendEffect(CreateProductUiEffect.ShowError("Código requerido"))
            return
        }

        scope.launch {
            updateState { copy(isLoading = true) }

            try {
                val product = Product(
                    code = currentState.code,
                    name = currentState.name,
                    description = currentState.description,
                    category = currentState.category,
                    price = currentState.price.toDoubleOrNull() ?: 0.0,
                    stock = currentState.stock.toIntOrNull() ?: 0,
                    taxable = currentState.taxable
                )

                createProductUseCase(product)

                sendEffect(CreateProductUiEffect.ShowSuccess("Producto creado"))
                sendEffect(CreateProductUiEffect.NavigateBack)
            } catch (e: Exception) {
                sendEffect(
                    CreateProductUiEffect.ShowError(
                        e.message ?: "Error desconocido"
                    )
                )
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun sendEffect(effect: CreateProductUiEffect) {
        scope.launch {
            _effect.emit(effect)
        }
    }

    fun clear() {
        scope.cancel()
    }
}