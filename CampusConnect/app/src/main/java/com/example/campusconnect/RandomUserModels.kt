package com.example.campusconnect

import com.google.gson.annotations.SerializedName

/**
 * Modelo de la respuesta de la API de Random User (nivel superior).
 */
data class RandomUserResponse(
    val results: List<User>
)

/**
 * Modelo para un usuario individual dentro de la respuesta.
 */
data class User(
    val gender: String,
    val name: Name,
    val location: Location,
    val email: String,
    val phone: String,
    val picture: Picture
)

/**
 * Modelo para el nombre del usuario.
 */
data class Name(
    val title: String,
    val first: String,
    val last: String
) {
    /**
     * Función helper para obtener el nombre completo en formato legible.
     */
    fun getFullName(): String = "$first $last"
}

/**
 * Modelo para la ubicación del usuario.
 */
data class Location(
    val street: Street,
    val city: String,
    val state: String,
    val country: String,
    val postcode: Any
) {
    /**
     * Función helper para obtener la ubicación completa en formato legible.
     */
    fun getFullLocation(): String = "$city, $country"
}

/**
 * Modelo para la calle.
 */
data class Street(
    val number: Int,
    val name: String
)

/**
 * Modelo para las URLs de las imágenes de perfil.
 */
data class Picture(
    @SerializedName("large")
    val largeUrl: String,
    val medium: String,
    val thumbnail: String
)