package com.malaguita.students_room.domain.repository

import com.malaguita.students_room.domain.model.Student
import kotlinx.coroutines.flow.Flow

interface StudentRepository {
    fun getAllStudents(): Flow<List<Student>>
    suspend fun getStudentById(id: Int): Student?
    suspend fun saveStudent(student: Student)
    suspend fun deleteStudent(student: Student)
}
