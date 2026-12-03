package proyectofinal.mvc.vista;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.net.URL;

/**
 * Panel que muestra las instrucciones de juego: controles, enemigos, ítems,
 * superpoder y reglas generales de la misión. Las instrucciones están dibujadas
 * en una imagen de fondo y el botón "Volver al inicio" es un botón transparente
 * ubicado encima del recuadro dibujado en la imagen.
 *
 * @version 3.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */
public class PanelInstrucciones extends JPanel {

    /** Ventana principal que controla el cambio de pantallas. */
    private VentanaPrincipal ventana;

    /** Botón transparente para regresar a la pantalla de bienvenida. */
    private JButton btnVolver;

    /** Imagen de fondo con las instrucciones del juego. */
    private Image imagenFondo;

    /**
     * Constructor del panel de instrucciones. Carga la imagen con las reglas
     * del juego y crea el botón para volver al inicio.
     *
     * @param ventana Referencia a la ventana principal que controla el cambio de pantallas.
     */
    public PanelInstrucciones(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(null);
        setBackground(Color.BLACK);

        cargarImagen();

        // Botón transparente encima del recuadro "Volver al inicio" de la imagen
        btnVolver = new JButton();
        btnVolver.setOpaque(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setBorderPainted(false);
        btnVolver.setFocusPainted(false);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA));
        add(btnVolver);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                ubicarComponentes();
            }
        });
        ubicarComponentes();
    }

    /**
     * Posiciona el botón de volver de forma proporcional al tamaño actual del panel,
     * en el mismo lugar que el botón "Salir" de la pantalla de bienvenida.
     */
    private void ubicarComponentes() {
        int w = getWidth() > 0 ? getWidth() : 486;
        int h = getHeight() > 0 ? getHeight() : 763;
        btnVolver.setBounds((int) (w * 0.156), (int) (h * 0.871), (int) (w * 0.688), (int) (h * 0.070));
    }

    /**
     * Carga la imagen de fondo de las instrucciones desde la carpeta de recursos.
     */
    private void cargarImagen() {
        try {
            URL url = getClass().getResource("/imagenes/fondoinstrucciones.jpg");
            if (url != null) {
                imagenFondo = ImageIO.read(url);
            } else {
                System.err.println("No se encontró /fondoinstrucciones.jpg");
            }
        } catch (IOException e) {
            System.err.println("Error al cargar fondoinstrucciones: " + e.getMessage());
        }
    }

    /**
     * Dibuja la imagen de fondo de las instrucciones ajustada al tamaño del panel.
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
}