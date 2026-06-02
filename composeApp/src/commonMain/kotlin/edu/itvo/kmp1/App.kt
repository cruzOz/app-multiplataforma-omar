package edu.itvo.kmp1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.shared.data.remote.dto.CustomerDto
import edu.itvo.kmp1.shared.data.remote.dto.ProductDto
import edu.itvo.kmp1.shared.di.NetworkModule
import edu.itvo.kmp1.shared.domain.model.Customer
import edu.itvo.kmp1.shared.domain.model.Product
import edu.itvo.kmp1.shared.presentation.screen.customer.CreateCustomerScreen
import edu.itvo.kmp1.shared.presentation.screen.customer.ListCustomerScreen
import edu.itvo.kmp1.shared.presentation.screen.product.CreateProductScreen
import edu.itvo.kmp1.shared.presentation.screen.product.ListProductScreen
import kotlinx.coroutines.launch

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf("home") }
        var productToEdit by remember { mutableStateOf<Product?>(null) }
        var customerToEdit by remember { mutableStateOf<Customer?>(null) }

        val scope = rememberCoroutineScope()
        val networkModule = remember { NetworkModule() }

        val products = remember { mutableStateListOf<Product>() }
        val customers = remember { mutableStateListOf<Customer>() }

        LaunchedEffect(Unit) {
            try {
                val customerResult = networkModule.customerApiService.getCustomers()
                customers.clear()
                customers.addAll(
                    customerResult.map {
                        Customer(it.code, it.name, it.phone, it.email, it.address)
                    }
                )

                val productResult = networkModule.productApiService.getProducts()
                products.clear()
                products.addAll(
                    productResult.map {
                        Product(it.code, it.description, it.category, it.price, it.stock, it.taxable)
                    }
                )
            } catch (_: Exception) {
            }
        }

        when (screen) {
            "home" -> HomeScreen(
                productCount = products.size,
                customerCount = customers.size,
                onProducts = { screen = "products" },
                onCustomers = { screen = "customers" }
            )

            "products" -> ListProductScreen(
                products = products,
                onCreateProduct = {
                    productToEdit = null
                    screen = "createProduct"
                },
                onEditProduct = { product ->
                    productToEdit = product
                    screen = "createProduct"
                },
                onDeleteProduct = { product ->
                    scope.launch {
                        try {
                            networkModule.productApiService.deleteProduct(product.code)
                        } catch (_: Exception) {
                        }
                        products.remove(product)
                    }
                },
                onBack = { screen = "home" }
            )

            "createProduct" -> CreateProductScreen(
                productToEdit = productToEdit,
                onNavigateBack = {
                    productToEdit = null
                    screen = "products"
                },
                onSaveProduct = { product ->
                    scope.launch {
                        if (productToEdit == null) {
                            try {
                                val saved = networkModule.productApiService.saveProduct(
                                    ProductDto(
                                        code = product.code,
                                        description = product.description,
                                        category = product.category,
                                        price = product.price,
                                        stock = product.stock,
                                        taxable = product.taxable
                                    )
                                )

                                products.add(
                                    Product(
                                        code = saved.code,
                                        description = saved.description,
                                        category = saved.category,
                                        price = saved.price,
                                        stock = saved.stock,
                                        taxable = saved.taxable
                                    )
                                )
                            } catch (_: Exception) {
                                products.add(product)
                            }
                        } else {
                            try {
                                val updated = networkModule.productApiService.updateProduct(
                                    id = productToEdit!!.code,
                                    product = ProductDto(
                                        code = product.code,
                                        description = product.description,
                                        category = product.category,
                                        price = product.price,
                                        stock = product.stock,
                                        taxable = product.taxable
                                    )
                                )

                                val index = products.indexOf(productToEdit)
                                if (index != -1) {
                                    products[index] = Product(
                                        code = updated.code,
                                        description = updated.description,
                                        category = updated.category,
                                        price = updated.price,
                                        stock = updated.stock,
                                        taxable = updated.taxable
                                    )
                                }
                            } catch (_: Exception) {
                                val index = products.indexOf(productToEdit)
                                if (index != -1) products[index] = product
                            }
                        }

                        productToEdit = null
                        screen = "products"
                    }
                }
            )

            "customers" -> ListCustomerScreen(
                customers = customers,
                onCreateCustomer = {
                    customerToEdit = null
                    screen = "createCustomer"
                },
                onEditCustomer = { customer ->
                    customerToEdit = customer
                    screen = "createCustomer"
                },
                onDeleteCustomer = { customer ->
                    scope.launch {
                        try {
                            networkModule.customerApiService.deleteCustomer(customer.code)
                        } catch (_: Exception) {
                        }
                        customers.remove(customer)
                    }
                },
                onBack = { screen = "home" }
            )

            "createCustomer" -> CreateCustomerScreen(
                customerToEdit = customerToEdit,
                onNavigateBack = {
                    customerToEdit = null
                    screen = "customers"
                },
                onSaveCustomer = { customer ->
                    scope.launch {
                        if (customerToEdit == null) {
                            try {
                                val saved = networkModule.customerApiService.saveCustomer(
                                    CustomerDto(
                                        code = customer.code,
                                        name = customer.name,
                                        phone = customer.phone,
                                        email = customer.email,
                                        address = customer.address
                                    )
                                )

                                customers.add(
                                    Customer(
                                        code = saved.code,
                                        name = saved.name,
                                        phone = saved.phone,
                                        email = saved.email,
                                        address = saved.address
                                    )
                                )
                            } catch (_: Exception) {
                                customers.add(customer)
                            }
                        } else {
                            try {
                                val updated = networkModule.customerApiService.updateCustomer(
                                    id = customerToEdit!!.code,
                                    customer = CustomerDto(
                                        code = customer.code,
                                        name = customer.name,
                                        phone = customer.phone,
                                        email = customer.email,
                                        address = customer.address
                                    )
                                )

                                val index = customers.indexOf(customerToEdit)
                                if (index != -1) {
                                    customers[index] = Customer(
                                        code = updated.code,
                                        name = updated.name,
                                        phone = updated.phone,
                                        email = updated.email,
                                        address = updated.address
                                    )
                                }
                            } catch (_: Exception) {
                                val index = customers.indexOf(customerToEdit)
                                if (index != -1) customers[index] = customer
                            }
                        }

                        customerToEdit = null
                        screen = "customers"
                    }
                }
            )
        }
    }
}

@Composable
fun HomeScreen(
    productCount: Int,
    customerCount: Int,
    onProducts: () -> Unit,
    onCustomers: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("Sistema de Gestión", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Control básico de productos y clientes",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            HomeCard(
                title = "Productos",
                subtitle = "$productCount productos registrados",
                buttonText = "Administrar productos",
                onClick = onProducts
            )

            Spacer(modifier = Modifier.height(16.dp))

            HomeCard(
                title = "Clientes",
                subtitle = "$customerCount clientes registrados",
                buttonText = "Administrar clientes",
                onClick = onCustomers
            )
        }
    }
}

@Composable
fun HomeCard(
    title: String,
    subtitle: String,
    buttonText: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(title, style = MaterialTheme.typography.headlineSmall)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(buttonText)
            }
        }
    }
}