package com.example.examen_u3.data.remote

import com.example.examen_u3.common.Constants
import com.example.examen_u3.domain.model.Robot
import kotlinx.coroutines.delay
import java.util.UUID
import kotlin.random.Random

class RobotGenerator {

    suspend fun generateRobots(count: Int): List<Robot> {
        delay(800)
        val robots = mutableListOf<Robot>()
        repeat(count) {
            val seed = generateSeed()
            robots.add(
                Robot(
                    id = seed,
                    imageUrl = "${Constants.DICEBEAR_BASE_URL}?seed=$seed",
                    status = "ACTIVE"
                )
            )
        }
        return robots
    }

    suspend fun getRobot(seed: String): Robot {
        delay(500)
        return Robot(
            id = seed,
            imageUrl = "${Constants.DICEBEAR_BASE_URL}?seed=$seed",
            status = "ACTIVE"
        )
    }

    private fun generateSeed(): String {
        val prefix = ('A'..'Z').random()
        val number = Random.nextInt(100, 999)
        return "$prefix-$number-${UUID.randomUUID().toString().substring(0, 4).uppercase()}"
    }
}
