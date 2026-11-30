package proyectofinal.mvc.view;

import proyectofinal.mvc.model.GestorRanking;
import proyectofinal.mvc.model.RegistroJugador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class PanelGameOver extends JPanel {

    private VentanaPrincipal ventana;
    private GestorRanking gestorRanking;

    private JLabel lblResumenPartida;
    private JTable tablaTop3;
    private DefaultTableModel modeloTabla;
    private JButton btbReiniciar;

    public PanelGameOver(VentanaPrincipal ventana) {
        this.ventana = ventana;
        this.gestorRanking = new GestorRanking();

        setBackground(Color.BLACK);
        setLayout(null);

        JLabel lblTitulo = new JLabel("MISIÓN FALLIDA - GAME OVER", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 36));
        lblTitulo.setForeground(Color.RED);
        lblTitulo.setBounds(100, 40, 800, 50);
        add(lblTitulo);

        lblResumenPartida = new JLabel("PILOTO: --- | Puntaje: 0 | Tiempo 0s", SwingConstants.CENTER);
        lblResumenPartida.setFont(new Font("Arial", Font.BOLD, 20));
        lblResumenPartida.setForeground(Color.WHITE);
        lblResumenPartida.setBounds(100, 110, 800, 40);
        add(lblResumenPartida);

        JLabel lblTituloTabla = new JLabel("TOP 3 MEJORES PILOTOS DE LA GALAXIA", SwingConstants.CENTER);
        lblTituloTabla.setFont(new Font("Arial", Font.BOLD, 22));
        lblTituloTabla.setForeground(Color.YELLOW);
        lblTituloTabla.setBounds(100, 190, 800, 40);
        add(lblTituloTabla);

        String[] columnas = {"Puesto", "Piloto", "Tiempo (s)"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaTop3 = new JTable(modeloTabla);
        tablaTop3.setRowHeight(35);
        tablaTop3.setFont(new Font("Arial", Font.PLAIN, 16));
        tablaTop3.setEnabled(false);

        JScrollBar scrollBar = new JScrollBar(tablaTop3);
        scrollBar.setBounds(200, 240, 600, 160);
        add(scrollBar);

        btbReiniciar = new JButton("VOLVER A JUGAR");
        btbReiniciar.setBounds(350, 500, 300, 50);
        add(btbReiniciar);

        btbReiniciar.addActionListener(e -> {
            ventana.getPanelBienvenida().limpiarCampos();
            ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA);
        });
    }

    public void mostrarResultados(String nombreJugador, int puntajeFinal, int tiempoSobrevivido) {

        lblResumenPartida.setText(
                "Piloto: " + nombreJugador +
                "  |  Puntaje: " + puntajeFinal +
                "  |  Tiempo: " + tiempoSobrevivido + "s"
        );

        RegistroJugador nuevoRegistro = new RegistroJugador(nombreJugador, puntajeFinal, tiempoSobrevivido);
        gestorRanking.guardarRegistro(nuevoRegistro);

        modeloTabla.setRowCount(0);
        List<RegistroJugador> top3 = gestorRanking.obtenerTop3();

        for(int i = 0; i < top3.size(); i+++){
            RegistroJugador r = top3.get(i);
            Object[] fila = { (i + 1), r.getNombre(), r.getPuntaje(), r.getTiempoSegundos() };
            modeloTabla.addRow(fila);
        }
    }

}
