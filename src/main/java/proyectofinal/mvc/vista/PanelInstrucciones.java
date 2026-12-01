/**
 * Panel que muestra las instrucciones de juego con la descripción de controles
 * y objetivos de la misión.
 *
 * @version 1.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */
package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;

/**
 * Panel que muestra las instrucciones de juego con la descripción de controles
 * y objetivos de la misión.
 *
 * @version 1.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */
public class PanelInstrucciones extends JPanel {
    private VentanaPrincipal ventana;
    private JButton btnVolver;

    /**
     * Constructor del panel de instrucciones. Inicializa la etiqueta con las reglas
     * del juego y el botón para volver al inicio.
     *
     * @param ventana Referencia a la ventana principal que controla el cambio de pantallas.
     */
    public PanelInstrucciones(VentanaPrincipal ventana) {
        this.ventana = ventana;

        setBackground(Color.BLACK);
        setLayout(null);

        JLabel lblTitulo = new JLabel("INSTRUCCIONES DE MISIÓN", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(Color.CYAN);
        lblTitulo.setBounds(20, 60, 460, 50);
        add(lblTitulo);

        String textoReglas = "<html><div style='text-align: center;'>" +
                "CONTROLES: Usa las flechas IZQUIERDA , DERECHA , ARRIBA Y ABAJO o w,a,s,d para mover tu nave.<br><br>" +
                "PELIGROS: Esquiva los asteroides y las naves piratas.<br><br>" +
                "RECURSOS: Recoge estrellas para sumas puntos, corazones para recuperar tu vidas.<br><br>" +
                "y  núcleos de energia para activar el SUPERPODER temporal" +
                "</div></html>";

        JLabel lblReglas = new JLabel(textoReglas, SwingConstants.CENTER);
        lblReglas.setFont(new Font("Arial", Font.PLAIN, 16));
        lblReglas.setForeground(Color.WHITE);
        lblReglas.setBounds(30, 150, 440, 380);
        add(lblReglas);

        btnVolver = new JButton("VOLVER AL INICIO");
        btnVolver.setBounds(100, 600, 300, 50);
        add(btnVolver);

        btnVolver.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA));
    }
}
