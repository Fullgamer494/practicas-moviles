package com.example.examen_u3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.examen_u3.presentation.navigation.AppNavigation
import com.example.examen_u3.presentation.navigation.Screen
import com.example.examen_u3.presentation.theme.Examen_u3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as SoulFactoryApplication
        setContent {
            Examen_u3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    Scaffold(
                        bottomBar = {
                            val navBackStackEntry by navController.currentBackStackEntryAsState()
                            val currentRoute = navBackStackEntry?.destination?.route
                            
                            if (currentRoute != Screen.Boot.route) {
                                BottomAppBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    contentColor = MaterialTheme.colorScheme.primary
                                ) {
                                    NavigationBarItem(
                                        selected = currentRoute == Screen.Conveyor.route,
                                        onClick = { navController.navigate(Screen.Conveyor.route) },
                                        icon = { Icon(Icons.Default.Home, contentDescription = "Cinta") },
                                        label = { Text("CINTA") },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            unselectedIconColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                            unselectedTextColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                            indicatorColor = MaterialTheme.colorScheme.surface
                                        )
                                    )
                                    NavigationBarItem(
                                        selected = currentRoute == Screen.Archive.route,
                                        onClick = { navController.navigate(Screen.Archive.route) },
                                        icon = { Icon(Icons.Default.Favorite, contentDescription = "Archivo") },
                                        label = { Text("ARCHIVO") },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            unselectedIconColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                            unselectedTextColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                            indicatorColor = MaterialTheme.colorScheme.surface
                                        )
                                    )
                                }
                            }
                        }
                    ) { paddingValues ->
                        Box(modifier = Modifier.padding(paddingValues)) {
                            AppNavigation(navController = navController, application = app)
                        }
                    }
                }
            }
        }
    }
}