package com.example.examen_u3.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.examen_u3.SoulFactoryApplication
import com.example.examen_u3.presentation.screens.archive.ArchiveScreen
import com.example.examen_u3.presentation.screens.boot.BootScreen
import com.example.examen_u3.presentation.screens.conveyor.ConveyorScreen
import com.example.examen_u3.presentation.screens.search.SearchResultsScreen

sealed class Screen(val route: String) {
    object Boot : Screen("boot")
    object Conveyor : Screen("conveyor")
    object SearchResults : Screen("search_results/{query}") {
        fun createRoute(query: String) = "search_results/$query"
    }
    object Archive : Screen("archive")
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    application: SoulFactoryApplication
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Boot.route
    ) {
        composable(Screen.Boot.route) {
            BootScreen(navController = navController)
        }
        composable(Screen.Conveyor.route) {
            ConveyorScreen(navController = navController, application = application)
        }
        composable(
            route = Screen.SearchResults.route,
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) { backStackEntry ->
            val query = backStackEntry.arguments?.getString("query") ?: ""
            SearchResultsScreen(
                query = query,
                navController = navController,
                application = application
            )
        }
        composable(Screen.Archive.route) {
            ArchiveScreen(navController = navController, application = application)
        }
    }
}
