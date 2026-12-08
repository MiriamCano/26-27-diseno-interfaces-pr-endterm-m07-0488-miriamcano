
package es.lasalle.showstream.data.remote

import com.google.gson.Gson
import es.lasalle.showstream.BuildConfig

/**
 * Gestiona las operaciones de autenticación de ShowStream
 * Se encarga de comunicarse con el servicio de login y devolver la respuesta recibida del servidor.
 */
class LoginRepository {

    /**
     * Envía las credenciales del usuario al servicio de autenticación
     * @param email Correo electrónico del usuario.
     * @param password Contraseña del usuario.
     * @return Respuesta del servicio de autenticación.
     */
    suspend fun login(
        email: String,
        password: String
    ): LoginResponse {

        val response = RetrofitClient.loginApi.login(
            apiKey = BuildConfig.AUTH_API_KEY,
            request = LoginRequest(
                email = email,
                password = password
            )
        )

        if (response.isSuccessful) {
            return response.body()
                ?: throw Exception("El servidor no ha devuelto ninguna respuesta.")
        }

        // Recupera el cuerpo de la respuesta cuando existe un error HTTP.
        val errorJson = response.errorBody()?.string()

        // Convierte el JSON de error en nuestro modelo LoginResponse.
        val errorResponse = try {
            Gson().fromJson(errorJson, LoginResponse::class.java)
        } catch (e: Exception) {
            null
        }

        throw Exception(
            errorResponse?.error
                ?: "Error de autenticación: ${response.code()}"
        )
    }
}