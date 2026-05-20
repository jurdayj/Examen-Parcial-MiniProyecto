//Autor: Urday Jerí, Joel Robert
//Fecha creación: 20 de mayo de 2026
//Fecha última modificación: 20 de mayo de 2026

package com.example.miniproyecto.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.miniproyecto.ui.screens.GameScreen
import com.example.miniproyecto.ui.screens.ResultScreen
import com.example.miniproyecto.ui.screens.WelcomeScreen
import com.example.miniproyecto.viewmodel.GameViewModel

//Configura el grafo de navegación asociando cada ruta con su pantalla, y compartiendo el ViewModel
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val viewModel: GameViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "welcome",
        modifier = modifier
    ) {
        composable("welcome") {
            WelcomeScreen(navController = navController)
        }
        composable("game") {
            LaunchedEffect(Unit) {
                viewModel.startGame()
            }
            GameScreen(navController = navController, viewModel = viewModel)
        }
        composable("result") {
            ResultScreen(navController = navController, viewModel = viewModel)
        }
    }
}