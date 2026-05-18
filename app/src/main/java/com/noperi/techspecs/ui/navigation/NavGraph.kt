package com.noperi.techspecs.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.noperi.techspecs.data.repository.MainRepository
import com.noperi.techspecs.ui.screens.ClimaViewModel
import com.noperi.techspecs.ui.screens.ClimaViewModelFactory
import com.noperi.techspecs.ui.screens.detail.DetailScreen
import com.noperi.techspecs.ui.screens.home.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Detail : Screen("detail")
}

@Composable
fun NavGraph(navController: NavHostController, repository: MainRepository) {
    // Inicializamos el ViewModel usando el Factory
    val factory = ClimaViewModelFactory(repository)
    val climaViewModel: ClimaViewModel = viewModel(factory = factory)

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToDetail = { navController.navigate(Screen.Detail.route) },
                viewModel = climaViewModel
            )
        }
        composable(Screen.Detail.route) {
            DetailScreen(
                onNavigateBack = { navController.popBackStack() },
                viewModel = climaViewModel
            )
        }
    }
}