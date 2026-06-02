package edu.itvo.kmp1.shared.presentation.screen.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.shared.domain.model.Customer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListCustomerScreen(
    customers: List<Customer>,
    onCreateCustomer: () -> Unit,
    onEditCustomer: (Customer) -> Unit,
    onDeleteCustomer: (Customer) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Clientes") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Inicio")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateCustomer) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp)
        ) {
            Text("Directorio", style = MaterialTheme.typography.headlineMedium)
            Text("${customers.size} clientes registrados")

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(customers) { customer ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(customer.name, style = MaterialTheme.typography.titleLarge)
                            Text("Código: ${customer.code}")
                            Text("Teléfono: ${customer.phone}")
                            Text("Email: ${customer.email}")
                            Text("Dirección: ${customer.address}")

                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = { onEditCustomer(customer) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Editar cliente")
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedButton(
                                onClick = { onDeleteCustomer(customer) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Eliminar cliente")
                            }
                        }
                    }
                }
            }
        }
    }
}