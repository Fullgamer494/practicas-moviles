package com.example.examu2.presentation.viewsModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.examu2.presentation.data.FormModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FormViewModel: ViewModel() {
    private val _lista = MutableStateFlow<List<FormModel>>(emptyList())
    val lista = _lista.asStateFlow()

    var isLoading by mutableStateOf(false)
        private set


    fun saveData(userName: String, userPhone: String, userEmail: String) {
        if (userName.isBlank() || userPhone.isBlank() || userEmail.isBlank()) {
            return
        }

        val newId = (_lista.value.maxOfOrNull { it.id } ?: 0) + 1

        val newEntry = FormModel(
            id = newId,
            user = userName,
            email = userEmail,
            phoneNumber = userPhone.toLongOrNull() ?: 0
        )

        _lista.value = _lista.value + newEntry
    }
}