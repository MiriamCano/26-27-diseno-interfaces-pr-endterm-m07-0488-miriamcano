package es.lasalle.showstream.data.remote

import retrofit2.http.GET

/**
 * Define las operaciones de consulta de series en TVMaze.
 */
interface TvMazeApi {

    /**
     * Obtiene el listado completo de series disponibles
     * @return Lista de series recibidas desde TVMaze
     */
    @GET("shows")
    suspend fun getShows(): List<Show>
}
