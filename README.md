# PedidoRapido - Kotlin y Jetpack Compose

Proyecto de ejemplo para una práctica de DAM2.

## 1. Abrir el proyecto

1. Descomprime `PedidoRapido.zip`.
2. Abre la carpeta `PedidoRapido` desde Android Studio.
3. Espera a que termine la sincronización de Gradle.

## 2. Configurar la dirección del servidor

Abre:

`app/src/main/java/com/example/pedidorapido/api/RetrofitClient.kt`

Cambia esta línea:

`private const val BASE_URL = "http://192.168.1.100:5000/"`

y sustituye `192.168.1.100` por la IP real del ordenador donde está funcionando el servidor REST.

La dirección completa del servicio será:

`http://IP_DEL_PC:5000/api/productos`

El móvil o emulador y el ordenador servidor deben poder comunicarse por la red.

**Importante:** en el emulador estándar de Android, si el servidor se ejecuta en el mismo ordenador, normalmente se utiliza `10.0.2.2` en lugar de `localhost`. En un móvil físico hay que poner la IP local del ordenador.

## 3. Respuesta esperada del servidor

El servicio debe devolver un JSON con esta estructura:

```json
[
  {"id": 1, "nombre": "Bocadillo vegetal", "precio": 3.50},
  {"id": 2, "nombre": "Zumo de naranja", "precio": 1.80},
  {"id": 3, "nombre": "Pincho de tortilla", "precio": 2.75},
  {"id": 4, "nombre": "Pieza de fruta", "precio": 1.20},
  {"id": 5, "nombre": "Producto sorpresa", "precio": 4.10}
]
```

## 4. Qué utiliza el proyecto

- **Jetpack Compose:** interfaz gráfica.
- **LazyColumn:** lista de productos.
- **Retrofit y Gson:** petición GET y conversión del JSON a objetos Kotlin.
- **Corrutinas:** ejecutar la petición sin bloquear la interfaz.
- **Preferences DataStore:** guardar y recuperar el nombre del último producto elegido.

## 5. Prueba

1. Ejecuta la aplicación.
2. Comprueba que aparece `Última elección: Ninguna` la primera vez.
3. Pulsa `Cargar productos`.
4. Elige un producto.
5. Comprueba que cambia el texto de la última elección.
6. Cierra y vuelve a abrir la aplicación: debe mantenerse el producto elegido.
7. Si el servidor no está disponible, debe aparecer el mensaje de error indicado en el enunciado.

## Nota

El proyecto incluye la configuración para permitir HTTP sin cifrar, porque el enunciado utiliza una dirección `http://`. Para una aplicación real se debería utilizar HTTPS.
