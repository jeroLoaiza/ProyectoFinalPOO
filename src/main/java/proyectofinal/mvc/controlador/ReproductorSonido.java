package proyectofinal.mvc.controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.net.URL;

public class ReproductorSonido {

    private Clip clipMusica;

    public void reproducir(String rutaSonido, boolean bucle) {
        if (bucle) {
            reproducirMusica(rutaSonido);
        } else {
            reproducirEfecto(rutaSonido);
        }
    }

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

    public boolean estaSonandoMusica() {
        return clipMusica != null && clipMusica.isRunning();
    }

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

    public void detenerTodo() {
        detenerMusica();
    }
}