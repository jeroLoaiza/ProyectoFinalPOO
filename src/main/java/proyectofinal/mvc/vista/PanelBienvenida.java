package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Panel de bienvenida que muestra la pantalla inicial del juego.
 * Permite al usuario ingresar su nombre, iniciar la partida,
 * ver las instrucciones o salir de la aplicación.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 2.0
 */
public class PanelBienvenida extends JPanel {
    private JPanel panelRaiz;
    private JTextField JTextFieldNombre;
    private JButton JButtonIniciar;
    private JButton JButtonInstrucciones;
    private JButton JButtonSalir;
    private JLabel JLabelTutulo;
    private JLabel JLabelSubTitulo;
    private JLabel JLabelDesarrollado;
    private JLabel JLabelIntegrantes;
    private JLabel JLabelMateria;
    private JLabel JLabelNombreMateria;
    private JLabel JLabelInstruccion;
    private JLabel JLabelImagen;

    private VentanaPrincipal ventana;

    /**
     * Constructor del panel de bienvenida. Configura el diseño principal y
     * asigna las acciones a los botones de iniciar, instrucciones y salir.
     *
     * @param ventana la ventana principal de la aplicación
     */
    public PanelBienvenida(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout());

        if (panelRaiz != null) {
            add(panelRaiz, BorderLayout.CENTER);
        }

        if (JButtonIniciar != null) {
            JButtonIniciar.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent actionEvent) {
                    if (validarNombre()) {
                        ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_JUEGO);
                    }
                }
            });
        }

        java.net.URL urlLogo = getClass().getResource("/imagenes/logouam.png");
        if (urlLogo != null && JLabelImagen != null) {
            ImageIcon icono = new ImageIcon(urlLogo);
            Image imgEscalada = icono.getImage().getScaledInstance(450, 150, Image.SCALE_SMOOTH);
            JLabelImagen.setIcon(new ImageIcon(imgEscalada));
            JLabelImagen.setText("");
        }

        if (JButtonInstrucciones != null) {
            JButtonInstrucciones.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent actionEvent) {
                    ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_INSTRUCCIONES);
                }
            });
        }

        if (JButtonSalir != null) {
            JButtonSalir.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent actionEvent) {
                    System.exit(0);
                }
            });
        }
    }

    /**
     * Valida que el nombre del jugador no esté vacío y solo contenga letras.
     * Si el nombre es válido, permite iniciar el juego; de lo contrario, muestra
     * un mensaje de error.
     *
     * @return true si el nombre es válido, false en caso contrario
     */
    private boolean validarNombre() {
        String nombrePiloto = getNombreJugador();

        if (nombrePiloto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese el nombre del piloto.", "Campo vacio", JOptionPane.WARNING_MESSAGE);
            if (JTextFieldNombre != null) {
                JTextFieldNombre.requestFocus();
            }
            return false;
        }
        if (!nombrePiloto.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) {
            JOptionPane.showMessageDialog(this, "El nombre del piloto solo debe contener letras (sin números ni símbolos).", "Nombre inválido", JOptionPane.ERROR_MESSAGE);
            if (JTextFieldNombre != null) {
                JTextFieldNombre.requestFocus();
            }
            return false;
        }
        return true;
    }

    /**
     * Establece la acción que se ejecutará al pulsar el botón de iniciar.
     * Reemplaza cualquier acción previa configurada en el botón.
     *
     * @param accion la acción a ejecutar cuando se pulse el botón de iniciar
     */
    public void setAccionIniciar(Runnable accion) {
        if (JButtonIniciar == null) {
            return;
        }
        for (ActionListener l : JButtonIniciar.getActionListeners()) {
            JButtonIniciar.removeActionListener(l);
        }
        JButtonIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                if (validarNombre()) {
                    accion.run();
                }
            }
        });
    }

    /**
     * Obtiene el nombre del jugador ingresado en el campo de texto.
     * Si el campo es nulo o está vacío, retorna una cadena vacía.
     *
     * @return el nombre del jugador ingresado
     */
    public String getNombreJugador() {
        return JTextFieldNombre != null ? JTextFieldNombre.getText().trim() : "";
    }

    /**
     * Limpia el campo de nombre del jugador.
     */
    public void limpiarCampos() {
        if (JTextFieldNombre != null) {
            JTextFieldNombre.setText("");
        }
    }

    /**
     * Obtiene el botón de iniciar.
     *
     * @return el botón de iniciar
     */
    public JButton getBtnIniciar() {
        return JButtonIniciar;
    }

    /**
     * Obtiene el botón de instrucciones.
     *
     * @return el botón de instrucciones
     */
    public JButton getBtnInstrucciones() {
        return JButtonInstrucciones;
    }

}