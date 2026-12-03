package proyectofinal.mvc.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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

    public String getNombreJugador() {
        return JTextFieldNombre != null ? JTextFieldNombre.getText().trim() : "";
    }

    public void limpiarCampos() {
        if (JTextFieldNombre != null) {
            JTextFieldNombre.setText("");
        }
    }

    public JButton getBtnIniciar() {
        return JButtonIniciar;
    }

    public JButton getBtnInstrucciones() {
        return JButtonInstrucciones;
    }

}