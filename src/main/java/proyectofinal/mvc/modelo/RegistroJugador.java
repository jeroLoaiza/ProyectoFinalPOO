package proyectofinal.mvc.modelo;

/**
 * Representa el registro de la partida de un jugador en el juego.
 * Almacena el nombre del jugador, el puntaje obtenido y el tiempo total sobrevivido en segundos.
 * Implementa {@link Comparable} para permitir el ordenamiento descendente segun el puntaje.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 2.0
 */
public class RegistroJugador implements Comparable<RegistroJugador> {

    /**
     * Nombre o apodo del jugador.
     */
    private String nombre;

    /**
     * Puntaje total acumulado durante la partida.
     */
    private int puntaje;

    /**
     * Tiempo total en segundos que duro la partida del jugador.
     */
    private int tiempoSegundos;

    /**
     * Constructor para inicializar un registro completo de partida de un jugador.
     *
     * @param nombre         Nombre del jugador.
     * @param puntaje        Puntaje total alcanzado.
     * @param tiempoSegundos Duracion de la partida en segundos.
     */
    public RegistroJugador(String nombre, int puntaje, int tiempoSegundos) {
        this.nombre = nombre;
        this.puntaje = puntaje;
        this.tiempoSegundos = tiempoSegundos;
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return El nombre del jugador.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el puntaje total obtenido por el jugador.
     *
     * @return El puntaje de la partida.
     */
    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Obtiene el tiempo transcurrido de juego en segundos.
     *
     * @return Tiempo en segundos.
     */
    public int getTiempoSegundos() {
        return tiempoSegundos;
    }

    /**
     * Establece o actualiza el nombre del jugador.
     *
     * @param nombre Nuevo nombre para el jugador.
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del piloto no puede estar vacio.");
        }
        if (!nombre.trim().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) {
            throw new IllegalArgumentException("El nombre solo puede contener letras y espacios.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Establece o actualiza el puntaje de la partida.
     *
     * @param puntaje Nuevo puntaje alcanzado.
     */
    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    /**
     * Establece o actualiza el tiempo total en segundos.
     *
     * @param tiempoSegundos Tiempo de duracion en segundos.
     */
    public void setTiempoSegundos(int tiempoSegundos) {
        this.tiempoSegundos = tiempoSegundos;
    }

    /**
     * Compara este registro con otro para ordenar de forma descendente por puntaje.
     *
     * @param otro Registro con el que se va a comparar.
     * @return Un valor negativo si este registro tiene mayor puntaje que el otro,
     * cero si tienen igual puntaje, o un valor positivo si tiene menor puntaje.
     */
    @Override
    public int compareTo(RegistroJugador otro) {
        if (this.puntaje > otro.getPuntaje()) {
            return -1;
        } else if (this.puntaje == otro.getPuntaje()) {
            return 0;
        } else {
            return 1;
        }
    }

    /**
     * Retorna una representacion en texto formateada con valores separados por coma (CSV).
     *
     * @return Cadena con el formato {@code nombre,puntaje,tiempoSegundos}.
     */
    @Override
    public String toString() {
        return this.nombre + "," + this.puntaje + "," + this.tiempoSegundos;
    }
}