package com.example.examen_u3.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.examen_u3.domain.model.Robot

@Entity(tableName = "archived_robots")
data class RobotEntity(
    @PrimaryKey val id: String,
    val imageUrl: String,
    val status: String
) {
    fun toRobot(): Robot {
        return Robot(
            id = id,
            imageUrl = imageUrl,
            status = status,
            isArchived = true
        )
    }
}

fun Robot.toEntity(): RobotEntity {
    return RobotEntity(
        id = id,
        imageUrl = imageUrl,
        status = status
    )
}
