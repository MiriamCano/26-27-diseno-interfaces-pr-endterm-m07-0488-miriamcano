package es.lasalle.showstream.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Configura y proporciona el acceso a la API de TVMaze.
 */
object TvMazeClient {

    private const val BASE_URL = "https://api.tvmaze.com/"

    val api: TvMazeApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TvMazeApi::class.java)
    }
}
