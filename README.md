# MesaYa

App Android nativa en Kotlin para listar, crear y cancelar reservas de mesas.
Una reserva solo se puede cancelar si faltan más de dos horas.

## Diagrama de capas

```mermaid
flowchart TD
    P[Presentación: ReservasScreen y ReservasViewModel] --> D[Dominio: Reserva, CrearReserva, CancelarReserva, ReservasRepository]
    R[Datos: ReservasRepositoryEnMemoria] --> D
    R --> L[(Almacenamiento local: lista en memoria)]
    R -. propuesto .-> S[Servicio remoto: API REST]
```

## Patrón elegido: MVVM

La pantalla observa un `StateFlow` del ViewModel y le envía las acciones del usuario.
El ViewModel recibe el repositorio por constructor y el dominio no depende de Android.

## Capturas

| Lista | Giro 1                        | Giro 2                        | Logcat                         |
|---|-------------------------------|-------------------------------|--------------------------------|
| ![Lista](capturas/lista.png) | ![Giro 1](capturas/giro1.png) | ![Giro 2](capturas/giro2.png) | ![Logcat](capturas/logcat.png) |

## Cómo ejecutar

1. Clonar el repositorio y abrirlo en Android Studio.
2. Esperar la sincronización de Gradle.
3. Ejecutar en un emulador o teléfono con Android 8.0 (API 26) o superior.
4. Las pruebas están en `CancelarReservaTest`.

## Limitaciones y mejora propuesta

Las reservas se pierden si se cierra la app. Como mejora de conectividad y persistencia,
se propone usar Room como base local y sincronizar con una API REST cuando haya red.

## Autor

Darwin Mendoza, sexto ciclo de Ingeniería de Software, Universidad Politécnica Salesiana.