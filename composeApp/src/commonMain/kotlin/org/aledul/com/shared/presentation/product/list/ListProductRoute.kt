package org.aledul.com.shared.presentation.product.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun ListProductRoute(
    viewModel: ListProductViewModel,
    onNavigateToCreate: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ListProductUiEvent.LoadProducts)
    }

    ListProductScreen(
        uiState = uiState,
        onNavigateToCreate = onNavigateToCreate
    )
}