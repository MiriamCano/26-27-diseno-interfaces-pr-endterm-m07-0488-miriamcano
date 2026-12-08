
package es.lasalle.showstream.data.remote

/**
 * Representa la respuesta recibida del servicio de autenticación
 * @property ok Indica si el inicio de sesión ha sido correcto
 * @property message Mensaje devuelto por el servidor
 * @property error Descripción del error, si existe
 * @property token Token de respuesta del servicio
 */
data class LoginResponse(
    val ok: Boolean,
    val message: String? = null,
    val error: String? = null,
    val token: String? = null
)
