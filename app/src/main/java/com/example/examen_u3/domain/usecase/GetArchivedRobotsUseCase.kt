package com.example.examen_u3.domain.usecase

import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.repository.RobotRepository
import kotlinx.coroutines.flow.Flow

class GetArchivedRobotsUseCase(
    private val repository: RobotRepository
) {
    operator fun invoke(): Flow<List<Robot>> {
        return repository.getArchivedRobots()
    }
}
