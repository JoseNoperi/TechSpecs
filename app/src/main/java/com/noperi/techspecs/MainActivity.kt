package com.noperi.techspecs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.noperi.techspecs.data.local.AppDatabase
import com.noperi.techspecs.data.repository.MainRepository
import com.noperi.techspecs.ui.navigation.NavGraph
import com.noperi.techspecs.ui.theme.TechSpecsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializamos la Base de Datos y el Repositorio
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = MainRepository(database.itemDao())

        enableEdgeToEdge()
        setContent {
            TechSpecsTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        // Le pasamos el repositorio al NavGraph
                        NavGraph(navController = navController, repository = repository)
                    }
                }
            }
        }
    }
}