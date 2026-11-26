package proyectofinal.mvc.modelo;

/**
 * Clase que representa el registro del jugador en la parrtida.
 * Implementa Comparablepara permitir el ordenamiento del top 3.
 * El puntaje va de mayor a menor, o sea el primero va a hacer el de mayor puntaje.
 *
 * @author Jeronimo Loaiza+
 * @version 1.0
 */

public class RegistroJugador implements Comparable<RegistroJugador> {

    private String nombre;
    private int puntaje;
    private int tiempoSegundos;

    public RegistroJugador(String nombre, int puntaje, int tiempoSegundos) {
        this.nombre = nombre;
        this.puntaje = puntaje;
        this.tiempoSegundos = tiempoSegundos;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getTiempoSegundos() {
        return tiempoSegundos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public void setTiempoSegundos(int tiempoSegundos) {
        this.tiempoSegundos = tiempoSegundos;
    }

    public int compareTo(RegistroJugador otro) {
        if (this.puntaje > otro.getPuntaje()) {
            return -1;
        } else if (this.puntaje == otro.getPuntaje()) {
            return 0;
        } else {
            return 1;
        }
    }

    @Override
    public String toString() {
        return this.nombre + "," + this.puntaje + "," + this.tiempoSegundos;
    }
}