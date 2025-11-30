package ojeda.carlos.examen2.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ojeda.carlos.examen2.data.Personaje
import ojeda.carlos.examen2.data.PersonajeRepository
import javax.inject.Inject

@HiltViewModel
class PersonajesViewModel @Inject constructor(
    private val repository: PersonajeRepository
) : ViewModel() {

    // Estado interno (mutable)
    private val _state = MutableStateFlow<List<Personaje>>(emptyList())
    // Estado público (inmutable)
    val state: StateFlow<List<Personaje>> = _state.asStateFlow()

    init {
        // Cargar personajes al iniciar
        viewModelScope.launch {
            try {
                val result = repository.getPersonajes()
                _state.value = result
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}