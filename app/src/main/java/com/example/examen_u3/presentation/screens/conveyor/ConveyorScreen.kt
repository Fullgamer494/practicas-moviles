package com.example.examen_u3.presentation.screens.conveyor

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.examen_u3.SoulFactoryApplication
import com.example.examen_u3.presentation.components.LoadingDisplay
import com.example.examen_u3.presentation.components.RobotCard
import com.example.examen_u3.presentation.components.TerminalSearchBar
import com.example.examen_u3.presentation.navigation.Screen

@Composable
fun ConveyorScreen(
    navController: NavController,
    application: SoulFactoryApplication,
    viewModel: ConveyorViewModel = viewModel(
        factory = ConveyorViewModelFactory(
            application.container.getConveyorBeltRobotsUseCase,
            application.container.toggleArchiveRobotUseCase
        )
    )
) {
    val robots by viewModel.robots.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TerminalSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onSearch = { query ->
                    if (query.isNotEmpty()) {
                        navController.navigate(Screen.SearchResults.createRoute(query))
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            val listState = rememberLazyListState()
            
            val reachedBottom: Boolean by remember {
                derivedStateOf {
                    val lastVisibleItem = listState.layoutInfo.visibleItemsInfo.lastOrNull()
                    lastVisibleItem?.index != 0 && lastVisibleItem?.index == listState.layoutInfo.totalItemsCount - 1
                }
            }

            LaunchedEffect(reachedBottom) {
                if (reachedBottom) {
                    viewModel.loadMoreRobots()
                }
            }

            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(16.dp)
            ) {
                items(robots) { robot ->
                    RobotCard(
                        robot = robot,
                        onFavoriteClick = viewModel::onToggleArchive
                    )
                }
                item {
                    LoadingDisplay()
                }
            }
        }
    }
}
