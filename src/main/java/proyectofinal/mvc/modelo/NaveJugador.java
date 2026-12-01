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
     * El movimiento se delega a métodos específicos ({@link #moverIzq()}, {@link #moverDer()})
     * y al controlador para mayor control.
     */
    @Override
    public void mover() {
    }

    /**
     * Mueve la nave hacia la izquierda restando la velocidad a la coordenada X.
     */
    public void moverIzq() {
        this.x -= this.velocidad;
    }

    /**
     * Mueve la nave hacia la derecha sumando la velocidad a la coordenada X.
     */
    public void moverDer() {
        this.x += this.velocidad;
    }

    /**
     * Activa el superpoder de la nave, otorgando invulnerabilidad temporal.
     */
    public void activarPoder() {
        this.superpoder = true;
    }

    /**
     * Recupera una vida del jugador, incrementando el contador en uno.
     */
    public void recuperarVida() {
        this.vidas++;
    }

    /**
     * Obtiene la cantidad de vidas restantes del jugador.
     *
     * @return el número de vidas actuales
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
     * Reduce las vidas del jugador en la cantidad especificada, sin permitir valores negativos.
     *
     * @param cantidad la cantidad de vidas a perder
     */
    public void perderVida(int cantidad) {
        this.vidas = Math.max(0, this.vidas - cantidad);
    }

    /**
     * Obtiene el puntaje actual acumulado por el jugador.
     *
     * @return el puntaje total
     */
    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Verifica si el jugador tiene el superpoder activado.
     *
     * @return {@code true} si tiene superpoder activo, {@code false} en caso contrario
     */
    public boolean tieneSuperpoder() {
        return superpoder;
    }

    /**
     * Desactiva el superpoder del jugador, retirando la invulnerabilidad.
     */
    public void desactivarPoder() {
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
     * Suma puntos al puntaje total del jugador.
     *
     * @param puntos la cantidad de puntos a sumar
     */
    public void sumarPuntaje(int puntos) {
        this.puntaje += puntos;
    }
}
