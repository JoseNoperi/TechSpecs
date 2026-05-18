package com.noperi.techspecs.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noperi.techspecs.ui.screens.ClimaViewModel

@Composable
fun HomeScreen(
    onNavigateToDetail: () -> Unit,
    viewModel: ClimaViewModel
) {
    // Leemos los datos de la base de datos
    val ciudades by viewModel.ciudadesGuardadas.collectAsState()

    // Tomamos la ciudad más reciente que guardaste
    val ultimaCiudad = ciudades.lastOrNull()

    // Si hay una ciudad guardada, separamos sus datos. Si la BD está vacía, mostramos Hermosillo por defecto.
    val partes = ultimaCiudad?.name?.split("|")
    val nombreCiudad = partes?.getOrNull(0) ?: "Hermosillo"
    val temperatura = partes?.getOrNull(1)?.replace("°C", "°") ?: "32°"
    val estadoClima = ultimaCiudad?.description ?: "Soleado"

    val degradadoCielo = Brush.verticalGradient(
        colors = listOf(Color(0xFF1E88E5), Color(0xFF64B5F6))
    )

    Scaffold(
        bottomBar = {
            BottomAppBar(containerColor = Color.White) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TextButton(onClick = { }) {
                        Text("ACTUAL", fontWeight = FontWeight.Bold, color = Color(0xFF1E88E5))
                    }
                    TextButton(onClick = onNavigateToDetail) {
                        Text("BUSCAR", color = Color.Gray)
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(degradadoCielo)
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("📍 $nombreCiudad", fontSize = 24.sp, color = Color.White, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(16.dp))
            Text(temperatura, fontSize = 96.sp, color = Color.White, fontWeight = FontWeight.Light)
            Spacer(modifier = Modifier.height(16.dp))
            Text(estadoClima, fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Normal)
        }
    }
}