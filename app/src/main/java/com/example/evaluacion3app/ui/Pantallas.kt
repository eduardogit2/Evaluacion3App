package com.example.evaluacion3app.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.evaluacion3app.R // Asegúrate de tener R.drawable.logo
import com.example.evaluacion3app.viewmodel.AppViewModel

@Composable
fun PantallaInicio(viewModel: AppViewModel, navController: NavController) {
    val ir by viewModel.irAListado.collectAsState()
    LaunchedEffect(ir) {
        if (ir) {
            navController.navigate("listado")
            viewModel.resetNavegacion()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Gestor Híbrido", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = { viewModel.cargarDesdeApi() },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) { Text("Cargar desde Rest API") }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { viewModel.cargarDesdeBd() },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) { Text("Cargar desde BD Local") }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListado(viewModel: AppViewModel, navController: NavController) {
    val productos by viewModel.productos.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Listado") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.guardarLocal() }) {
                        Icon(Icons.Default.Save, "Guardar")
                    }
                }
            )
        }
    ) { p ->
        LazyColumn(contentPadding = p) {
            items(productos) { item ->
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .clickable {
                            viewModel.setProductoSeleccionado(item)
                            navController.navigate("detalle")
                        },
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        AsyncImage(
                            model = item.imagenUrl,
                            contentDescription = null,
                            error = painterResource(R.drawable.logo), // Placeholder
                            placeholder = painterResource(R.drawable.logo),
                            modifier = Modifier.size(60.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(item.nombre ?: "Sin nombre", style = MaterialTheme.typography.titleMedium)
                            Text("SKU: ${item.sku ?: "---"}", style = MaterialTheme.typography.bodySmall)
                            Text("$ ${item.precio ?: 0}", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(viewModel: AppViewModel, navController: NavController) {
    val item = viewModel.productoSeleccionado.collectAsState().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                }
            )
        }
    ) { p ->
        if (item != null) {
            Column(modifier = Modifier.padding(p).padding(16.dp).fillMaxSize()) {
                AsyncImage(
                    model = item.imagenUrl,
                    contentDescription = null,
                    error = painterResource(R.drawable.logo),
                    placeholder = painterResource(R.drawable.logo),
                    modifier = Modifier.fillMaxWidth().height(250.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(item.nombre ?: "Sin nombre", style = MaterialTheme.typography.headlineMedium)
                Text("Categoría: ${item.categoria ?: "General"}", style = MaterialTheme.typography.bodyLarge)
                Text("SKU: ${item.sku ?: "---"}", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text(item.descripcion ?: "Sin descripción", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Precio: $ ${item.precio ?: 0}", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}