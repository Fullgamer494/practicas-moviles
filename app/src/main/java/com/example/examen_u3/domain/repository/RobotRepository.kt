package com.example.examen_u3.domain.repository

import com.example.examen_u3.domain.model.Robot
import kotlinx.coroutines.flow.Flow

interface RobotRepository {
    suspend fun getConveyorBeltRobots(count: Int): List<Robot>
    suspend fun searchRobot(seed: String): Robot
    fun getArchivedRobots(): Flow<List<Robot>>
    suspend fun toggleArchiveRobot(robot: Robot)
}
