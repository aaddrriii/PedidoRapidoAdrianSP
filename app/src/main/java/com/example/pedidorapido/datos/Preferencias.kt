package com.example.pedidorapido.datos

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// DataStore guarda los datos de forma persistente en el dispositivo.
private val Context.dataStore by preferencesDataStore(name = "preferencias_pedido")

class Preferencias(private val context: Context) {

    private val claveUltimoProducto = stringPreferencesKey("ultimo_producto")

    // Devuelve el último producto elegido. Si no existe, devuelve "Ninguna".
    val ultimoProducto: Flow<String> = context.dataStore.data.map { preferencias ->
        preferencias[claveUltimoProducto] ?: "Ninguna"
    }

    // Guarda el nombre del producto seleccionado.
    suspend fun guardarProducto(nombre: String) {
        context.dataStore.edit { preferencias ->
            preferencias[claveUltimoProducto] = nombre
        }
    }
}
