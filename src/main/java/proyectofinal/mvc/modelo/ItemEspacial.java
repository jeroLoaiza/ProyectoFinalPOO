package proyectofinal.mvc.modelo;

/**
 * Representa un objeto o bonificador espacial coleccionable por el jugador.
 * Los items caen verticalmente por la pantalla y pueden otorgar vida, puntos
 * o mejoras segun su tipo y valor.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 1.0
 */
public class ItemEspacial extends EntidadEspacial {

    /**
     * Identificador para items de tipo recuperacion de vida.
     */
    public static final String TIPO_VIDA = "vida";

    /**
     * Identificador para items de tipo bonificacion de puntos.
     */
    public static final String TIPO_PUNTOS = "puntos";

    /**
     * Identificador para items de tipo mejora de poder o disparo.
     */
    public static final String TIPO_PODER = "poder";

    /**
     * Tipo de item espacial (vida, puntos, poder).
     */
    private String tipo;

    /**
     * Valor numerico asociado a la bonificacion otorgada por el item.
     */
    private int valor;

    /**
     * Constructor para inicializar un nuevo item espacial.
     *
     * @param x Coordenada inicial en el eje X.
     * @param y Coordenada inicial en el eje Y.
     * @param ancho Ancho del item en pixeles.
     * @param alto Alto del item en pixeles.
     * @param velocidad Velocidad de caida del item.
     * @param tipo Tipo de item espacial (por ejemplo, {@link #TIPO_VIDA}, {@link #TIPO_PUNTOS}, {@link #TIPO_PODER}).
     * @param valor Cantidad numerica que aporta el item al ser recolectado.
     */
    public ItemEspacial(int x, int y, int ancho, int alto, int velocidad, String tipo, int valor) {
        super(x, y, ancho, alto, velocidad);
        this.tipo = tipo;
        this.valor = valor;
    }

    /**
     * Actualiza la posicion del item desplazandolo verticalmente hacia abajo
     * en funcion de su velocidad.
     */
    @Override
    public void mover() {
        y += velocidad;
    }

    /**
     * Obtiene el valor o magnitud del beneficio que otorga el item.
     *
     * @return Valor numerico del item.
     */
    public int getValor() {
        return valor;
    }

    /**
     * Obtiene el tipo de item espacial.
     *
     * @return Cadena que representa el tipo del item.
     */
    public String getTipo() {
        return tipo;
    }
}
