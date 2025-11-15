package com.malaguita.students_room.presentation.analysis

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.malaguita.students_room.domain.model.Student
import com.malaguita.students_room.domain.repository.StudentRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class GroupStats(
    val group: String,
    val average: Double,
    val best: Student?,
    val worst: Student?,
    val students: List<Student>
)

data class AnalysisState(
    val generalAverage: Double = 0.0,
    val bestStudent: Student? = null,
    val worstStudent: Student? = null,
    val groupStats: List<GroupStats> = emptyList()
)

class AnalysisViewModel(
    repository: StudentRepository
) : ViewModel() {

    val analysisState: StateFlow<AnalysisState> = repository.getAllStudents()
        .map { students ->
            if (students.isEmpty()) {
                AnalysisState()
            } else {
                val generalAverage = students.map { it.score }.average()
                val bestStudent = students.maxByOrNull { it.score }
                val worstStudent = students.minByOrNull { it.score }

                val groupStats = students
                    .groupBy { it.group }
                    .map { (group, groupStudents) ->
                        GroupStats(
                            group = group,
                            average = groupStudents.map { it.score }.average(),
                            best = groupStudents.maxByOrNull { it.score },
                            worst = groupStudents.minByOrNull { it.score },
                            students = groupStudents.sortedByDescending { it.score }
                        )
                    }
                    .sortedBy { it.group }

                AnalysisState(
                    generalAverage = generalAverage,
                    bestStudent = bestStudent,
                    worstStudent = worstStudent,
                    groupStats = groupStats
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = AnalysisState()
        )

    class Factory(private val repository: StudentRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(AnalysisViewModel::class.java)) {
                return AnalysisViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
