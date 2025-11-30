package ojeda.carlos.examen2.data

import retrofit2.http.GET

interface RickMortyApi {
    // Aquí le decimos: "Ve a la ruta /character y tráeme la lista"
    @GET("character")
    suspend fun getPersonajes(): PersonajeResponse
}