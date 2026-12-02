package proyectofinal.mvc.vista;

import proyectofinal.mvc.modelo.GestorRanking;
import proyectofinal.mvc.modelo.RegistroJugador;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.net.URL;
import java.util.List;

/**
 * Panel que muestra la pantalla de Game Over con el resumen de la partida,
 * la tabla de los mejores puntajes y botones para reiniciar o salir.
 *
 * @version 2.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */

public class PanelGameOver extends JPanel {

    private static final boolean MODO_GUIA = false;

    /** Ventana principal que controla el cambio de pantallas. */
    private VentanaPrincipal ventana;
    /** Gestor que guarda las partidas y devuelve el Top 3. */
    private GestorRanking gestorRanking;
    /** Imagen de fondo de la pantalla de Game Over. */
    private Image imagenFondo;

    /** Panel con el resumen de la partida (piloto, puntaje y tiempo). */
    private JPanel panelResumen;
    /** Etiqueta con el nombre del piloto. */
    private JLabel lblPiloto;
    /** Etiqueta con el puntaje final. */
    private JLabel lblPuntaje;
    /** Etiqueta con el tiempo total jugado. */
    private JLabel lblTiempo;

    /** Contenedor con desplazamiento de la tabla del Top 3. */
    private JScrollPane scrollTabla;
    /** Tabla que muestra las tres mejores partidas. */
    private JTable tablaTop3;
    /** Modelo de datos de la tabla del Top 3. */
    private DefaultTableModel modeloTabla;

    /** Botón para volver a la pantalla de bienvenida y jugar de nuevo. */
    private JButton btnReiniciar;
    /** Botón para cerrar el juego. */
    private JButton btnSalir;

    /**
 * Constructor del panel de Game Over. Inicializa todos los componentes visuales:
 * resumen de la partida, tabla de mejores puntuaciones y botones de acción.
 *
 * @param ventana Referencia a la ventana principal para navegar entre pantallas.
 */
    public PanelGameOver(VentanaPrincipal ventana) {
        this.ventana = ventana;
        this.gestorRanking = new GestorRanking();
        setLayout(null);
        setBackground(new Color(13, 12, 22));

        cargarImagen();

        // 1. Resumen de partida (Piloto, Puntaje, Tiempo)
        panelResumen = new JPanel(new GridLayout(3, 1, 0, 4));
        panelResumen.setOpaque(false);
        panelResumen.setBorder(MODO_GUIA ? new LineBorder(Color.YELLOW, 2) : null);

        lblPiloto = crearEtiqueta("PILOTO: ---", Color.WHITE);
        lblPuntaje = crearEtiqueta("PUNTAJE FINAL: 0", new Color(255, 220, 90));
        lblTiempo = crearEtiqueta("TIEMPO JUGADO: 0s", new Color(0, 240, 255));

        panelResumen.add(lblPiloto);
        panelResumen.add(lblPuntaje);
        panelResumen.add(lblTiempo);
        add(panelResumen);

        // 2. Tabla Top 3 con 4 columnas alineadas y sin interacción accidental
        String[] columnas = {"Puesto", "Piloto", "Puntaje", "Tiempo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaTop3 = new JTable(modeloTabla);
        tablaTop3.setRowHeight(26);
        tablaTop3.setFont(new Font("Monospaced", Font.BOLD, 11));
        tablaTop3.setForeground(Color.WHITE);
        tablaTop3.setOpaque(false);
        tablaTop3.setBackground(new Color(16, 22, 38));
        tablaTop3.setGridColor(new Color(0, 210, 240));
        tablaTop3.setEnabled(false);
        tablaTop3.setFocusable(false);
        tablaTop3.setRowSelectionAllowed(false);
        tablaTop3.setColumnSelectionAllowed(false);
        tablaTop3.setCellSelectionEnabled(false);
        tablaTop3.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tablaTop3.getColumnModel().getColumn(0).setPreferredWidth(52);
        tablaTop3.getColumnModel().getColumn(1).setPreferredWidth(145);
        tablaTop3.getColumnModel().getColumn(2).setPreferredWidth(62);
        tablaTop3.getColumnModel().getColumn(3).setPreferredWidth(62);

        tablaTop3.getTableHeader().setFont(new Font("Monospaced", Font.BOLD, 12));
        tablaTop3.getTableHeader().setBackground(new Color(20, 30, 52));
        tablaTop3.getTableHeader().setForeground(new Color(130, 255, 130));
        tablaTop3.getTableHeader().setReorderingAllowed(false);
        tablaTop3.getTableHeader().setResizingAllowed(false);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        centrado.setOpaque(false);
        centrado.setForeground(Color.WHITE);
        for (int i = 0; i < columnas.length; i++) {
            tablaTop3.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        scrollTabla = new JScrollPane(tablaTop3);
        scrollTabla.setOpaque(false);
        scrollTabla.getViewport().setOpaque(false);
        scrollTabla.setBorder(MODO_GUIA ? new LineBorder(Color.CYAN, 2) : BorderFactory.createEmptyBorder());
        add(scrollTabla);

        // 3. Botones Volver a jugar y Salir
        btnReiniciar = crearBotonGuia("REINICIAR", Color.MAGENTA);
        btnReiniciar.addActionListener(e -> {
            ventana.getPanelBienvenida().limpiarCampos();
            ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_BIENVENIDA);
        });
        add(btnReiniciar);

        btnSalir = crearBotonGuia("SALIR", Color.RED);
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

    /**
     * Posiciona y dimensiona todos los componentes del panel (resumen, tabla y botones)
     * de forma proporcional al tamaño actual de la ventana.
     */
    private void ubicarComponentes() {
        int w = getWidth() > 0 ? getWidth() : 486;
        int h = getHeight() > 0 ? getHeight() : 763;

        // Resumen de partida
        panelResumen.setBounds((int) (w * 0.115), (int) (h * 0.318), (int) (w * 0.770), (int) (h * 0.130));

        // Tabla Top 3
        scrollTabla.setBounds((int) (w * 0.115), (int) (h * 0.568), (int) (w * 0.770), (int) (h * 0.165));

        // Botones inferiores: Volver a jugar y Salir
        btnReiniciar.setBounds((int) (w * 0.156), (int) (h * 0.772), (int) (w * 0.688), (int) (h * 0.072));
        btnSalir.setBounds((int) (w * 0.156), (int) (h * 0.876), (int) (w * 0.688), (int) (h * 0.072));
    }

    /**
     * Crea una etiqueta centrada con fuente monoespaciada, negrita y color especificado.
     *
     * @param texto Texto a mostrar en la etiqueta.
     * @param color Color del texto.
     * @return La etiqueta JLabel configurada.
     */
    private JLabel crearEtiqueta(String texto, Color color) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setFont(new Font("Monospaced", Font.BOLD, 12));
        lbl.setForeground(color);
        return lbl;
    }

    /**
     * Crea un botón con estilo guía: transparente, con texto opcional (solo en modo guía),
     * alineado a la derecha/arriba, y con borde coloreado si está en modo guía.
     *
     * @param etiquetaGuia Texto que se muestra solo si MODO_GUIA es true.
     * @param colorBorde Color del borde y del texto en modo guía.
     * @return El botón configurado.
     */
    private JButton crearBotonGuia(String etiquetaGuia, Color colorBorde) {
        JButton boton = new JButton(MODO_GUIA ? etiquetaGuia : "");
        boton.setFont(new Font("Monospaced", Font.BOLD, 12));
        boton.setForeground(colorBorde);
        boton.setHorizontalAlignment(SwingConstants.RIGHT);
        boton.setVerticalAlignment(SwingConstants.TOP);

        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
        boton.setBorderPainted(MODO_GUIA);
        if (MODO_GUIA) {
            boton.setBorder(new LineBorder(colorBorde, 2));
        }
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    /**
     * Carga la imagen de fondo de la pantalla de Game Over desde los recursos.
     * Intenta primero con la extensión .jpg y luego con .png.
     */
    private void cargarImagen() {
        try {
            URL url = getClass().getResource("/fondogameover.jpg");
            if (url == null) {
                url = getClass().getResource("/fondogameover.png");
            }
            if (url != null) {
                imagenFondo = ImageIO.read(url);
            } else {
                System.err.println("No se encontró /fondogameover.jpg");
            }
        } catch (IOException e) {
            System.err.println("Error al cargar fondogameover: " + e.getMessage());
        }
    }

    /**
     * Dibuja la imagen de fondo de Game Over sobre el contexto gráfico.
     *
     * @param g Contexto gráfico en el que se dibuja.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagenFondo != null) {
            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
        }
    }

    /**
     * Muestra los resultados de la partida finalizada y actualiza la tabla
     * con las tres mejores puntuaciones del ranking.
     *
     * @param nombreJugador    Nombre del jugador.
     * @param puntajeFinal     Puntaje obtenido en la partida.
     * @param tiempoSobrevivido Tiempo en segundos que duró la partida.
     */
    public void mostrarResultados(String nombreJugador, int puntajeFinal, int tiempoSobrevivido) {
        lblPiloto.setText("PILOTO: " + nombreJugador);
        lblPuntaje.setText("PUNTAJE FINAL: " + puntajeFinal);
        lblTiempo.setText("TIEMPO JUGADO: " + tiempoSobrevivido + "s");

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