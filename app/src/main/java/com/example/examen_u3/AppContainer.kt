package com.example.examen_u3

import android.content.Context
import androidx.room.Room
import com.example.examen_u3.data.local.AppDatabase
import com.example.examen_u3.data.remote.RobotGenerator
import com.example.examen_u3.data.repository.RobotRepositoryImpl
import com.example.examen_u3.domain.repository.RobotRepository
import com.example.examen_u3.domain.usecase.GetArchivedRobotsUseCase
import com.example.examen_u3.domain.usecase.GetConveyorBeltRobotsUseCase
import com.example.examen_u3.domain.usecase.SearchRobotUseCase
import com.example.examen_u3.domain.usecase.ToggleArchiveRobotUseCase

class AppContainer(context: Context) {

    private val database by lazy {
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "soul_factory.db"
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    private val generator by lazy { RobotGenerator() }

    val repository: RobotRepository by lazy {
        RobotRepositoryImpl(generator, database.robotDao)
    }

    val getConveyorBeltRobotsUseCase by lazy { GetConveyorBeltRobotsUseCase(repository) }
    val searchRobotUseCase by lazy { SearchRobotUseCase(repository) }
    val getArchivedRobotsUseCase by lazy { GetArchivedRobotsUseCase(repository) }
    val toggleArchiveRobotUseCase by lazy { ToggleArchiveRobotUseCase(repository) }
}
