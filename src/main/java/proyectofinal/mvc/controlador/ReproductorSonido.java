package proyectofinal.mvc.controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.net.URL;

/**
 * Gestiona la reproduccion de efectos de sonido y musica de fondo dentro del juego.
 * Permite cargar archivos de audio, reproducirlos de forma puntual o en bucle continuo,
 * y detenerlos de manera segura.
 *
 * @author Esteban Murillo
 * @version 1.0
 */
public class ReproductorSonido {

    /**
     * Clip de audio utilizado para cargar y reproducir el sonido actual.
     */
    private Clip clip;

    /**
     * Carga y reproduce un archivo de audio ubicado en el classpath.
     * Detiene previamente cualquier sonido que se encuentre en reproduccion.
     *
     * @param rutaSonido Ruta relativa al recurso de audio en el classpath (ejemplo: "/sonido/juego.wav").
     * @param bucle {@code true} si el sonido debe repetirse de manera indefinida, {@code false} para una sola reproduccion.
     */
    public void reproducir(String rutaSonido, boolean bucle) {
        detenerTodo();
        try {
            URL url = getClass().getResource(rutaSonido);
            if (url == null) {
                System.err.println("No se pudo encontrar el archivo de sonido: " + rutaSonido);
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            if (bucle) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                clip.start();
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error al reproducir el sonido: " + e.getMessage());
        }
    }

    /**
     * Detiene la ejecucion del clip de audio actual y libera los recursos asociados.
     */
    public void detenerTodo() {
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            if (clip.isOpen()) {
                clip.close();
            }
        }
    }
}
