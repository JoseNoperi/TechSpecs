package com.noperi.techspecs.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigateToDetail: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Clima Actual", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        },
        bottomBar = {
            // Menú de navegación inferior
            BottomAppBar(containerColor = MaterialTheme.colorScheme.surface) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TextButton(onClick = { }) {
                        Text("ACTUAL", fontWeight = FontWeight.Bold)
                    }
                    TextButton(onClick = onNavigateToDetail) {
                        Text("BUSCAR", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Despejado", fontSize = 24.sp, fontWeight = FontWeight.Medium)
            Text("32°C", fontSize = 80.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Light)
            Text("Hermosillo, Sonora", fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}