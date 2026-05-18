package com.noperi.techspecs.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.noperi.techspecs.data.local.ItemEntity // Cambiado a ItemEntity
import com.noperi.techspecs.data.remote.RetrofitInstance
import com.noperi.techspecs.data.repository.MainRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ClimaViewModel(private val repository: MainRepository) : ViewModel() {

    private val API_KEY = "def9eafcef96f665dad3ef330f1991d5"

    val ciudadesGuardadas: StateFlow<List<ItemEntity>> = repository.allItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun guardarCiudad(nombreCiudad: String) {
        if (nombreCiudad.isBlank()) return

        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getCityWeather(
                    ciudad = "$nombreCiudad,mx",
                    apiKey = API_KEY
                )

                val temperaturaReal = "${response.main.temp.toInt()}°C"
                val descripcionReal = response.weather.firstOrNull()?.description?.replaceFirstChar { it.uppercase() } ?: "Desconocido"

                // Usamos ItemEntity con sus variables name y description
                // Guardamos el nombre y la temperatura juntos en 'name' para mostrarlos después
                val nuevaCiudad = ItemEntity(
                    name = "${response.name}|$temperaturaReal",
                    description = descripcionReal
                )
                repository.insertItem(nuevaCiudad)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}