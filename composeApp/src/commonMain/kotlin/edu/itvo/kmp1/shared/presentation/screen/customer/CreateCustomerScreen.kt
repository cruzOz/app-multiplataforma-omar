package edu.itvo.kmp1.shared.presentation.screen.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.shared.domain.model.Customer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateCustomerScreen(
    customerToEdit: Customer? = null,
    onNavigateBack: () -> Unit,
    onSaveCustomer: (Customer) -> Unit
) {
    var code by remember { mutableStateOf(customerToEdit?.code ?: "") }
    var name by remember { mutableStateOf(customerToEdit?.name ?: "") }
    var phone by remember { mutableStateOf(customerToEdit?.phone ?: "") }
    var email by remember { mutableStateOf(customerToEdit?.email ?: "") }
    var address by remember { mutableStateOf(customerToEdit?.address ?: "") }

    val isEditing = customerToEdit != null

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Editar cliente" else "Nuevo cliente") },
                navigationIcon = {
                    TextButton(onClick = onNavigateBack) {
                        Text("Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(20.dp).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                if (isEditing) "Actualizar datos del cliente" else "Datos del cliente",
                style = MaterialTheme.typography.headlineMedium
            )

            OutlinedTextField(value = code, onValueChange = { code = it }, label = { Text("Código") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))
            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Teléfono") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))
            OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Dirección") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))

            Button(
                onClick = {
                    onSaveCustomer(Customer(code, name, phone, email, address))
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(if (isEditing) "Actualizar cliente" else "Guardar cliente")
            }
        }
    }
}