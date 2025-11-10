package com.example.examu2.data.local.database

import androidx.room.*
import com.example.examu2.domain.model.FormularioModel
import kotlinx.coroutines.flow.Flow

@Dao
interface FormularioDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(formulario: FormularioModel)

    @Query("SELECT * FROM formularios ORDER BY id DESC")
    fun obtenerTodos(): Flow<List<FormularioModel>>

    @Query("SELECT * FROM formularios WHERE id = :id")
    suspend fun obtenerPorId(id: Int): FormularioModel?

    @Delete
    suspend fun eliminar(formulario: FormularioModel)

    @Update
    suspend fun actualizar(formulario: FormularioModel)
}