package es.lasalle.showstream.data.remote

/**
 * Representa los datos necesarios para iniciar sesión
 * @property email Correo electrónico del usuario.
 * @property password Contraseña del usuario.
 */
data class LoginRequest(
    val email: String,
    val password: String
)

