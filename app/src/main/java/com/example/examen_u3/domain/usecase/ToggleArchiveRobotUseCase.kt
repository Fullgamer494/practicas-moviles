package com.example.examen_u3.domain.usecase

import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.repository.RobotRepository

class ToggleArchiveRobotUseCase(
    private val repository: RobotRepository
) {
    suspend operator fun invoke(robot: Robot) {
        repository.toggleArchiveRobot(robot)
    }
}
