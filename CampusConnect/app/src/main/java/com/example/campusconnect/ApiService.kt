package com.example.campusconnect

import retrofit2.http.GET

/**
 * Interfaz de servicio para Retrofit.
 * Define las llamadas HTTP GET a las diferentes APIs utilizadas.
 */
interface ApiService {

    /**
     * Obtiene una lista de productos.
     */
    @GET("products")
    suspend fun getProducts(): List<Product>

    /**
     * Obtiene un usuario aleatorio (simulando un perfil).
     */
    @GET("api/")
    suspend fun getRandomUser(): RandomUserResponse
}