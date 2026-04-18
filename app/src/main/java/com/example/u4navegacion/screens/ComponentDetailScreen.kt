package com.example.u4navegacion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.u4navegacion.data.componentList

// IA generated: Detail screen that shows info and a functional demo of a specific component
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentDetailScreen(navController: NavController, componentId: String) {
    val component = componentList.find { it.id == componentId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(component?.nombre ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // IA generated: Component Description
            Text(
                text = "Descripción",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = component?.description ?: "No hay descripción disponible.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))
            Divider()
            Spacer(modifier = Modifier.height(32.dp))

            // IA generated: Functional Demo Section
            Text(
                text = "Demo Interactiva",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            // IA generated: Component Demo Switcher
            ComponentDemo(componentId)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentDemo(id: String) {
    when (id) {
        "appbars" -> {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                TopAppBar(title = { Text("Top Bar Demo") })
                Spacer(modifier = Modifier.height(8.dp))
                BottomAppBar {
                    IconButton(onClick = {}) { Icon(Icons.Default.Menu, contentDescription = null) }
                    Spacer(Modifier.weight(1f))
                    FloatingActionButton(onClick = {}) { Icon(Icons.Default.Add, contentDescription = null) }
                }
            }
        }
        "badges" -> {
            BadgedBox(badge = { Badge { Text("99+") } }) {
                Icon(Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(40.dp))
            }
        }
        "bottomsheet" -> {
            var showSheet by remember { mutableStateOf(false) }
            val sheetState = rememberModalBottomSheetState()
            
            Button(onClick = { showSheet = true }) {
                Text("Abrir Bottom Sheet")
            }
            
            if (showSheet) {
                ModalBottomSheet(
                    onDismissRequest = { showSheet = false },
                    sheetState = sheetState
                ) {
                    Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                        Text("Este es un Modal Bottom Sheet", style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Contenido extra del componente.")
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        }
        "buttons" -> {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {}) { Text("Botón Normal") }
                OutlinedButton(onClick = {}) { Text("Outlined Button") }
                IconButton(onClick = {}) { Icon(Icons.Default.Favorite, contentDescription = null) }
                ExtendedFloatingActionButton(
                    onClick = {},
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    text = { Text("FAB") }
                )
            }
        }
        "cards" -> {
            Card(
                modifier = Modifier.fillMaxWidth().height(150.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                    Text("Tarjeta Material 3 con Imagen y Texto")
                }
            }
        }
        "carousel" -> {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(5) { index ->
                    Card(modifier = Modifier.size(150.dp, 100.dp)) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Item $index")
                        }
                    }
                }
            }
        }
        "chips" -> {
            var selected by remember { mutableStateOf(false) }
            FilterChip(
                selected = selected,
                onClick = { selected = !selected },
                label = { Text("Muestra de Chip") },
                leadingIcon = if (selected) {
                    { Icon(Icons.Default.Add, contentDescription = null) }
                } else null
            )
        }
        "dialog" -> {
            var openDialog by remember { mutableStateOf(false) }
            Button(onClick = { openDialog = true }) {
                Text("Mostrar Alerta")
            }
            if (openDialog) {
                AlertDialog(
                    onDismissRequest = { openDialog = false },
                    title = { Text("Confirmación") },
                    text = { Text("¿Deseas guardar los cambios?") },
                    confirmButton = {
                        TextButton(onClick = { openDialog = false }) { Text("Aceptar") }
                    },
                    dismissButton = {
                        TextButton(onClick = { openDialog = false }) { Text("Cancelar") }
                    }
                )
            }
        }
    }
}
