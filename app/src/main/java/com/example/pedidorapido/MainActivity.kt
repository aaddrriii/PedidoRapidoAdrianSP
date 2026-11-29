package com.example.pedidorapido

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pedidorapido.api.RetrofitClient
import com.example.pedidorapido.datos.Preferencias
import com.example.pedidorapido.model.Producto
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val preferencias = Preferencias(applicationContext)

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaPrincipal(preferencias)
                }
            }
        }
    }
}

@Composable
fun PantallaPrincipal(preferencias: Preferencias) {
    val scope = rememberCoroutineScope()
    val ultimaEleccion by preferencias.ultimoProducto.collectAsState(initial = "Ninguna")

    var listaProductos by remember { mutableStateOf<List<Producto>>(emptyList()) }
    var cargando by remember { mutableStateOf(false) }
    var mensajeError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "PedidoRápido",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFD84315)
        )

        Text(
            text = "Tu compra, de forma sencilla",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Último producto elegido: $ultimaEleccion",
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(12.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                scope.launch {
                    cargando = true
                    mensajeError = ""

                    try {
                        listaProductos = RetrofitClient.api.obtenerProductos()
                    } catch (e: Exception) {
                        listaProductos = emptyList()
                        mensajeError = "No se han podido cargar los productos. Comprueba tu conexión."
                    }

                    cargando = false
                }
            },
            enabled = !cargando,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (cargando) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                    color = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Cargando...")
            } else {
                Text("Cargar productos")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (listaProductos.isEmpty() && !cargando && mensajeError.isEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Pulsa «Cargar productos» para ver el catálogo.")
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(listaProductos) { producto ->
                    ProductoItem(
                        producto = producto,
                        alElegir = {
                            scope.launch {
                                preferencias.guardarProducto(producto.nombre)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductoItem(producto: Producto, alElegir: () -> Unit) {
    val emoji = when (producto.id) {
        1 -> "🥪"
        2 -> "🧃"
        3 -> "🥚"
        4 -> "🍎"
        5 -> "🎁"
        else -> "🍽️"
    }

    Card(
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xFFFFE0B2), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 24.sp)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombre,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Text(
                    text = "%.2f €".format(producto.precio),
                    color = Color(0xFFD84315),
                    fontWeight = FontWeight.Bold
                )
            }

            Button(onClick = alElegir) {
                Text("Elegir")
            }
        }
    }
}