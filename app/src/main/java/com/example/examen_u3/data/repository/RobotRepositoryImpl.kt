package com.example.examen_u3.data.repository

import com.example.examen_u3.data.local.RobotDao
import com.example.examen_u3.data.local.toEntity
import com.example.examen_u3.data.remote.RobotGenerator
import com.example.examen_u3.domain.model.Robot
import com.example.examen_u3.domain.repository.RobotRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RobotRepositoryImpl(
    private val generator: RobotGenerator,
    private val dao: RobotDao
) : RobotRepository {

    override suspend fun getConveyorBeltRobots(count: Int): List<Robot> {
        val robots = generator.generateRobots(count)
        return robots.map { robot ->
            val isArchived = dao.getRobotById(robot.id) != null
            robot.copy(isArchived = isArchived)
        }
    }

    override suspend fun searchRobot(seed: String): Robot {
        val robot = generator.getRobot(seed)
        val isArchived = dao.getRobotById(robot.id) != null
        return robot.copy(isArchived = isArchived)
    }

    override fun getArchivedRobots(): Flow<List<Robot>> {
        return dao.getArchivedRobots().map { entities ->
            entities.map { it.toRobot() }
        }
    }

    override suspend fun toggleArchiveRobot(robot: Robot) {
        val existing = dao.getRobotById(robot.id)
        if (existing != null) {
            dao.deleteRobot(existing)
        } else {
            dao.insertRobot(robot.toEntity())
        }
    }
}
