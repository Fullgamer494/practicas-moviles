package com.example.examen_u3.domain.model

data class Robot(
    val id: String, // Semilla
    val imageUrl: String,
    val status: String = "ACTIVE",
    val isArchived: Boolean = false
)
