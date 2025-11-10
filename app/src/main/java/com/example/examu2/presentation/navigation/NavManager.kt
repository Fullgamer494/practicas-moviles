package com.example.examu2.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examu2.presentation.dashboard.DashboardView
import com.example.examu2.presentation.form.FormView
import com.example.examu2.presentation.theme.SwitchThemeView

@Composable
fun NavManager(){
    val navController = rememberNavController()

    NavHost(
        navController,
        startDestination = "Dashboard"
    ){
        composable("dashboard"){
            DashboardView(navController)
        }

        composable("theme"){
            SwitchThemeView(navController)
        }

        composable("form"){
            FormView(navController)
        }
    }
}