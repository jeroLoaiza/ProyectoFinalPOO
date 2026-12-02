package proyectofinal.mvc.modelo;

/**
 * Representa una entidad enemiga abstracta dentro del juego espacial.
 * Define las caracteristicas comunes de los enemigos, tales como sus puntos de vida
 * y la cantidad de impacto o dano que provocan al colisionar.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 2.0
 */
public abstract class Enemigo extends EntidadEspacial {

    /**
     * Puntos de vida actuales del enemigo.
     */
    private int vida;

    /**
     * Danio o impacto que ocasiona el enemigo al impactar con otra entidad.
     */
    private int impacto;

    /**
     * Constructor para inicializar los atributos principales de un enemigo.
     *
     * @param x Coordenada inicial en el eje X.
     * @param y Coordenada inicial en el eje Y.
     * @param ancho Ancho de la entidad enemiga en pixeles.
     * @param alto Alto de la entidad enemiga en pixeles.
     * @param velocidad Velocidad de desplazamiento de la entidad.
     * @param vida Puntos de vida iniciales del enemigo.
     * @param impacto Cantidad de impacto o dano que causa el enemigo.
     */
    public Enemigo(int x, int y, int ancho, int alto, int velocidad, int vida, int impacto) {
        super(x, y, ancho, alto, velocidad);
        this.vida = vida;
        this.impacto = impacto;
    }

    /**
     * Obtiene el valor de impacto o dano del enemigo.
     *
     * @return El impacto que causa el enemigo.
     */
    public int getImpacto() {
        return impacto;
    }

    /**
     * Establece el valor de impacto o dano del enemigo.
     *
     * @param impacto Nuevo valor de impacto del enemigo.
     */
    public void setImpacto(int impacto) {
        this.impacto = impacto;
    }

    /**
     * Obtiene los puntos de vida actuales del enemigo.
     *
     * @return Puntos de vida del enemigo.
     */
    public int getVida() {
        return vida;
    }

    /**
     * Establece los puntos de vida del enemigo.
     *
     * @param vida Nuevos puntos de vida para el enemigo.
     */
    public void setVida(int vida) {
        this.vida = vida;
    }
}
