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
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 2.0
 */
public class PanelGameOver extends JPanel {

    private VentanaPrincipal ventana;
    private GestorRanking gestorRanking;
    private DefaultTableModel modeloTabla;

    private JPanel panelPrincipal;
    private JLabel lblTitulo;
    private JLabel lblResumen;
    private JLabel lblRankingTitulo;
    private JTable tablaRanking;
    private JButton btnReiniciar;
    private JButton btnSalir;
    private JButton btnVerTodos;
    private boolean mostrandoTodos = false;

    /**
     * Constructor del panel de Game Over. Configura el diseño del formulario
     * y crea la instancia del gestor de ranking.
     *
     * @param ventana la ventana principal de la aplicación
     */
    public PanelGameOver(VentanaPrincipal ventana) {
        this.ventana = ventana;
        this.gestorRanking = new GestorRanking();

        setLayout(new BorderLayout());
        add(panelPrincipal, BorderLayout.CENTER);

        configurarTabla();
        configurarBotones();
    }

    /**
     * Configura la tabla de ranking con sus columnas, encabezado y renderizadores.
     * La tabla no es editable y muestra el puesto, piloto, puntaje y tiempo.
     */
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
        tablaRanking.setForeground(Color.BLACK);
        tablaRanking.setBackground(new Color(255, 255, 255));
        tablaRanking.setGridColor(new Color(0, 0, 0));
        tablaRanking.setEnabled(false);
        tablaRanking.setFocusable(false);

        tablaRanking.getTableHeader().setFont(new Font("Monospaced", Font.BOLD, 12));
        tablaRanking.getTableHeader().setBackground(new Color(255, 255, 255));
        tablaRanking.getTableHeader().setForeground(new Color(84, 0, 255));
        tablaRanking.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < columnas.length; i++) {
            tablaRanking.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }
    }

    /**
     * Configura las acciones de los botones: Ver todos/Top 3, Salir y Reiniciar.
     * - Ver todos/Top 3: alterna entre mostrar el ranking completo o solo el top 3.
     * - Salir: limpia los campos de bienvenida y vuelve a la pantalla principal.
     * - Reiniciar: limpia los campos de bienvenida y vuelve a la pantalla principal.
     */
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

    /**
     * Actualiza la tabla de ranking según el modo actual (Top 3 o historial completo).
     * - Si se muestra Top 3: actualiza el título y los botones.
     * - Si se muestra historial completo: actualiza el título y los botones.
     */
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
