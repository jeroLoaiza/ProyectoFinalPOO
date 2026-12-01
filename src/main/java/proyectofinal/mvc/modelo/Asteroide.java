package proyectofinal.mvc.modelo;

/**
 * Representa un asteroide dentro del juego espacial.
 * Los asteroides son enemigos que descienden en linea recta vertical a lo largo de la pantalla.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 1.0
 */
public class Asteroide extends Enemigo {

    /**
     * Constructor para inicializar las caracteristicas de un asteroide.
     *
     * @param x Coordenada inicial en el eje X.
     * @param y Coordenada inicial en el eje Y.
     * @param ancho Ancho del asteroide en pixeles.
     * @param alto Alto del asteroide en pixeles.
     * @param velocidad Velocidad de descenso del asteroide.
     * @param vida Puntos de vida o resistencia del asteroide.
     * @param impacto Cantidad de dano que inflige al colisionar.
     */
    public Asteroide(int x, int y, int ancho, int alto, int velocidad, int vida, int impacto) {
        super(x, y, ancho, alto, velocidad, vida, impacto);
    }

    /**
     * Actualiza la posicion del asteroide desplazandolo verticalmente hacia abajo
     * en funcion de su velocidad.
     */
    @Override
    public void mover() {
        y += velocidad;
    }
}
