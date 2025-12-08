package com.example.examen_u3.domain.usecase

import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.repository.RobotRepository

class SearchRobotUseCase(
    private val repository: RobotRepository
) {
    suspend operator fun invoke(seed: String): Robot {
        return repository.searchRobot(seed)
    }
}
