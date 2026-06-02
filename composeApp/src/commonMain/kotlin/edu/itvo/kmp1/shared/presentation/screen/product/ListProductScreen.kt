package edu.itvo.kmp1.shared.presentation.screen.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.shared.domain.model.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListProductScreen(
    products: List<Product>,
    onCreateProduct: () -> Unit,
    onEditProduct: (Product) -> Unit,
    onDeleteProduct: (Product) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Productos") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Inicio")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateProduct) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp)
        ) {
            Text("Inventario", style = MaterialTheme.typography.headlineMedium)
            Text("${products.size} productos registrados")

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(products) { product ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(product.description, style = MaterialTheme.typography.titleLarge)
                            Text("Código: ${product.code}")
                            Text("Categoría: ${product.category}")
                            Text("Precio: $${product.price}")
                            Text("Stock: ${product.stock}")
                            Text("Impuesto: ${if (product.taxable) "Sí" else "No"}")

                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = { onEditProduct(product) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Editar producto")
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedButton(
                                onClick = { onDeleteProduct(product) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Eliminar producto")
                            }
                        }
                    }
                }
            }
        }
    }
}