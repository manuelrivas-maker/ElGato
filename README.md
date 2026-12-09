# ElGato (Processing)

Proyecto desarrollado en Java utilizando la librería "core" de **Processing** desde Visual Studio Code, estructurado de forma modular en 5 bloques lógicos para facilitar el desarrollo colaborativo y el control de versiones con Git y GitHub.

## Arquitectura por Bloques

* **Bloque 1 — Configuración y Variables Globales** *(Manuel Alejandro Rivas Perdomo)*: Inicialización de la ventana (`600x600`), matriz del tablero y variables de estado.
* **Bloque 2 — Interfaz Gráfica** *(Manuel Alejandro Rivas Perdomo)*: Renderizado de la cuadrícula y representación visual de las fichas (`X` y `O`) leyendo la matriz.
* **Bloque 3 - Interaccion y seleccioón de casillas** *(Ana Camila Camacho López)*: Capturar acciones del usuario mediante el método mousePressed(), que detecta cuando se hace clic dentro de la ventana de juego.
* **Bloque 4 -  Control de turnos y flujo** *(Sergio Antonio Gonzalez Mascorro)*: Gestión de la lógica de cambio de turno entre jugadores (procesarTurno()) y restablecimiento del tablero y variables de estado para iniciar una nueva partida (reiniciarJuego()`).
## Estructura del proyecto

* `src/JuegoGato.java` : Código fuente principal estructurado por bloques.
* `lib/core-4.5.6.jar` : Librería gráfica central de Processing.

## Instrucciones de ejecución

1. Clonar el repositorio en su equipo local.
2. Abrir la carpeta raíz del proyecto en **Visual Studio Code** (con el *Extension Pack for Java* instalado).
3. Verificar que `lib/core-4.5.6.jar` esté cargado en *Referenced Libraries*.
4. Ejecutar el método `main` dentro de `src/JuegoGato.java`.
