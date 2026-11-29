package com.example.pedidorapido.model

// Esta clase representa cada producto que llega desde el servidor.
data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double
)
