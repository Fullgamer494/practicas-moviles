package com.example.examen_u3.presentation.screens.archive

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.examen_u3.SoulFactoryApplication
import com.example.examen_u3.presentation.components.RobotCard
import com.example.examen_u3.presentation.theme.TerminalGreen

@Composable
fun ArchiveScreen(
    navController: NavController,
    application: SoulFactoryApplication,
    viewModel: ArchiveViewModel = viewModel(
        factory = ArchiveViewModelFactory(
            application.container.getArchivedRobotsUseCase,
            application.container.toggleArchiveRobotUseCase
        )
    )
) {
    val robots by viewModel.archivedRobots.collectAsState()

    Scaffold { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (robots.isEmpty()) {
                Text(
                    text = "ARCHIVO VACÍO",
                    fontFamily = FontFamily.Monospace,
                    color = TerminalGreen.copy(alpha = 0.5f),
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp)
                ) {
                    items(robots) { robot ->
                        RobotCard(
                            robot = robot,
                            onFavoriteClick = viewModel::onToggleArchive
                        )
                    }
                }
            }
        }
    }
}
