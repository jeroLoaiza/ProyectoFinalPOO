package proyectofinal.mvc.vista;

import proyectofinal.mvc.modelo.GestorRanking;
import proyectofinal.mvc.modelo.RegistroJugador;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


/**
 * Panel que muestra la pantalla de Game Over con el resumen de la partida,
 * la tabla de los mejores puntajes y botones para reiniciar o salir.
 */
public class PanelGameOver extends JPanel {

    private VentanaPrincipal ventana;
    private GestorRanking gestorRanking;
    private DefaultTableModel modeloTabla;

    // Estos atributos los enlaza automáticamente IntelliJ con tu PanelGameOver.form
    private JPanel panelPrincipal;
    private JLabel lblTitulo;
    private JLabel lblResumen;
    private JLabel lblRankingTitulo;
    private JTable tablaRanking;
    private JButton btnReiniciar;
    private JButton btnSalir;
    private JButton btnVerTodos;
    private boolean mostrandoTodos = false;

    public PanelGameOver(VentanaPrincipal ventana) {
        this.ventana = ventana;
        this.gestorRanking = new GestorRanking();

        // Monta el formulario diseñado en IntelliJ dentro de este JPanel
        setLayout(new BorderLayout());
        add(panelPrincipal, BorderLayout.CENTER);

        configurarTabla();
        configurarBotones();
    }

    private void configurarTabla() {
        String[] columnas = {"Puesto", "Piloto", "Puntaje", "Tiempo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaRanking.setModel(modeloTabla);
        tablaRanking.setRowHeight(26);
        tablaRanking.setFont(new Font("Monospaced", Font.BOLD, 12));
        tablaRanking.setForeground(Color.WHITE);
        tablaRanking.setBackground(new Color(16, 22, 38));
        tablaRanking.setGridColor(new Color(0, 210, 240));
        tablaRanking.setEnabled(false);
        tablaRanking.setFocusable(false);

        tablaRanking.getTableHeader().setFont(new Font("Monospaced", Font.BOLD, 12));
        tablaRanking.getTableHeader().setBackground(new Color(20, 30, 52));
        tablaRanking.getTableHeader().setForeground(new Color(130, 255, 130));
        tablaRanking.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < columnas.length; i++) {
            tablaRanking.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }
    }

    private void configurarBotones() {

        btnVerTodos.addActionListener(e -> {
            mostrandoTodos = !mostrandoTodos;
            actualizarTablaRanking();
        });

        btnSalir.addActionListener(e -> {
            ventana.getPanelBienvenida().limpiarCampos();
            ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA);
        });


        btnReiniciar.addActionListener(e -> {
            ventana.getPanelBienvenida().limpiarCampos();
            ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA);
        });
    }

    private void actualizarTablaRanking() {
        modeloTabla.setRowCount(0);

        List<RegistroJugador> lista;
        if (mostrandoTodos) {
            lblRankingTitulo.setText("Historial Completo de pilotos");
            btnVerTodos.setText("Ver solo top3");
            lista = gestorRanking.obtenerTodos();
        } else {
            lblRankingTitulo.setText("Top 3 mejores pilotos");
            btnVerTodos.setText("Ver todos los registros");
            lista = gestorRanking.obtenerTop3();
        }

        int puesto = 1;
        for (RegistroJugador reg : lista) {
            modeloTabla.addRow(new Object[]{
                    puesto++,
                    reg.getNombre(),
                    reg.getPuntaje(),
                    reg.getTiempoSegundos() + "s"
            });
        }
    }

    /**
     * Muestra los resultados de la partida finalizada y actualiza la tabla
     * con las tres mejores puntuaciones del ranking.
     */
    public void mostrarResultados(String nombreJugador, int puntajeFinal, int tiempoSobrevivido) {
        lblResumen.setText("PILOTO: " + nombreJugador + "  |  PUNTAJE: " + puntajeFinal + "  |  TIEMPO: " + tiempoSobrevivido + "s");

        RegistroJugador nuevoRegistro = new RegistroJugador(nombreJugador, puntajeFinal, tiempoSobrevivido);
        gestorRanking.guardarRegistro(nuevoRegistro);

        modeloTabla.setRowCount(0);
        List<RegistroJugador> top3 = gestorRanking.obtenerTop3();

        for (int i = 0; i < top3.size(); i++) {
            RegistroJugador r = top3.get(i);
            Object[] fila = {(i + 1), r.getNombre(), r.getPuntaje(), r.getTiempoSegundos() + "s"};
            modeloTabla.addRow(fila);
        }
    }
}
