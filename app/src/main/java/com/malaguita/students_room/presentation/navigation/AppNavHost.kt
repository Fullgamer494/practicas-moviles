package com.malaguita.students_room.presentation.navigation

sealed class Screen(val route: String) {
    data object Dashboard : Screen("dashboard")
    data object StudentForm : Screen("student_form/{studentId}") {
        fun createRoute(studentId: Int? = null): String {
            return "student_form/${studentId ?: -1}"
        }
    }
    data object Analysis : Screen("analysis")
}
