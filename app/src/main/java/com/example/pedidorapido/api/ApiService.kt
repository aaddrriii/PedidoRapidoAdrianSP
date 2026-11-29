package com.example.pedidorapido.api

import com.example.pedidorapido.model.Producto
import retrofit2.http.GET

interface ApiService {
    @GET("api/productos")
    suspend fun obtenerProductos(): List<Producto>
}
