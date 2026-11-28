package com.example.apppeliculasroomcompose.presentacion

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.apppeliculasroomcompose.viewmodel.PeliculaViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: PeliculaViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            PantallaPeliculas(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("buscar") {
            PantallaBuscarPorAnio(viewModel = viewModel)
        }

        composable(
            route = "editar/{id}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            PantallaEditarPelicula(
                id = id,
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}