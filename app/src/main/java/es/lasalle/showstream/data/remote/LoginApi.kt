package es.lasalle.showstream.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Headers

/**
 * Define las operaciones de comunicación con el servicio de autenticación
 */
interface LoginApi {

    /**
     * Envía las credenciales del usuario al servicio para iniciar sesión
     * @param apiKey Clave de acceso enviada en la cabecera
     * @param request Datos de acceso del usuario
     */
    @Headers("Content-Type: application/json")
    @POST("login")
    suspend fun login(
        @Header("X-Api-Key") apiKey: String,
        @Body request: LoginRequest
    ): Response<LoginResponse>
}