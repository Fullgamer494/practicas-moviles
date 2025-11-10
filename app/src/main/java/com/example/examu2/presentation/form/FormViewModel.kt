import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.examu2.domain.model.FormularioModel
import com.example.examu2.domain.repository.FormularioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class FormularioViewModel(private val repository: FormularioRepository) : ViewModel() {

    val todosLosFormularios: Flow<List<FormularioModel>> = repository.todosLosFormularios

    fun guardarFormulario(nombre: String, email: String, telefono: String) {
        viewModelScope.launch {
            val formulario = FormularioModel(
                nombre = nombre,
                email = email,
                telefono = telefono
            )
            repository.insertar(formulario)
        }
    }

    fun eliminarFormulario(formulario: FormularioModel) {
        viewModelScope.launch {
            repository.eliminarFormulario(formulario)
        }
    }
}

class FormularioViewModelFactory(private val repository: FormularioRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FormularioViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FormularioViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}