package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;

/**
 * Panel de instrucciones que muestra los controles y las reglas del juego.
 * Permite al usuario volver a la pantalla de bienvenida mediante un botón.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 2.0
 */
public class PanelInstrucciones extends JPanel{
    private VentanaPrincipal ventana;
    private JButton JButtonVolverAlInicio;
    private JLabel JLabelControles;
    private JLabel JLabelInstruccion1;
    private JLabel JLabelInstruccion2;
    private JLabel JLabelEnemigos;
    private JLabel JLabelAsteroides;
    private JLabel JLabelInstruccion3;
    private JLabel JLabelItems;
    private JLabel JLabelEstrella;
    private JLabel JLabelSuperPoder;
    private JLabel JLabelInstruccion4;
    private JLabel JLabelInstruccion5;
    private JPanel JPanelMainInstrucciones;

    /**
     * Constructor del panel de instrucciones. Configura el diseño principal
     * y asigna la acción al botón de volver al inicio.
     *
     * @param ventana la ventana principal de la aplicación
     */
    public PanelInstrucciones(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout());
        add(JPanelMainInstrucciones, BorderLayout.CENTER);

        JButtonVolverAlInicio.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA));
    }
}
