package ojeda.carlos.examen2.data

import javax.inject.Inject

// @Inject le dice a Hilt: "Cuando alguien pida este repositorio, tú sabes cómo crearlo"
class PersonajeRepository @Inject constructor(
    private val api: RickMortyApi
){
    suspend fun getPersonajes(): List<Personaje> {
        // Llamamos a la API y extraemos solo la lista de resultados
        return api.getPersonajes().results
    }
}