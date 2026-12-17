package es.lasalle.showstream.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa una serie almacenada en la base de datos local.
 *
 * @property id Identificador único de la serie.
 * @property name Nombre de la serie.
 * @property imageUrl Dirección de la imagen de la serie.
 * @property genres Géneros de la serie.
 * @property premiered Fecha de estreno.
 * @property rating Valoración media.
 * @property status Estado de emisión.
 * @property summary Resumen de la serie.
 * @property officialSite Sitio web oficial.
 */
@Entity(tableName = "shows")
data class ShowEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val genres: String,
    val premiered: String?,
    val rating: Double?,
    val status: String?,
    val summary: String?,
    val officialSite: String?
)