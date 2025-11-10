package com.example.examu2.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "formularios")
data class FormularioModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val email: String,
    val telefono: String
)