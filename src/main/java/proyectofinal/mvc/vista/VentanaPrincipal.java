package proyectofinal.mvc.vista;

import proyectofinal.mvc.controlador.ControladorJuego;
import proyectofinal.mvc.controlador.ReproductorSonido;
import proyectofinal.mvc.modelo.NaveJugador;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal de la aplicación que gestiona las diferentes pantallas del juego.
 * Utiliza un CardLayout para cambiar entre la pantalla de bienvenida, instrucciones,
 * el juego y la pantalla de Game Over.
 *
 * @version 2.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */

public class VentanaPrincipal extends JFrame {
    /** Ancho de la ventana del juego, en píxeles. */
    public static final int ANCHO_VENTANA = 500;
    /** Alto de la ventana del juego, en píxeles. */
    public static final int ALTO_VENTANA = 800;

    /** Nombre de la pantalla de bienvenida dentro del CardLayout. */
    public static final String PANTALLA_BIENVENIDA = "BIENVENIDA";
    /** Nombre de la pantalla de instrucciones dentro del CardLayout. */
    public static final String PANTALLA_INSTRUCCIONES = "INSTRUCCIONES";
    /** Nombre de la pantalla de juego dentro del CardLayout. */
    public static final String PANTALLA_JUEGO = "JUEGO";
    /** Nombre de la pantalla de Game Over dentro del CardLayout. */
    public static final String PANTALLA_GAME_OVER = "GAME_OVER";

    /** Layout que permite cambiar entre pantallas sin cerrar la ventana. */
    private CardLayout cardLayout;
    /** Panel que contiene todas las pantallas del juego. */
    private JPanel contenedorPrincipal;

    /** Pantalla de bienvenida. */
    private PanelBienvenida panelBienvenida;
    /** Pantalla de instrucciones. */
    private PanelInstrucciones panelInstrucciones;
    /** Pantalla donde se dibuja la partida. */
    private PanelJuego panelJuego;
    /** Pantalla de Game Over con el Top 3. */
    private PanelGameOver panelGameOver;
    /** Controlador de la partida en curso. */
    private ControladorJuego controladorJuego;
    /** Reproductor de la música de los menús. */
    private ReproductorSonido sonidoMenu = new ReproductorSonido();

    /**
 * Constructor de la ventana principal. Configura el título, dimensiones, layout
 * de tarjetas (CardLayout) y añade todas las pantallas del juego (bienvenida,
 * instrucciones, juego y Game Over). Muestra la pantalla de bienvenida por defecto.
 */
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

    /**
     * Configura la acción del botón de iniciar en la pantalla de bienvenida.
     * Al pulsar, valida el nombre del jugador, crea la nave, el controlador
     * y cambia a la pantalla de juego iniciando la partida.
     */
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

    /**
     * Muestra la pantalla especificada haciendo cambio de panel usando CardLayout.
     * Si es la pantalla de bienvenida y no suena la música, la reproduce.
     *
     * @param nombrePantalla Nombre de la pantalla a mostrar (BIENVENIDA, INSTRUCCIONES, JUEGO, GAME_OVER).
     */
    public void mostrarPantalla(String nombrePantalla) {
        cardLayout.show(contenedorPrincipal, nombrePantalla);
        if (PANTALLA_BIENVENIDA.equals(nombrePantalla) && !sonidoMenu.estaSonandoMusica()) {
            sonidoMenu.reproducir("/inicio.wav", true);
        }
    }

    /**
     * Obtiene el panel de juego.
     *
     * @return El panel de juego.
     */
    public PanelJuego getPanelJuego() {
        return panelJuego;
    }

    /**
     * Obtiene el panel de Game Over.
     *
     * @return El panel de Game Over.
     */
    public PanelGameOver getPanelGameOver() {
        return panelGameOver;
    }

    /**
     * Obtiene el panel de bienvenida.
     *
     * @return El panel de bienvenida.
     */
    public PanelBienvenida getPanelBienvenida() {
        return panelBienvenida;
    }
}
