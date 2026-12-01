package proyectofinal.mvc.vista;

import proyectofinal.mvc.controlador.ControladorJuego;
import proyectofinal.mvc.controlador.ReproductorSonido;
import proyectofinal.mvc.modelo.NaveJugador;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    public static final int ANCHO_VENTANA = 500;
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
    private ControladorJuego controladorJuego;
    private ReproductorSonido sonidoMenu = new ReproductorSonido();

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
        configurarAcciones();
        mostrarPantalla(PANTALLA_BIENVENIDA);
    }

    private void configurarAcciones() {
        panelBienvenida.setAccionIniciar(() -> {
            String nombreJugador = panelBienvenida.getNombreJugador();
            if (nombreJugador.isEmpty()) {
                nombreJugador = "Piloto Anónimo";
            }
            NaveJugador naveJugador = new NaveJugador(ANCHO_VENTANA / 2 - 36, ALTO_VENTANA - 125,72,72,6, nombreJugador);
            panelJuego.setJugador(naveJugador);

            if(controladorJuego != null) {
                controladorJuego.finalizarPartida();
            }
            controladorJuego = new ControladorJuego(naveJugador , panelJuego, this);
            sonidoMenu.detenerTodo();

            mostrarPantalla(PANTALLA_JUEGO);
            panelJuego.requestFocusInWindow();
            controladorJuego.iniciar();
        });
    }

    public void mostrarPantalla(String nombrePantalla) {
        cardLayout.show(contenedorPrincipal, nombrePantalla);
        if (PANTALLA_BIENVENIDA.equals(nombrePantalla) && !sonidoMenu.estaSonandoMusica()) {
            sonidoMenu.reproducir("/inicio.wav", true);
        }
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
