package proyectofinal.mvc.controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.net.URL;

/**
 * Clase responsable de reproducir sonidos y música del juego.
 * Gestiona la reproducción de efectos de sonido y música de fondo.
 *
 * @version 2.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */
public class ReproductorSonido {

    /**
     * Clip de audio utilizado para la música de fondo en bucle.
     */
    private Clip clipMusica;

    /**
     * Reproduce un sonido indicando si debe reproducirse en bucle (música)
     * o una única vez (efecto de sonido).
     *
     * @param rutaSonido Ruta del recurso de audio dentro del classpath (por ejemplo, "/juego.wav").
     * @param bucle {@code true} para reproducir en bucle continuo (música); {@code false} para un efecto puntual.
     */
    public void reproducir(String rutaSonido, boolean bucle) {
        if (bucle) {
            reproducirMusica(rutaSonido);
        } else {
            reproducirEfecto(rutaSonido);
        }
    }

    /**
     * Detiene cualquier música en reproducción y reproduce el archivo indicado
     * de forma indefinida en bucle continuo.
     *
     * @param rutaSonido Ruta del recurso de música dentro del classpath.
     */
    private void reproducirMusica(String rutaSonido) {
        detenerMusica();
        try {
            URL url = getClass().getResource(rutaSonido);
            if (url == null) {
                System.err.println("No se pudo encontrar la música: " + rutaSonido);
                return;
            }
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            clipMusica = AudioSystem.getClip();
            clipMusica.open(audioStream);
            clipMusica.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error al reproducir música: " + e.getMessage());
        }
    }

    /**
     * Reproduce un efecto de sonido una sola vez. El clip se cierra automáticamente
     * cuando termina la reproducción.
     *
     * @param rutaSonido Ruta del recurso de efecto de sonido dentro del classpath.
     */
    private void reproducirEfecto(String rutaSonido) {
        try {
            URL url = getClass().getResource(rutaSonido);
            if (url == null) {
                System.err.println("No se pudo encontrar el efecto: " + rutaSonido);
                return;
            }
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            Clip clipEfecto = AudioSystem.getClip();
            clipEfecto.open(audioStream);
            clipEfecto.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clipEfecto.close();
                }
            });
            clipEfecto.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error al reproducir efecto: " + e.getMessage());
        }
    }

    /**
     * Indica si la música de fondo se está reproduciendo actualmente.
     *
     * @return {@code true} si hay un clip de música activo en reproducción; {@code false} en caso contrario.
     */
    public boolean estaSonandoMusica() {
        return clipMusica != null && clipMusica.isRunning();
    }

    /**
     * Detiene y cierra el clip de música de fondo si se está reproduciendo.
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
     * Detiene todas las reproducciones de audio activas (actualmente solo la música de fondo).
     */
    public void detenerTodo() {
        detenerMusica();
    }
}