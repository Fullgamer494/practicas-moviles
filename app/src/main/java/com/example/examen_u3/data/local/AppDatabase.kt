package com.example.examen_u3.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [RobotEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract val robotDao: RobotDao
}
