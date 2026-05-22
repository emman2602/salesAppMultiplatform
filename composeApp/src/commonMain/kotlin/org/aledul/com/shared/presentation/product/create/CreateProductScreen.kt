package org.aledul.com.shared.presentation.product.create

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateProductScreen(
    state: CreateProductUiState,
    snackbarHostState: SnackbarHostState,
    onEvent: (CreateProductUiEvent) -> Unit,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Nuevo producto",
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Registra la información del producto"
                        )
                    }
                }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    Text(
                        text = "Información general",
                        fontWeight = FontWeight.SemiBold
                    )

                    OutlinedTextField(
                        value = state.code,
                        onValueChange = {
                            onEvent(CreateProductUiEvent.CodeChanged(it))
                        },
                        label = { Text("Código") },
                        placeholder = { Text("Ej. PROD-001") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = state.name,
                        onValueChange = {
                            onEvent(CreateProductUiEvent.NameChanged(it))
                        },
                        label = { Text("Nombre") },
                        placeholder = { Text("Nombre del producto") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = state.description,
                        onValueChange = {
                            onEvent(CreateProductUiEvent.DescriptionChanged(it))
                        },
                        label = { Text("Descripción") },
                        placeholder = { Text("Descripción breve del producto") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = state.category,
                        onValueChange = {
                            onEvent(CreateProductUiEvent.CategoryChanged(it))
                        },
                        label = { Text("Categoría") },
                        placeholder = { Text("Ej. Alimentos, limpieza, tecnología") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    Text(
                        text = "Precio e inventario",
                        fontWeight = FontWeight.SemiBold
                    )

                    OutlinedTextField(
                        value = state.price,
                        onValueChange = {
                            onEvent(CreateProductUiEvent.PriceChanged(it))
                        },
                        label = { Text("Precio") },
                        placeholder = { Text("0.00") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = state.stock,
                        onValueChange = {
                            onEvent(CreateProductUiEvent.StockChanged(it))
                        },
                        label = { Text("Disponibilidad") },
                        placeholder = { Text("Cantidad disponible") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    HorizontalDivider()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "Aplicar impuesto",
                                fontWeight = FontWeight.Medium
                            )

                            Text(
                                text = if (state.taxable) {
                                    "El producto incluye cálculo de impuesto"
                                } else {
                                    "El producto no aplica impuesto"
                                }
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Switch(
                            checked = state.taxable,
                            onCheckedChange = {
                                onEvent(CreateProductUiEvent.TaxableChanged(it))
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    onEvent(CreateProductUiEvent.SaveClicked)
                },
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Guardando...")
                } else {
                    Text("Guardar producto")
                }
            }

            OutlinedButton(
                onClick = onNavigateBack,
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancelar")
            }
        }
    }
}