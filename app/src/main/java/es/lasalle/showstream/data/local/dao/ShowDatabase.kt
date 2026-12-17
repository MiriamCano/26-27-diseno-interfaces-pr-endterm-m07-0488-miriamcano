package es.lasalle.showstream.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import es.lasalle.showstream.data.local.dao.ShowDao
import es.lasalle.showstream.data.local.entity.ShowEntity

/**
 * Define la base de datos local de ShowStream
 * Contiene la tabla de series y proporciona acceso a las operaciones definidas en ShowDao.
 */
@Database(
    entities = [ShowEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ShowDatabase : RoomDatabase() {

    /**
     * Proporciona el acceso a las operaciones de series.
     */
    abstract fun showDao(): ShowDao

    companion object {

        @Volatile
        private var INSTANCE: ShowDatabase? = null

        /**
         * Obtiene la instancia única de la base de datos
         * Evita crear varias conexiones a la misma base de datos.
         */
        fun getDatabase(context: Context): ShowDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ShowDatabase::class.java,
                    "showstream_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}