package proyectofinal.mvc.modelo;
import java.awt.Rectangle;

/**
 * Clase base para entidades espaciales en el juego.
 * Define propiedades comunes como posición, dimensiones y velocidad.
 *
 * @version 2.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */

public abstract class EntidadEspacial {
    /** Posición horizontal de la entidad en pantalla, en píxeles. */
    protected int x;
    /** Posición vertical de la entidad en pantalla, en píxeles. */
    protected int y;
    /** Ancho de la entidad, en píxeles. */
    protected int ancho;
    /** Alto de la entidad, en píxeles. */
    protected int alto;
    /** Cantidad de píxeles que avanza la entidad en cada actualización. */
    protected int velocidad;

    /**
     * Constructor para inicializar las propiedades de la entidad espacial.
     *
     * @param x la coordenada x en el espacio
     * @param y la coordenada y en el espacio
     * @param ancho el ancho de la entidad
     * @param alto la altura de la entidad
     * @param velocidad la velocidad de movimiento
     */
    public EntidadEspacial(int x, int y, int ancho, int alto, int velocidad) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
    }
    /**
     * Mueve la entidad espacial. Debe ser implementado por las subclases.
     */
    public abstract void mover();

    /**
     * Obtiene los límites (bounding box) de la entidad espacial.
     *
     * @return un rectángulo con la posición y dimensiones de la entidad
     */
    public Rectangle getBounds(){
        return new Rectangle(x,y,ancho,alto);
    }

    /**
     * Obtiene la coordenada x de la entidad.
     *
     * @return la coordenada x
     */
    public int getX() {
        return x;
    }

    /**
     * Obtiene la coordenada y de la entidad.
     *
     * @return la coordenada y
     */
    public int getY() {
        return y;
    }

    /**
     * Obtiene el ancho de la entidad.
     *
     * @return el ancho
     */
    public int getAncho() {
        return ancho;
    }

    /**
     * Establece la coordenada x de la entidad.
     *
     * @param x la nueva coordenada x
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Establece la coordenada y de la entidad.
     *
     * @param y la nueva coordenada y
     */
    public void setY(int y) {
        this.y = y;
    }
}
