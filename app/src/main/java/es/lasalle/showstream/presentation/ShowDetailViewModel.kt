package es.lasalle.showstream.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.lasalle.showstream.data.local.entity.ShowEntity
import es.lasalle.showstream.data.remote.ShowRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Gestiona la información de la pantalla de detalle de una serie.
 */
class ShowDetailViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = ShowRepository(application)

    private val _show = MutableStateFlow<ShowEntity?>(null)
    val show: StateFlow<ShowEntity?> = _show.asStateFlow()

    /**
     * Carga una serie concreta desde Room.
     *
     * @param showId Identificador de la serie.
     */
    fun loadShow(showId: Int) {
        viewModelScope.launch {
            repository.observeShowById(showId).collect { result ->
                _show.value = result
            }
        }
    }
}
