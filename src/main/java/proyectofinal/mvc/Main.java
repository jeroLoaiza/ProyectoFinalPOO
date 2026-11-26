package proyectofinal.mvc;

import proyectofinal.mvc.controller.ReproductorSonido;

public class Main {
        public static void main(String[] args) throws InterruptedException {
            ReproductorSonido sonido = new ReproductorSonido();

            // Prueba 1: sonido en bucle (ej. inicio.wav o juego.wav)
            sonido.reproducir("/sonido/inicio.wav", true);
            Thread.sleep(3000);

            // Prueba 2: efecto corto sin bucle (ej. colision.wav o despegue.wav)
            sonido.reproducir("/sonido/colision.wav", false);
            Thread.sleep(2000);

            sonido.detenerTodo();
        }

}
