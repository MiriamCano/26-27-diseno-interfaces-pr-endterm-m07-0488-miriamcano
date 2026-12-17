package es.lasalle.showstream.data.remote

/**
 * Representa una serie recibida desde la API de TVMaze.
 *
 * @property id Identificador de la serie.
 * @property name Nombre de la serie.
 * @property genres Géneros de la serie.
 * @property premiered Fecha de estreno.
 * @property rating Valoración media.
 * @property status Estado de emisión.
 * @property summary Resumen de la serie.
 * @property officialSite Sitio web oficial.
 * @property image Imágenes disponibles de la serie.
 */
data class Show(
    val id: Int,
    val name: String,
    val genres: List<String> = emptyList(),
    val premiered: String? = null,
    val rating: ShowRating? = null,
    val status: String? = null,
    val summary: String? = null,
    val officialSite: String? = null,
    val image: ShowImage? = null
)

/**
 * Representa la valoración media de una serie.
 */
data class ShowRating(
    val average: Double? = null
)

/**
 * Representa las imágenes disponibles de una serie.
 */
data class ShowImage(
    val medium: String? = null,
    val original: String? = null
)

