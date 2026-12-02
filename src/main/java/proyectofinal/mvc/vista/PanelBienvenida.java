package proyectofinal.mvc.vista;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.net.URL;

/**
 * Panel de bienvenida del juego que muestra la imagen de fondo, el campo para
 * ingresar el nombre del jugador y botones para iniciar, ver instrucciones o salir.
 *
 * @version 2.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */

public class PanelBienvenida extends JPanel {

    /** Ventana principal que controla el cambio de pantallas. */
    private VentanaPrincipal ventana;
    /** Imagen de fondo de la pantalla de bienvenida. */
    private Image imagenFondo;
    /** Campo de texto donde el jugador escribe su nombre. */
    private JTextField txtNombreJugador;
    /** Botón transparente para iniciar la partida. */
    private JButton btnIniciar;
    /** Botón transparente para ver las instrucciones. */
    private JButton btnInstrucciones;
    /** Botón transparente para cerrar el juego. */
    private JButton btnSalir;

    /**
 * Constructor del panel de bienvenida. Inicializa los componentes visuales
 * incluyendo el campo de texto para el nombre del jugador y los botones de acción.
 *
 * @param ventana Referencia a la ventana principal que controla el cambio de pantallas.
 */
    public PanelBienvenida(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(null);
        setBackground(new Color(13, 12, 22));

        cargarImagen();

        // Campo de texto transparente encima del recuadro oscuro de la imagen
        txtNombreJugador = new JTextField();
        txtNombreJugador.setOpaque(false);
        txtNombreJugador.setHorizontalAlignment(SwingConstants.CENTER);
        txtNombreJugador.setFont(new Font("Monospaced", Font.BOLD, 20));
        txtNombreJugador.setForeground(new Color(130, 255, 130));
        txtNombreJugador.setCaretColor(Color.WHITE);
        txtNombreJugador.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(txtNombreJugador);

        // Botones transparentes encima de los 3 recuadros morados de la imagen
        btnIniciar = crearBotonTransparente();
        btnIniciar.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_JUEGO));
        add(btnIniciar);

        btnInstrucciones = crearBotonTransparente();
        btnInstrucciones.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_INSTRUCCIONES));
        add(btnInstrucciones);

        btnSalir = crearBotonTransparente();
        btnSalir.addActionListener(e -> System.exit(0));
        add(btnSalir);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                ubicarComponentes();
            }
        });
        ubicarComponentes();
    }

    /**
     * Posiciona y dimensiona los componentes del panel (campo de nombre y botones)
     * de forma proporcional al tamaño actual de la ventana.
     */
    private void ubicarComponentes() {
        int w = getWidth() > 0 ? getWidth() : 486;
        int h = getHeight() > 0 ? getHeight() : 763;

        // Cuadro de texto para el nombre del piloto
        txtNombreJugador.setBounds((int) (w * 0.075), (int) (h * 0.536), (int) (w * 0.850), (int) (h * 0.064));

        // 3 botones: Iniciar misión, Instrucciones y Salir
        btnIniciar.setBounds((int) (w * 0.156), (int) (h * 0.669), (int) (w * 0.688), (int) (h * 0.070));
        btnInstrucciones.setBounds((int) (w * 0.156), (int) (h * 0.770), (int) (w * 0.688), (int) (h * 0.070));
        btnSalir.setBounds((int) (w * 0.156), (int) (h * 0.871), (int) (w * 0.688), (int) (h * 0.070));
    }

    /**
     * Crea un botón transparente sin bordes ni fondo, con cursor de mano,
     * utilizado para superponerlo sobre las zonas interactivas de la imagen de fondo.
     *
     * @return El botón transparente recién creado.
     */
    private JButton crearBotonTransparente() {
        JButton boton = new JButton();
        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    /**
     * Carga la imagen de fondo del panel de bienvenida desde los recursos.
     * Intenta primero con la extensión .jpg y luego con .png.
     */
    private void cargarImagen() {
        try {
            URL url = getClass().getResource("/fondoinicio.jpg");
            if (url == null) {
                url = getClass().getResource("/fondoinicio.png");
            }
            if (url != null) {
                imagenFondo = ImageIO.read(url);
            } else {
                System.err.println("No se encontró /fondoinicio.jpg");
            }
        } catch (IOException e) {
            System.err.println("Error al cargar fondoinicio: " + e.getMessage());
        }
    }

    /**
     * Dibuja la imagen de fondo del panel de bienvenida sobre el contexto gráfico.
     *
     * @param g Contexto gráfico en el que se dibuja.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagenFondo != null) {
            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
        }
    }

    /**
     * Reemplaza el manejador de acción del botón de inicio por la acción indicada.
     * Elimina cualquier listener previo para evitar ejecuciones duplicadas.
     *
     * @param accion Acción a ejecutar cuando se pulse el botón de iniciar.
     */
    public void setAccionIniciar(Runnable accion) {
        for (var l : btnIniciar.getActionListeners()) {
            btnIniciar.removeActionListener(l);
        }
        btnIniciar.addActionListener(e -> accion.run());
    }

    /**
     * Obtiene el botón de iniciar misión.
     *
     * @return El botón de iniciar.
     */
    public JButton getBtnIniciar() {
        return btnIniciar;
    }

    /**
     * Obtiene el botón de instrucciones.
     *
     * @return El botón de instrucciones.
     */
    public JButton getBtnInstrucciones() {
        return btnInstrucciones;
    }

    /**
     * Obtiene el nombre del jugador ingresado en el campo de texto,
     * eliminando espacios en blanco al inicio y al final.
     *
     * @return El nombre del jugador sin espacios sobrantes.
     */
    public String getNombreJugador() {
        return txtNombreJugador.getText().trim();
    }

    /**
     * Limpia el campo de texto del nombre del jugador.
     */
    public void limpiarCampos() {
        txtNombreJugador.setText("");
    }
}