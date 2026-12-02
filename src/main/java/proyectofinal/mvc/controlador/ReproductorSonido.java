package proyectofinal.mvc.controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import java.io.File;
import java.net.URL;

/**
 * Reproduce la música de fondo y los efectos de sonido del juego.
 * <p>
 * Cada sonido se carga y se reproduce en un hilo aparte ({@link Thread}) para que
 * el juego no se detenga mientras se lee el archivo de audio. La música se repite
 * en bucle y los efectos suenan una sola vez.
 * </p>
 *
 * @version 3.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */
public class ReproductorSonido {

    /**
     * Clip de audio de la música de fondo que se repite en bucle.
     */
    private Clip clipMusica;

    /**
     * Crea un reproductor de sonido sin ninguna música cargada.
     */
    public ReproductorSonido() {
        // No necesita inicializar nada: la música se carga al llamar a reproducir().
    }

    /**
     * Reproduce un sonido como música en bucle o como efecto de una sola vez.
     *
     * @param rutaSonido ruta del archivo de audio dentro de los recursos (por ejemplo, "/juego.wav").
     * @param bucle {@code true} para reproducirlo como música en bucle;
     *              {@code false} para reproducirlo una sola vez como efecto.
     */
    public void reproducir(String rutaSonido, boolean bucle) {
        if (bucle) {
            reproducirMusica(rutaSonido);
        } else {
            reproducirEfecto(rutaSonido);
        }
    }

    /**
     * Detiene la música que esté sonando y reproduce en bucle la indicada.
     * La carga y reproducción se hacen en un hilo aparte llamado "hiloMusica".
     *
     * @param rutaSonido ruta del archivo de música dentro de los recursos.
     */
    private void reproducirMusica(final String rutaSonido) {
        Runnable tareaMusica = new Runnable() {
            @Override
            public void run() {
                synchronized (ReproductorSonido.this) {
                    detenerMusica();
                    try (AudioInputStream audio = cargarAudio(rutaSonido)) {
                        if (audio == null) {
                            return;
                        }
                        clipMusica = AudioSystem.getClip();
                        clipMusica.open(audio);
                        clipMusica.loop(Clip.LOOP_CONTINUOUSLY);
                        clipMusica.start();
                    } catch (Exception e) {
                        System.err.println("Error al reproducir música: " + e.getMessage());
                    }
                }
            }
        };
        Thread hiloMusica = new Thread(tareaMusica, "hiloMusica");
        hiloMusica.setDaemon(true);
        hiloMusica.start();
    }

    /**
     * Reproduce un efecto de sonido una sola vez en un hilo aparte.
     * El clip se cierra solo cuando termina de sonar.
     *
     * @param rutaSonido ruta del archivo del efecto dentro de los recursos.
     */
    private void reproducirEfecto(final String rutaSonido) {
        Runnable tareaEfecto = new Runnable() {
            @Override
            public void run() {
                try (AudioInputStream audio = cargarAudio(rutaSonido)) {
                    if (audio == null) {
                        return;
                    }
                    final Clip clip = AudioSystem.getClip();
                    clip.open(audio);
                    clip.addLineListener(new LineListener() {
                        @Override
                        public void update(LineEvent event) {
                            if (event.getType() == LineEvent.Type.STOP) {
                                clip.close();
                            }
                        }
                    });
                    clip.start();
                } catch (Exception e) {
                    System.err.println("Error al reproducir efecto: " + e.getMessage());
                }
            }
        };
        Thread hiloEfecto = new Thread(tareaEfecto, "Hilo-Efecto-Sonido");
        hiloEfecto.setDaemon(true);
        hiloEfecto.start();
    }

    /**
     * Abre un archivo de audio. Primero lo busca dentro de los recursos del proyecto
     * y, si no lo encuentra, lo busca como archivo en el disco.
     *
     * @param rutaSonido ruta del archivo de audio.
     * @return el flujo de audio listo para reproducir, o {@code null} si la ruta
     *         está vacía o el archivo no existe.
     * @throws Exception si el archivo existe pero no se puede leer o su formato
     *                   de audio no es compatible.
     */
    private AudioInputStream cargarAudio(String rutaSonido) throws Exception {
        if (rutaSonido == null || rutaSonido.trim().isEmpty()) {
            return null;
        }
        URL recurso = getClass().getResource(rutaSonido);
        if (recurso == null && !rutaSonido.startsWith("/")) {
            recurso = getClass().getResource("/" + rutaSonido);
        }
        if (recurso != null) {
            return AudioSystem.getAudioInputStream(recurso);
        }
        File archivo = new File(rutaSonido);
        if (archivo.exists()) {
            return AudioSystem.getAudioInputStream(archivo);
        }
        System.err.println("No se encontró el archivo de sonido: " + rutaSonido);
        return null;
    }

    /**
     * Indica si la música de fondo está sonando en este momento.
     *
     * @return {@code true} si hay música sonando; {@code false} si no.
     */
    public boolean estaSonandoMusica() {
        return clipMusica != null && clipMusica.isRunning();
    }

    /**
     * Detiene la música de fondo y libera el clip, si había uno abierto.
     */
    public void detenerMusica() {
        if (clipMusica != null) {
            if (clipMusica.isRunning()) {
                clipMusica.stop();
            }
            if (clipMusica.isOpen()) {
                clipMusica.close();
            }
        }
    }

    /**
     * Detiene todo el audio del reproductor. Por ahora solo detiene la música,
     * porque los efectos se cierran solos al terminar.
     */
    public void detenerTodo() {
        detenerMusica();
    }
}