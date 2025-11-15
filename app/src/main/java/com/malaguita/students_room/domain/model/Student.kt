package com.malaguita.students_room.domain.model

data class Student(
    val id: Int = 0,
    val name: String = "",
    val lastName: String = "",
    val grade: String = "",
    val group: String = "",
    val score: Int = 0
)
