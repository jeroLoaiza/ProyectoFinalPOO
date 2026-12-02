# StarRunner: Escape de la Nebulosa

Videojuego 2D en Java (Swing) desarrollado con el patrón **Modelo - Vista - Controlador (MVC)** para la asignatura **Programación Orientada a Objetos (POO)** de la Universidad Autónoma de Manizales (UAM).

## Integrantes

- Jerónimo Loaiza Ospina
- Esteban Murillo
- Kevin Kacen Ng

**Docente:** Diana Henao

## ¿De qué trata el juego?

Eres el piloto de una nave atrapada en una nebulosa. Debes esquivar asteroides y naves piratas, recoger ítems y sobrevivir el mayor tiempo posible para conseguir el mejor puntaje.

- Empiezas con **3 vidas**.
- Si un enemigo te golpea, **pierdes 1 vida**.
- **Estrella:** +50 puntos.
- **Corazón:** +1 vida (máximo 3).
- **Núcleo de poder:** superpoder por 5 segundos. La nave cambia de apariencia, no pierde vidas y cada enemigo que choque se destruye y suma +100 puntos.
- Cada 10 segundos el juego se vuelve más rápido.
- Cuando te quedas sin vidas aparece el **Game Over** con tu puntaje, tu tiempo y el **Top 3** de mejores jugadores.

## Controles

| Tecla | Acción |
|---|---|
| W / ↑ | Arriba |
| S / ↓ | Abajo |
| A / ← | Izquierda |
| D / → | Derecha |
| Joystick izquierdo o cruceta | Mover la nave con un control (conectarlo antes de abrir el juego) |

## Cómo ejecutarlo

1. Abrir el proyecto en **IntelliJ IDEA** (requiere **Java 17** o superior).
2. Esperar a que Maven descargue la librería **Jamepad** (definida en `pom.xml`).
3. Ejecutar la clase `proyectofinal.mvc.Main`.

## Estructura del proyecto

```
src/main/java/proyectofinal/mvc/
├── Main.java          → punto de entrada
├── modelo/            → entidades del juego y ranking
├── vista/             → ventana y pantallas (Swing)
└── controlador/       → lógica del juego, eventos y sonido
src/main/recursos/     → imágenes y sonidos
```

## Tecnologías

- Java 17 + Swing (interfaz gráfica)
- `javax.swing.Timer` y `Thread` (tiempo, animación y sonido)
- `javax.sound.sampled` (sonidos .wav)
- [Jamepad 1.3.2](https://github.com/WilliamAHartman/Jamepad) (soporte para control/gamepad)
