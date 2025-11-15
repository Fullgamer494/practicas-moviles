package com.malaguita.students_room

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.malaguita.students_room.data.local.StudentDatabase
import com.malaguita.students_room.data.repository.StudentRepositoryImpl
import com.malaguita.students_room.presentation.MainScreen
import com.malaguita.students_room.ui.theme.Students_roomTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = StudentDatabase.getDatabase(applicationContext)
        val repository = StudentRepositoryImpl(database.studentDao())

        setContent {
            Students_roomTheme {
                MainScreen(repository = repository)
            }
        }
    }
}