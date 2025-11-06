package com.example.examu2.presentation.navManager

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.examu2.presentation.views.DashboardView
import com.example.examu2.presentation.views.FormView
import com.example.examu2.presentation.views.SwitchThemeView

@Composable
fun NavManager(){
    val navController = rememberNavController()

    NavHost(
        navController,
        startDestination = "Dashboard"
    ){
        composable("Dashboard"){
            DashboardView(navController)
        }

        composable("SwitchTheme"){
            SwitchThemeView(navController)
        }

        composable("Form"){
            FormView(navController)
        }
    }
}