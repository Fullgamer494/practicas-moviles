package com.example.examu2.presentation.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun DashboardView(navController: NavController){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Dashboard")
                }
            )
        }
    ){innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ){
            Button( onClick = { navController.navigate("SwitchTheme")} ) {
                Text("Cambiar tema")
            }

            Button( onClick = { navController.navigate("Form") } ){
                Text("Formulario")
            }
        }
    }
}