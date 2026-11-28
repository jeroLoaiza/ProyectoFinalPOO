package proyectofinal.mvc.vista;
import proyectofinal.mvc.modelo.Asteroide;
import proyectofinal.mvc.modelo.EntidadEspacial;
import proyectofinal.mvc.modelo.ItemEspacial;
import proyectofinal.mvc.modelo.NaveJugador;
import proyectofinal.mvc.modelo.NavePirata;

import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.io.IOException;
import java.util.List;
import javax.swing.JPanel;

public class PanelJuego extends JPanel {
    private NaveJugador jugador;
    private List<EntidadEspacial> entidades;
    private int tiempoSegundos;

    private Image spriteNaveJugador1;
    private Image spriteNaveJugadorPoder;
    private Image[] spritesAsteroide = new Image[3];
    private Image spriteNavePirata;
    private Image spritePunto;
    private Image spriteVida;
    private Image spritePoder;

    public PanelJuego(NaveJugador jugador){
        this.jugador = jugador;
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        cargarImagenes();
    }

    public void setEntidades(List<EntidadEspacial> entidades) {
        this.entidades = entidades;
    }

    public void setTiempoSegundos(int tiempoSegundos) {
        this.tiempoSegundos = tiempoSegundos;
    }

    private void cargarImagenes(){
        try{
            spriteNaveJugador1 = ImageIO.read(getClass().getResource("/imagenes/nave.png"));
            spriteNaveJugadorPoder = ImageIO.read(getClass().getResource("/imagenes/navepoder.png"));

            spritesAsteroide[0] = ImageIO.read(getClass().getResource("/imagenes/asteroide1.png"));
            spritesAsteroide[1] = ImageIO.read(getClass().getResource("/imagenes/asteroide2.png"));
            spritesAsteroide[2] = ImageIO.read(getClass().getResource("/imagenes/asteroide3.png"));

            spriteNavePirata = ImageIO.read(getClass().getResource("/imagenes/navepirata.png"));
            spritePunto = ImageIO.read(getClass().getResource("/imagenes/punto.png"));
            spriteVida = ImageIO.read(getClass().getResource("/imagenes/vida.png"));
            spritePoder = ImageIO.read(getClass().getResource("/imagenes/poder.png"));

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
        if(entidades != null) {
            dibujarEntidades(g2d);
        }
        dibujarHUD(g2d);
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

    private void dibujarEntidades(Graphics2D g){
        for(EntidadEspacial entidad : entidades){
            if(entidad == null || entidad.getBounds() == null) {
                continue;
            }
            int x = entidad.getX();
            int y = entidad.getY();
            int ancho = entidad.getBounds().width;
            int alto = entidad.getBounds().height;

            if(entidad instanceof Asteroide){
              Image sprite = obtenerSpriteAsteroide((Asteroide) entidad);
              if(sprite != null){
                  g.drawImage(sprite, x, y, ancho, alto, this);
                }
              }else if (entidad instanceof NavePirata && spriteNavePirata != null) {
                  g.drawImage(spriteNavePirata, x, y, ancho, alto, this);
              }else if (entidad instanceof ItemEspacial){
                  ItemEspacial item = (ItemEspacial) entidad;
                  Image imgItem = obtenerSpriteItem(item.getTipo());
                  if(imgItem != null){
                      g.drawImage(imgItem, x, y, ancho, alto, this);
                  }
            }
        }
    }

    private Image obtenerSpriteAsteroide(Asteroide asteroide){
            int indice = Math.abs(System.identityHashCode(asteroide)) % spritesAsteroide.length;
            return spritesAsteroide[indice];
        }

        private Image obtenerSpriteItem(String tipo){
           if(ItemEspacial.TIPO_PUNTOS.equals(tipo)) {
               return spritePunto;
           }
           if(ItemEspacial.TIPO_VIDA.equals(tipo)) {
               return spriteVida;
           }
           if(ItemEspacial.TIPO_PODER.equals(tipo)) {
               return spritePoder;
           }
           return null;
        }


    private void dibujarHUD(Graphics2D g){
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, 0, getWidth(), 40);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));

        int vidas = (jugador != null) ? jugador.getVidas() : 0;
        int puntaje = (jugador != null) ? jugador.getPuntaje() : 0;

        g.drawString("Vidas: " + vidas, 20, 26);
        g.drawString("Puntaje: " + puntaje, 160, 26);
        g.drawString("Tiempo: " + tiempoSegundos + "s", 300, 26);
    }
}
