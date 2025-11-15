package com.malaguita.students_room.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.malaguita.students_room.domain.repository.StudentRepository
import com.malaguita.students_room.presentation.analysis.AnalysisScreen
import com.malaguita.students_room.presentation.analysis.AnalysisViewModel
import com.malaguita.students_room.presentation.navigation.Screen
import com.malaguita.students_room.presentation.students.DashboardScreen
import com.malaguita.students_room.presentation.students.StudentFormScreen
import com.malaguita.students_room.presentation.students.StudentsViewModel
import com.malaguita.students_room.ui.theme.BananaCream
import com.malaguita.students_room.ui.theme.BlueSlate
import com.malaguita.students_room.ui.theme.MintCream
import com.malaguita.students_room.ui.theme.MutedTeal

data class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val screen: Screen
)

@Composable
fun MainScreen(
    repository: StudentRepository
) {
    val navController = rememberNavController()
    var selectedTab by remember { mutableIntStateOf(0) }

    val studentsViewModel: StudentsViewModel = viewModel(
        factory = StudentsViewModel.Factory(repository)
    )
    val analysisViewModel: AnalysisViewModel = viewModel(
        factory = AnalysisViewModel.Factory(repository)
    )

    val bottomNavItems = listOf(
        BottomNavItem("Estudiantes", Icons.Default.Group, Screen.Dashboard),
        BottomNavItem("Análisis", Icons.Default.Analytics, Screen.Analysis)
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = BlueSlate,
                contentColor = MintCream
            ) {
                bottomNavItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                item.icon,
                                contentDescription = item.title
                            )
                        },
                        label = {
                            Text(
                                item.title,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        selected = selectedTab == index,
                        onClick = {
                            selectedTab = index
                            navController.navigate(item.screen.route) {
                                popUpTo(Screen.Dashboard.route) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BlueSlate,
                            selectedTextColor = BananaCream,
                            indicatorColor = BananaCream,
                            unselectedIconColor = MintCream.copy(alpha = 0.7f),
                            unselectedTextColor = MintCream.copy(alpha = 0.7f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    viewModel = studentsViewModel,
                    onAddStudent = {
                        navController.navigate(Screen.StudentForm.createRoute(null))
                    },
                    onEditStudent = { studentId ->
                        navController.navigate(Screen.StudentForm.createRoute(studentId))
                    }
                )
            }

            composable(
                route = Screen.StudentForm.route,
                arguments = listOf(
                    navArgument("studentId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val studentId = backStackEntry.arguments?.getInt("studentId") ?: -1
                StudentFormScreen(
                    viewModel = studentsViewModel,
                    studentId = studentId,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.Analysis.route) {
                AnalysisScreen(viewModel = analysisViewModel)
            }
        }
    }
}
