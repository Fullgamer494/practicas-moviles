package com.example.examu2.domain.repository

import com.example.examu2.data.local.database.FormularioDao
import com.example.examu2.domain.model.FormularioModel
import kotlinx.coroutines.flow.Flow

class FormularioRepository(private val formularioDao: FormularioDao) {

    val todosLosFormularios: Flow<List<FormularioModel>> = formularioDao.obtenerTodos()

    suspend fun insertar(formulario: FormularioModel) {
        formularioDao.insertar(formulario)
    }

    suspend fun eliminarFormulario(formulario: FormularioModel) {
        formularioDao.eliminar(formulario)
    }
}