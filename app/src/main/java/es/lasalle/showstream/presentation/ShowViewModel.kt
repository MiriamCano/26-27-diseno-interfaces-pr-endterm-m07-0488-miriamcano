package es.lasalle.showstream.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.lasalle.showstream.data.remote.ShowRepository
import es.lasalle.showstream.data.local.entity.ShowEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Representa el estado de la pantalla del catálogo.
 *
 * @property shows Lista de series almacenadas localmente.
 * @property isLoading Indica si se están cargando los datos.
 * @property errorMessage Mensaje de error, si existe.
 */
data class ShowUiState(
    val shows: List<ShowEntity> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

/**
 * Gestiona la información del catálogo de ShowStream
 * Obtiene las series mediante ShowRepository y observa los datos almacenados en Room.
 */
class ShowViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = ShowRepository(application)

    private val _uiState = MutableStateFlow(ShowUiState())
    val uiState: StateFlow<ShowUiState> = _uiState.asStateFlow()

    init {
        observeShows()
        refreshShows()
    }

    /**
     * Observa los cambios de las series almacenadas en Room.
     */
    private fun observeShows() {
        viewModelScope.launch {
            repository.observeShows().collect { shows ->
                _uiState.value = _uiState.value.copy(shows = shows)
            }
        }
    }

    /**
     * Descarga las series de TVMaze y actualiza Room.
     */
    fun refreshShows() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                repository.refreshShows()
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = if (_uiState.value.shows.isEmpty()) {
                        "Error al cargar. Por favor, verifica tu conexión."
                    } else {
                        null
                    }
                )
            }
        }
    }

    /**
     * Elimina todas las series almacenadas localmente.
     */
    suspend fun clearLocalShows() {
        repository.clearLocalShows()
    }
}
