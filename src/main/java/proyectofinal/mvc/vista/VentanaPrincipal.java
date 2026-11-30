package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    public static final int ANCHO_VENTANA = 1000;
    public static final int ALTO_VENTANA = 800;

    public static final String PANTALLA_BIENVENIDA = "BIENVENIDA";
    public static final String PANTALLA_INSTRUCCIONES = "INSTRUCCIONES";
    public static final String PANTALLA_JUEGO = "JUEGO";
    public static final String PANTALLA_GAME_OVER = "GAME_OVER";

    private CardLayout cardLayout;
    private JPanel contenedorPrincipal;

    private PanelBienvenida panelBienvenida;
    private PanelInstrucciones panelInstrucciones;
    private PanelJuego panelJuego;
    private PanelGameOver panelGameOver;

    public VentanaPrincipal() {
        setTitle("StarRunner: Escape de la nebulosa");
        setSize(ANCHO_VENTANA, ALTO_VENTANA);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        contenedorPrincipal = new JPanel(cardLayout);

        panelBienvenida = new PanelBienvenida(this);
        panelInstrucciones = new PanelInstrucciones(this);
        panelJuego = new PanelJuego(null);
        panelGameOver = new PanelGameOver(this);

        contenedorPrincipal.add(panelBienvenida, PANTALLA_BIENVENIDA);
        contenedorPrincipal.add(panelInstrucciones, PANTALLA_INSTRUCCIONES);
        contenedorPrincipal.add(panelJuego, PANTALLA_JUEGO);
        contenedorPrincipal.add(panelGameOver, PANTALLA_GAME_OVER);

        this.add(contenedorPrincipal);
        mostrarPantalla(PANTALLA_BIENVENIDA);
    }

    public void mostrarPantalla(String nombrePantalla) {
        cardLayout.show(contenedorPrincipal, nombrePantalla);
    }

    public PanelJuego getPanelJuego() {
        return panelJuego;
    }

    public PanelGameOver getPanelGameOver() {
        return panelGameOver;
    }

    public PanelBienvenida getPanelBienvenida() {
        return panelBienvenida;
    }
}
