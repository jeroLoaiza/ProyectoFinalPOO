package proyectofinal.mvc.modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gestiona el almacenamiento y lectura del historial de puntuaciones de los jugadores.
 * Permite persistir los registros de partidas en un archivo de texto plano y obtener
 * la clasificacion de los mejores puntajes (Top 3).
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 2.0
 */
public class GestorRanking {

    /**
     * Nombre y ruta del archivo de texto plano donde se almacena el historial de jugadores.
     */
    private static final String RUTA_ARRCHIVO = "historial_jugadores.txt";

    /**
     * Guarda un nuevo registro de jugador al final del archivo de historial.
     *
     * @param registro Objeto {@link RegistroJugador} con la informacion de la partida a guardar.
     */
    public void guardarRegistro(RegistroJugador registro) {
        try (PrintWriter out = new PrintWriter(new FileWriter(RUTA_ARRCHIVO, true))) {
            out.println(registro.toString());
        } catch (IOException e) {
            System.err.println("Error al guardar el puntaje: " + e.getMessage());
        }
    }

    /**
     * Lee y procesa todas las lineas del archivo de historial, convirtiendolas en una lista de registros.
     * Si el archivo no existe, retorna una lista vacia.
     *
     * @return Lista de objetos {@link RegistroJugador} leidos desde el archivo.
     */
    public List<RegistroJugador> leerHistorial() {
        List<RegistroJugador> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARRCHIVO);

        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split(",");

                if (partes.length == 3) {
                    String nombre = partes[0];
                    int puntaje = Integer.parseInt(partes[1]);
                    int tiempo = Integer.parseInt(partes[2]);

                    lista.add(new RegistroJugador(nombre, puntaje, tiempo));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al leer " + e.getMessage());
        }
        return lista;
    }

    /**
     * Obtiene los tres mejores registros de partidas ordenados de mayor a menor puntaje.
     *
     * @return Lista con los hasta 3 mejores {@link RegistroJugador}.
     */
    public List<RegistroJugador> obtenerTop3() {
        List<RegistroJugador> todos = leerHistorial();
        Collections.sort(todos);
        List<RegistroJugador> top3 = new ArrayList<>();

        for (int i = 0; i < Math.min(3, todos.size()); i++) {
            top3.add(todos.get(i));
        }
        return top3;
    }

    /**
     * Obtiene todos los registros de partidas ordenados de mayor a menor puntaje.
     *
     * @return Lista completa de {@link RegistroJugador} ordenada.
     */
    public List<RegistroJugador> obtenerTodos() {
        List<RegistroJugador> registros = leerHistorial();
        Collections.sort(registros);
        return registros;
    }
}
