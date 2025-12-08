package com.example.examen_u3.domain.usecase

import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.repository.RobotRepository

class GetConveyorBeltRobotsUseCase(
    private val repository: RobotRepository
) {
    suspend operator fun invoke(count: Int = 10): List<Robot> {
        return repository.getConveyorBeltRobots(count)
    }
}
