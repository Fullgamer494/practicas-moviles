package com.example.examen_u3.presentation.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.usecase.SearchRobotUseCase
import com.example.examen_u3.domain.usecase.ToggleArchiveRobotUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(
    private val searchRobotUseCase: SearchRobotUseCase,
    private val toggleArchiveRobotUseCase: ToggleArchiveRobotUseCase
) : ViewModel() {

    private val _robot = MutableStateFlow<Robot?>(null)
    val robot: StateFlow<Robot?> = _robot.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun search(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = searchRobotUseCase(query)
                _robot.value = result
            } catch (e: Exception) {
                _error.value = "UNIT NOT FOUND"
                _robot.value = null
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun onToggleArchive(robot: Robot) {
        viewModelScope.launch {
            toggleArchiveRobotUseCase(robot)
            // Update local state
            _robot.value = _robot.value?.copy(isArchived = !robot.isArchived)
        }
    }
}

class SearchViewModelFactory(
    private val searchRobotUseCase: SearchRobotUseCase,
    private val toggleArchiveRobotUseCase: ToggleArchiveRobotUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SearchViewModel(searchRobotUseCase, toggleArchiveRobotUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
