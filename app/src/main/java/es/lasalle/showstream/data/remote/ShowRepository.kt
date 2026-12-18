package es.lasalle.showstream.data.remote

import android.content.Context
import es.lasalle.showstream.data.local.ShowDatabase
import es.lasalle.showstream.data.local.entity.ShowEntity
import kotlinx.coroutines.flow.Flow

/**
 * Gestiona la obtención y almacenamiento de series.
 * Se comunica con TVMaze mediante Retrofit y guarda los resultados en la base de datos local Room.
 */
class ShowRepository(context: Context) {

    private val showDao = ShowDatabase
        .getDatabase(context)
        .showDao()

    /**
     * Observa las series almacenadas localmente.
     *
     * @return Flujo con la lista de series.
     */
    fun observeShows(): Flow<List<ShowEntity>> {
        return showDao.getAllShows()
    }

    /**
     * Observa una serie concreta mediante su identificador.
     *
     * @param showId Identificador de la serie.
     * @return Flujo con la serie encontrada o null.
     */
    fun observeShowById(showId: Int): Flow<ShowEntity?> {
        return showDao.getShowById(showId)
    }
    /**
     * Descarga las series de TVMaze y las guarda en Room.
     */
    suspend fun refreshShows() {
        val shows = TvMazeClient.api.getShows()

        val entities = shows.map { show ->
            ShowEntity(
                id = show.id,
                name = show.name,
                imageUrl = show.image?.medium,
                genres = show.genres.joinToString(", "),
                premiered = show.premiered,
                rating = show.rating?.average,
                status = show.status,
                summary = show.summary,
                officialSite = show.officialSite
            )
        }

        showDao.insertAll(entities)
    }

    /**
     * Elimina todas las series almacenadas en Room.
     */
    suspend fun clearLocalShows() {
        showDao.deleteAll()
    }
}
