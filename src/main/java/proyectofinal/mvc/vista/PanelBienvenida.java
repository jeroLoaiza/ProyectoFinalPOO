package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;

public class PanelBienvenida extends JPanel {
    private VentanaPrincipal ventana;
    private JTextField txtNombreJuegador;
    private JButton btnIniciar;
    private JButton btnInstrucciones;

    public PanelBienvenida(VentanaPrincipal ventana) {
        this.ventana = ventana;

        setBackground(Color.BLACK);

        setLayout(null);

        JLabel lblTitulo = new JLabel("STARRUNNER: ESCAPE DE LA NEBULOSA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 32));
        lblTitulo.setForeground(Color.CYAN);
        lblTitulo.setBounds(100, 60, 800, 50);
        add(lblTitulo);


        JLabel lblIntegrantes = new JLabel("Desarrollado por: Jeronimo Loaiza Ospina, Esteban Murillo, Kevin Kacen - Programacion Orientada a Objetos", SwingConstants.CENTER);
        lblIntegrantes.setForeground(Color.WHITE);
        lblIntegrantes.setBounds(100, 130, 800, 40);
        add(lblIntegrantes);

        JLabel lblPedirNombre = new JLabel("Ingresa tu nombre de piloto:", SwingConstants.CENTER);
        lblPedirNombre.setFont(new Font("Arial", Font.BOLD, 18));
        lblPedirNombre.setForeground(Color.WHITE);
        lblPedirNombre.setBounds(300, 350, 400, 30);
        add(lblPedirNombre);

        txtNombreJuegador = new JTextField();
        txtNombreJuegador.setBounds(300, 380, 400, 30);
        add(txtNombreJuegador);

        btnIniciar = new JButton("INICIAR MISIÓN");
        btnIniciar.setBounds(350, 460, 300, 45);
        btnIniciar.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_JUEGO));
        add(btnIniciar);

        btnInstrucciones = new JButton("INSTRUCCIONES");
        btnInstrucciones.setBounds(350, 520, 300, 45);
        btnInstrucciones.addActionListener(e -> ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_INSTRUCCIONES));
        add(btnInstrucciones);
    }

    // ... dentro de PanelBienvenida ...

    public void setAccionIniciar(Runnable accionIniciar) {
        btnIniciar.addActionListener(e -> accionIniciar.run());
    }

    public JButton getBtnIniciar() {
        return btnIniciar;
    }

    public JButton getBtnInstrucciones() {
        return btnInstrucciones;
    }

    public String getNombreJugador() {
        return txtNombreJuegador.getText().trim();
    }

    public void limpiarCampos() {
        txtNombreJuegador.setText("");
    }
}
