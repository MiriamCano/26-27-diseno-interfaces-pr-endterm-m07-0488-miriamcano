package es.lasalle.showstream.data.local

import android.content.Context

/**
 * Gestiona el estado de la sesión del usuario
 * Utiliza SharedPreferences para guardar localmente si el usuario ha iniciado sesión.
 */
class SessionManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "showstream_session",
        Context.MODE_PRIVATE
    )

    /**
     * Guarda que existe una sesión iniciada.
     */
    fun saveSession() {
        preferences.edit()
            .putBoolean("is_logged_in", true)
            .apply()
    }

    /**
     * Comprueba si existe una sesión iniciada.
     */
    fun isLoggedIn(): Boolean {
        return preferences.getBoolean("is_logged_in", false)
    }

    /**
     * Elimina la sesión del usuario.
     */
    fun clearSession() {
        preferences.edit()
            .clear()
            .apply()
    }
}
