package es.lasalle.showstream.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import es.lasalle.showstream.data.local.entity.ShowEntity
import kotlinx.coroutines.flow.Flow

/**
 * Define las operaciones de acceso a los datos de las series almacenadas en Room.
 */
@Dao
interface ShowDao {

    /**
     * Obtiene todas las series guardadas
     * Flow permite observar los cambios de la tabla y actualizar la interfaz automáticamente.
     */
    @Query("SELECT * FROM shows")
    fun getAllShows(): Flow<List<ShowEntity>>

    /**
     * Obtiene una serie concreta mediante su identificador.
     *
     * @param showId Identificador de la serie.
     * @return Flujo con la serie encontrada o null.
     */
    @Query("SELECT * FROM shows WHERE id = :showId")
    fun getShowById(showId: Int): Flow<ShowEntity?>

    /**
     * Inserta o actualiza una lista de series
     * Si una serie ya existe, sustituye sus datos.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(shows: List<ShowEntity>)

    /**
     * Elimina todas las series almacenadas.
     */
    @Query("DELETE FROM shows")
    suspend fun deleteAll()
}
