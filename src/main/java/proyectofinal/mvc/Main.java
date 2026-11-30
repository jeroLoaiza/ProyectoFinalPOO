package proyectofinal.mvc;

import proyectofinal.mvc.controlador.ControladorJuego;
import proyectofinal.mvc.modelo.NaveJugador;
import proyectofinal.mvc.vista.PanelJuego;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int ancho = 500;
            int alto = 800;

            NaveJugador jugador = new NaveJugador(ancho / 2 - 25, alto - 100, 50, 50, 6, "Prueba");
            PanelJuego panel = new PanelJuego(jugador);

            JFrame frame = new JFrame("Prueba StarRunner - PanelJuego");
            frame.setSize(ancho, alto);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.add(panel);
            frame.setVisible(true);

            panel.requestFocusInWindow();

            ControladorJuego controlador = new ControladorJuego(jugador, panel);
            controlador.iniciar();
        });
    }
}