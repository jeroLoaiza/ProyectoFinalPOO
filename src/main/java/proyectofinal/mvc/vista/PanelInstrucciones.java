package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;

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

    public PanelInstrucciones(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout());
        add(JPanelMainInstrucciones, BorderLayout.CENTER);

        JButtonVolverAlInicio.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA));
    }
}
