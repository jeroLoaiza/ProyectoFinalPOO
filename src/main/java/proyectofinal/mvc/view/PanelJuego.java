package proyectofinal.mvc.view;
import proyectofinal.mvc.model.NaveJugador;
import java.awt.Color;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.io.IOException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.JPanel;

public class PanelJuego extends JPanel {
    private NaveJugador jugador;
    private Image spriteNaveJugador1;
    private Image spriteNaveJugadorPoder;
    public PanelJuego(NaveJugador jugador){
        this.jugador = jugador;
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        cargarImagenes();
    }

    private void cargarImagenes(){
        try{
            spriteNaveJugador1 = ImageIO.read(getClass().getResource("/recursos/NaveJugador1.png"));
            spriteNaveJugador1 = ImageIO.read(getClass().getResource("/recursos/NaveJugadorPoder.png"));
        }catch (IOException | IllegalArgumentException e){
            System.err.println("Error al cargar la imagene de la nave");
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        if(jugador != null) {
            dibujarJugador(g2d);
        }
    }

     private void dibujarJugador(Graphics2D g){
        int x = jugador.getX();
        int y = jugador.getY();
        int ancho = jugador.getBounds().width;
        int alto = jugador.getBounds().height;
        if(jugador.tieneSuperpoder() && spriteNaveJugadorPoder != null){
            int margenAura = 12;
            g.drawImage(spriteNaveJugadorPoder, x - margenAura / 2,y - margenAura / 2, ancho + margenAura, alto + margenAura, this );
        }else if(spriteNaveJugador1 != null){
            g.drawImage(spriteNaveJugador1, x, y, ancho, alto, this);
        }
     }
}
