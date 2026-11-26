package proyectofinal.mvc.controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.net.URL;

public class ReproductorSonido {
    private Clip clip;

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
