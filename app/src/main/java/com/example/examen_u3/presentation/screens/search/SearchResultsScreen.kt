package com.example.examen_u3.presentation.screens.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
fun SearchResultsScreen(
    query: String,
    navController: NavController,
    application: SoulFactoryApplication,
    viewModel: SearchViewModel = viewModel(
        factory = SearchViewModelFactory(
            application.container.searchRobotUseCase,
            application.container.toggleArchiveRobotUseCase
        )
    )
) {
    val robot by viewModel.robot.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(query) {
        viewModel.search(query)
    }

    Scaffold { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = TerminalGreen,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else if (error != null) {
                Text(
                    text = error!!,
                    fontFamily = FontFamily.Monospace,
                    color = TerminalGreen,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else if (robot != null) {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp)
                ) {
                    item {
                        RobotCard(
                            robot = robot!!,
                            onFavoriteClick = viewModel::onToggleArchive
                        )
                    }
                }
            }
        }
    }
}
