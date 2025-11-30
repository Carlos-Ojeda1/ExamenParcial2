package ojeda.carlos.examen2.data

import com.google.gson.annotations.SerializedName

// Esta clase representa la respuesta "envoltura" que da la API
data class PersonajeResponse(
    @SerializedName("results") val results: List<Personaje>
)

// Esta clase representa a cada personaje individual
data class Personaje(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("status") val status: String,
    @SerializedName("species") val species: String,
    @SerializedName("image") val image: String
)