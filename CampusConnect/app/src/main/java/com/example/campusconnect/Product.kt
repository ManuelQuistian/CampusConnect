package com.example.campusconnect

import com.google.gson.annotations.SerializedName

/**
 * Modelo de datos para un producto, mapeando la respuesta de la API FakeStore.
 */
data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    @SerializedName("image")
    val imageUrl: String,
    val rating: Rating
)

data class Rating(
    val rate: Double,
    val count: Int
)