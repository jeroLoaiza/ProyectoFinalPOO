/**
 * Representa la nave del jugador en el juego.
 * Gestiona su posición, vidas, puntaje y estado de superpoder.
 *
 * @version 1.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */
package proyectofinal.mvc.modelo;

public class NaveJugador extends EntidadEspacial {
    private String nombre;
    private int vidas;
    private int puntaje;
    private boolean superpoder;

    /**
     * Constructor para inicializar la nave del jugador.
     *
     * @param x la coordenada x inicial
     * @param y la coordenada y inicial
     * @param ancho el ancho de la nave
     * @param alto la altura de la nave
     * @param velocidad la velocidad de movimiento
     * @param nombre el nombre del jugador
     */
    public NaveJugador(int x, int y, int ancho, int alto, int velocidad, String nombre) {
        super(x, y, ancho, alto, velocidad);
        this.nombre = nombre;
        this.vidas = 3;
        this.puntaje = 0;
        this.superpoder = false;
    }

    /**
     * Mueve la nave del jugador (implementación vacía en esta clase).
     */
    @Override
    public void mover(){
    }

    /**
     * Mueve la nave hacia la izquierda.
     */
    public void moverIzq(){
        this.x -= this.velocidad;
    }

    /**
     * Mueve la nave hacia la derecha.
     */
    public void moverDer(){
        this.x += this.velocidad;
    }

    /**
     * Activa el superpoder de la nave.
     */
    public void activarPoder(){
        this.superpoder = true;
    }

    /**
     * Recupera una vida del jugador.
     */
    public void recuperarVida(){
        this.vidas++;
    }

    /**
     * Obtiene la cantidad de vidas del jugador.
     *
     * @return el número de vidas
     */
    public int getVidas() {
        return vidas;
    }

    /**
     * Establece la cantidad de vidas del jugador.
     *
     * @param vidas el nuevo número de vidas
     */
    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    /**
     * Hace que el jugador pierda vidas.
     *
     * @param cantidad la cantidad de vidas a perder
     */
    public void perderVida(int cantidad) {
        this.vidas = Math.max(0, this.vidas - cantidad);
    }

    /**
     * Obtiene el puntaje actual del jugador.
     *
     * @return el puntaje
     */
    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Verifica si el jugador tiene el superpoder activado.
     *
     * @return true si tiene superpoder, false otherwise
     */
    public boolean tieneSuperpoder() {
        return superpoder;
    }

    /**
     * Desactiva el superpoder del jugador.
     */
    public void desactivarPoder(){
        this.superpoder = false;
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return el nombre del jugador
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Suma puntos al puntaje del jugador.
     *
     * @param puntos la cantidad de puntos a sumar
     */
    public void sumarPuntaje(int puntos){
        this.puntaje += puntos;    }
}
