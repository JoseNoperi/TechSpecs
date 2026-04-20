package com.noperi.techspecs.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigateToDetail: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Inventario TechSpecs") }) }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Lista de Hardware y Componentes")
                Button(onClick = onNavigateToDetail) {
                    Text("Ver Detalles")
                }
            }
        }
    }
}