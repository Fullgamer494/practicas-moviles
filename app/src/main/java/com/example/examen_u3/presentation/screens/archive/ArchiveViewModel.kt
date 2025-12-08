package com.example.examen_u3.presentation.screens.archive

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.usecase.GetArchivedRobotsUseCase
import com.example.examen_u3.domain.usecase.ToggleArchiveRobotUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ArchiveViewModel(
    private val getArchivedRobotsUseCase: GetArchivedRobotsUseCase,
    private val toggleArchiveRobotUseCase: ToggleArchiveRobotUseCase
) : ViewModel() {

    val archivedRobots: StateFlow<List<Robot>> = getArchivedRobotsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onToggleArchive(robot: Robot) {
        viewModelScope.launch {
            toggleArchiveRobotUseCase(robot)
        }
    }
}

class ArchiveViewModelFactory(
    private val getArchivedRobotsUseCase: GetArchivedRobotsUseCase,
    private val toggleArchiveRobotUseCase: ToggleArchiveRobotUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ArchiveViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ArchiveViewModel(getArchivedRobotsUseCase, toggleArchiveRobotUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
