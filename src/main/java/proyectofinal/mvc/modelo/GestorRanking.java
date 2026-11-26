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

public class GestorRanking {
    private static final String RUTA_ARRCHIVO = "historial_jugadores.txt";

    public void guardarRegistro(RegistroJugador registro) {
        try (PrintWriter out = new PrintWriter(new FileWriter(RUTA_ARRCHIVO, true))) {
            out.println(registro.toString());
        } catch (IOException e) {
            System.err.println("Error al guardar el puntaje: " + e.getMessage());
        }
    }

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

    public List<RegistroJugador> obtenerTop3() {
        List<RegistroJugador> todos = leerHistorial();
        Collections.sort(todos);
        List<RegistroJugador> top3 = new ArrayList<>();

        for (int i = 0; i < Math.min(3, todos.size()); i++) {
            top3.add(todos.get(i));
        }
        return top3;
    }
}
