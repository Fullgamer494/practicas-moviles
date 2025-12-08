package com.example.examen_u3.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RobotDao {

    @Query("SELECT * FROM archived_robots")
    fun getArchivedRobots(): Flow<List<RobotEntity>>

    @Query("SELECT * FROM archived_robots WHERE id = :id")
    suspend fun getRobotById(id: String): RobotEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRobot(robot: RobotEntity)

    @Delete
    suspend fun deleteRobot(robot: RobotEntity)
}
