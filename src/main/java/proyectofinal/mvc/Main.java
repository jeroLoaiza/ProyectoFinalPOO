package proyectofinal.mvc;

import proyectofinal.mvc.vista.VentanaPrincipal;
import javax.swing.*;

/**
 * Clase principal de entrada de la aplicación del juego StarRunner.
 * Inicia la ventana principal de la aplicación utilizando Swing.
 *
 * @version 2.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */

public class Main {

    /**
     * Crea la clase principal. No se usa: el juego arranca desde {@link #main(String[])}.
     */
    public Main() {
    }
    /**
     * Punto de entrada del juego. Crea y muestra la ventana principal
     * dentro del hilo de eventos de Swing.
     *
     * @param args argumentos de la línea de comandos (no se usan).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}