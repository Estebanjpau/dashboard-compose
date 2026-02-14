# Decisiones de Arquitectura

## ¿Por qué desarrollaste la aplicación de esta manera?

### 1. Extensibilidad
El reto principal es agregar nuevas features el próximo mes sin romper la funcionalidad, ni tener que modificar código en el futuro.

*   **Solución:** Usamos polimorfismo en la capa de datos. Definimos una clase abstracción `FeedItem` como una superclase.
*   **Beneficio:** Para agregar "Cripto", creamos una nueva clase de datos `CryptoItem` y su componente visual (`CryptoCard`). Luego, lo registras en el `rendererMap` en `MainActivity`. De esa forma no tienes que modificar otras data class, viewmodel, use-cases, ets.

### 2. Resiliencia y Tolerancia a Fallos
Los servicios pueden fallar, como ocurre con MarketingService (20% probabilidad fallo) pero desarrollamos la app de forma responsiva para que se adapte a este inconveniente cuando suceda, además de agregar Skeletons para mejor interacción visual, todo pensado para el performance y garantizar calidad en la experiencia del usuario.

*   **Solución:** En el repositorio (`DashboardRepositoryImpl`), lanzamos cada petición en una corrutina independiente (`launch`) dentro de un `channelFlow`.
*   **Beneficio:** Si el servicio de Marketing falla o tarda en cargar, cualquier otro servicio funcionara de forma independiente. Además, capturamos la excepción específica de Marketing y emitimos un estado vacío(Manejamos la visibilidad del Skeleton con esto), sin afectar al resto de la pantalla.

### 3. Experiencia de Usuario (Perceived Performance)
La UX/UI de este proyecto esta pensada para dar la sensación de carga rápida, sin bloquear la vista por ningun motivo.

*   **Solución:** Usamos Skeletons, evitando las fastidiosas pantallas con spinners y simular cargas más rápidas.
*   **Beneficio:** El repositorio emite inmediatamente objetos `LoadingItem` (ej. `BankingLoadingItem`). La UI sabe que debe pintar una animación de carga en el lugar exacto donde irá el contenido. Cuando llegan los datos reales, el flujo se actualiza automáticamente y el esqueleto desaparece.

### Resumen Técnico
*   **Arquitectura:** MVVM (Model-View-ViewModel) con Clean Architecture simplificada.
*   **Manejo de Estado:** `StateFlow` y `UiState` inmutable, asegurando una única fuente de verdad.
*   **UI:** Jetpack Compose 100% declarativo.
*   **Concurrencia:** Kotlin Coroutines & Flow para manejar múltiples streams de datos asíncronos en paralelo.
