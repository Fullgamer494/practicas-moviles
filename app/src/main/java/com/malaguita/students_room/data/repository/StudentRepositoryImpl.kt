package com.malaguita.students_room.data.repository

import com.malaguita.students_room.data.local.StudentDao
import com.malaguita.students_room.data.local.StudentEntity
import com.malaguita.students_room.domain.model.Student
import com.malaguita.students_room.domain.repository.StudentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class StudentRepositoryImpl(
    private val studentDao: StudentDao
) : StudentRepository {

    override fun getAllStudents(): Flow<List<Student>> {
        return studentDao.getAllStudents().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getStudentById(id: Int): Student? {
        return studentDao.getStudentById(id)?.toDomain()
    }

    override suspend fun saveStudent(student: Student) {
        studentDao.upsertStudent(student.toEntity())
    }

    override suspend fun deleteStudent(student: Student) {
        studentDao.deleteStudent(student.toEntity())
    }

    private fun StudentEntity.toDomain(): Student {
        return Student(
            id = id,
            name = name,
            lastName = lastName,
            grade = grade,
            group = group,
            score = score
        )
    }

    private fun Student.toEntity(): StudentEntity {
        return StudentEntity(
            id = id,
            name = name,
            lastName = lastName,
            grade = grade,
            group = group,
            score = score
        )
    }
}
