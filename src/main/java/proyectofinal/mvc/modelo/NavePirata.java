package proyectofinal.mvc.modelo;

/**
 * Representa una nave enemiga pirata en el juego espacial.
 * Se desplaza tanto hacia abajo como en zigzag horizontal, rebotando en los bordes
 * de la pantalla.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 1.0
 */
public class NavePirata extends Enemigo {

    /**
     * Sentido de movimiento horizontal de la nave (-1 hacia la izquierda, 1 hacia la derecha).
     */
    private int direccionX;

    /**
     * Ancho del area jugable o pantalla, utilizado como limite para los rebotes.
     */
    private int anchoPantalla;

    /**
     * Constructor para inicializar una nave pirata enemiga.
     *
     * @param x Coordenada inicial en el eje X.
     * @param y Coordenada inicial en el eje Y.
     * @param ancho Ancho de la nave pirata en pixeles.
     * @param alto Alto de la nave pirata en pixeles.
     * @param velocidad Velocidad de desplazamiento de la nave.
     * @param vida Puntos de vida o resistencia de la nave.
     * @param impacto Danio infligido en caso de colision.
     * @param direccionX Direccion horizontal inicial (-1 para izquierda, 1 para derecha).
     * @param anchoPantalla Ancho de la ventana o pantalla de juego.
     */
    public NavePirata(int x, int y, int ancho, int alto, int velocidad, int vida, int impacto, int direccionX, int anchoPantalla) {
        super(x, y, ancho, alto, velocidad, vida, impacto);
        this.direccionX = direccionX;
        this.anchoPantalla = anchoPantalla;
    }

    /**
     * Actualiza la posicion de la nave pirata desplazandola hacia abajo y lateralmente.
     * Si colisiona con el borde izquierdo o derecho de la pantalla, invierte su direccion horizontal.
     */
    @Override
    public void mover() {
        y += velocidad;
        x += direccionX * velocidad;

        if (x <= 0) {
            x = 0;
            direccionX *= -1;
        } else if (x >= anchoPantalla - getAncho()) {
            x = anchoPantalla - getAncho();
            direccionX *= -1;
        }
    }
}
