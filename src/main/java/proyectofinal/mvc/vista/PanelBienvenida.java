package proyectofinal.mvc.vista;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.net.URL;

public class PanelBienvenida extends JPanel {

    private VentanaPrincipal ventana;
    private Image imagenFondo;
    private JTextField txtNombreJugador;
    private JButton btnIniciar;
    private JButton btnInstrucciones;
    private JButton btnSalir;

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

    private JButton crearBotonTransparente() {
        JButton boton = new JButton();
        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagenFondo != null) {
            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public void setAccionIniciar(Runnable accion) {
        for (var l : btnIniciar.getActionListeners()) {
            btnIniciar.removeActionListener(l);
        }
        btnIniciar.addActionListener(e -> accion.run());
    }

    public JButton getBtnIniciar() {
        return btnIniciar;
    }

    public JButton getBtnInstrucciones() {
        return btnInstrucciones;
    }

    public String getNombreJugador() {
        return txtNombreJugador.getText().trim();
    }

    public void limpiarCampos() {
        txtNombreJugador.setText("");
    }
}