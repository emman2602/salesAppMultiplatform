package org.aledul.com.shared.presentation.customer.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun ListCustomerRoute(
    viewModel: ListCustomerViewModel,
    onNavigateToCreate: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ListCustomerUiEvent.LoadCustomers)
    }

    ListCustomerScreen(
        uiState = uiState,
        onNavigateToCreate = onNavigateToCreate
    )
}