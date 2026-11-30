package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;

public class PanelInstrucciones extends JPanel {
    private VentanaPrincipal ventana;
    private JButton btnVolver;

    public PanelInstrucciones(VentanaPrincipal ventana) {
        this.ventana = ventana;

        setBackground(Color.BLACK);
        setLayout(null);

        JLabel lblTitulo = new JLabel("INSTRUCCIONES DE MISIÓN", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 32));
        lblTitulo.setForeground(Color.CYAN);
        lblTitulo.setBounds(100, 60, 800, 50);
        add(lblTitulo);

        String textoReglas = "<html><ddiv style='text-align: center;'>" +
                "CONTROLES: Usa las flechas IZQUIERDA , DERECHA , ARRIBA Y ABAJO o w,a,s,d para mover tu nave.<br><br>" +
                "PELIGROS: Esquiva los asteroides y las naves piratas.<br><br>" +
                "RECURSOS: Recoge estrellas para sumas puntos, corazones para recuperar tu vidas.<br><br>" +
                "y  núcleos de energia para activar el SUPERPODER temporal" +
                "</div></html>";

        JLabel lblReglas = new JLabel(textoReglas, SwingConstants.CENTER);
        lblReglas.setFont(new Font("Arial", Font.PLAIN, 18));
        lblReglas.setForeground(Color.WHITE);
        lblReglas.setBounds(150, 180, 700, 350);
        add(lblReglas);

        btnVolver = new JButton("VOLVER AL INICIO");
        btnVolver.setBounds(350, 600, 300, 50);
        add(btnVolver);

        btnVolver.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA));
    }
}
