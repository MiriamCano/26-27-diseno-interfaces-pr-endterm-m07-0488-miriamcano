package es.lasalle.showstream.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.lasalle.showstream.data.remote.LoginRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Representa el estado de la pantalla de inicio de sesión.
 *
 * @property isLoading Indica si se está realizando la petición.
 * @property isLoginSuccessful Indica si el acceso ha sido correcto.
 * @property errorMessage Mensaje de error, si existe.
 */
data class LoginUiState(
    val isLoading: Boolean = false,
    val isLoginSuccessful: Boolean = false,
    val errorMessage: String? = null
)

/**
 * Gestiona la lógica de inicio de sesión de ShowStream.
 *
 * Se comunica con LoginRepository y proporciona a la interfaz
 * el estado actual de la autenticación.
 */
class LoginViewModel(
    private val repository: LoginRepository = LoginRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())

    /**
     * Estado observable por la interfaz de usuario.
     */
    val uiState: StateFlow<LoginUiState> = _uiState

    /**
     * Comprueba las credenciales mediante el servicio de autenticación.
     *
     * @param email Correo electrónico introducido.
     * @param password Contraseña introducida.
     */
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = LoginUiState(isLoading = true)

            try {
                val response = repository.login(email, password)

                if (response.ok) {
                    _uiState.value = LoginUiState(
                        isLoginSuccessful = true
                    )
                } else {
                    _uiState.value = LoginUiState(
                        errorMessage = response.message
                    )
                }

            } catch (e: Exception) {
                _uiState.value = LoginUiState(
                    errorMessage = e.message ?: "Error al iniciar sesión."
                )
            }
        }
    }
}