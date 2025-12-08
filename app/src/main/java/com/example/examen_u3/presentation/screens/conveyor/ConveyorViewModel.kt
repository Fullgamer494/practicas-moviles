package com.example.examen_u3.presentation.screens.conveyor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.usecase.GetConveyorBeltRobotsUseCase
import com.example.examen_u3.domain.usecase.ToggleArchiveRobotUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ConveyorViewModel(
    private val getConveyorBeltRobotsUseCase: GetConveyorBeltRobotsUseCase,
    private val toggleArchiveRobotUseCase: ToggleArchiveRobotUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<ConveyorState>(ConveyorState.Loading)
    val state: StateFlow<ConveyorState> = _state.asStateFlow()

    private val _robots = MutableStateFlow<List<Robot>>(emptyList())
    val robots: StateFlow<List<Robot>> = _robots.asStateFlow()

    private var isLoadingMore = false

    init {
        loadMoreRobots()
    }

    fun loadMoreRobots() {
        if (isLoadingMore) return
        isLoadingMore = true
        
        viewModelScope.launch {
            try {
                val newRobots = getConveyorBeltRobotsUseCase(10)
                val currentList = _robots.value
                _robots.value = currentList + newRobots
                _state.value = ConveyorState.Success
                isLoadingMore = false
            } catch (e: Exception) {
                // Handle error
                isLoadingMore = false
            }
        }
    }

    fun onToggleArchive(robot: Robot) {
        viewModelScope.launch {
            toggleArchiveRobotUseCase(robot)
            val updatedList = _robots.value.map {
                if (it.id == robot.id) it.copy(isArchived = !it.isArchived) else it
            }
            _robots.value = updatedList
        }
    }
}

sealed class ConveyorState {
    object Loading : ConveyorState()
    object Success : ConveyorState()
    data class Error(val message: String) : ConveyorState()
}

class ConveyorViewModelFactory(
    private val getConveyorBeltRobotsUseCase: GetConveyorBeltRobotsUseCase,
    private val toggleArchiveRobotUseCase: ToggleArchiveRobotUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ConveyorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ConveyorViewModel(getConveyorBeltRobotsUseCase, toggleArchiveRobotUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
