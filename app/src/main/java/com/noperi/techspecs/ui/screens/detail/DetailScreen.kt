package com.noperi.techspecs.ui.screens.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(onNavigateBack: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }

    val resultadoBusqueda = listOf(
        Triple("Ciudad de México", "22°C", "Lluvia ligera")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Buscar Ciudad", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = MaterialTheme.colorScheme.surface) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TextButton(onClick = onNavigateBack) {
                        Text("ACTUAL", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TextButton(onClick = { }) {
                        Text("BUSCAR", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Ingresa una ciudad...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botón de consultar
            Button(
                onClick = { /* Lógica futura de API */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Consultar")
            }

            Spacer(modifier = Modifier.height(48.dp))

            LazyColumn {
                items(resultadoBusqueda) { ciudad ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(ciudad.first, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(ciudad.second, fontSize = 64.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Light)
                        Text(ciudad.third, fontSize = 20.sp)
                    }
                }
            }
        }
    }
}