package es.lasalle.showstream.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Centraliza la configuración de Retrofit para el servicio de login
 */
object RetrofitClient {
    /**
     * Dirección base del servicio de autenticación
     */
    private const val BASE_URL =
        "https://authfunction-vqjksimkta-ew.a.run.app/"

    /**
     * Instancia de la API de autenticación.
     */
    val loginApi: LoginApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LoginApi::class.java)
    }
}