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

/**
 * Panel de juego que maneja la visualización y dibujo de todos los elementos del juego.
 * Controles de renderizado, HUD y gestión de sprites.
 *
 * @version 1.0
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 */

public class PanelJuego extends JPanel {
    /** Nave del jugador que se dibuja en pantalla. */
    private NaveJugador jugador;
    /** Enemigos e ítems que están en pantalla. */
    private List<EntidadEspacial> entidades;
    /** Segundos que lleva la partida, mostrados en el marcador. */
    private int tiempoSegundos;

    /** Imagen de la nave del jugador en estado normal. */
    private Image spriteNaveJugador;
    /** Imagen de la nave del jugador con el superpoder activo. */
    private Image spriteNaveJugadorPoder;
    /** Imágenes de los tres tipos de asteroide. */
    private Image[] spritesAsteroide = new Image[3];
    /** Imagen de la nave pirata. */
    private Image spriteNavePirata;
    /** Imagen del ítem de puntos (estrella). */
    private Image spritePunto;
    /** Imagen del ítem de vida (corazón). */
    private Image spriteVida;
    /** Imagen del ítem de superpoder (núcleo). */
    private Image spritePoder;
    /** Fondo animado (GIF) del espacio. */
    private Image fondoAnimado;

    /**
     * Constructor del panel de juego.
     *
     * @param jugador la nave del jugador que se visualizará
     */
    public PanelJuego(NaveJugador jugador){
        this.jugador = jugador;
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        cargarImagenes();
    }

    /**
     * Establece la lista de entidades a renderizar.
     *
     * @param entidades la lista de entidades espaciales
     */
    public void setEntidades(List<EntidadEspacial> entidades) {
        this.entidades = entidades;
    }

    /**
     * Establece el tiempo transcurrido en el juego.
     *
     * @param tiempoSegundos el tiempo en segundos
     */
    public void setTiempoSegundos(int tiempoSegundos) {
        this.tiempoSegundos = tiempoSegundos;
    }

    /**
     * Carga las imágenes (sprites) de los elementos del juego.
     */
    private void cargarImagenes(){
        try{
            spriteNaveJugador = ImageIO.read(getClass().getResource("/nave.png"));
            spriteNaveJugadorPoder = ImageIO.read(getClass().getResource("/navepoder.png"));

            spritesAsteroide[0] = ImageIO.read(getClass().getResource("/asteroide1.png"));
            spritesAsteroide[1] = ImageIO.read(getClass().getResource("/asteroide2.png"));
            spritesAsteroide[2] = ImageIO.read(getClass().getResource("/asteroide3.png"));

            spriteNavePirata = ImageIO.read(getClass().getResource("/navepirata.png"));
            spritePunto = ImageIO.read(getClass().getResource("/punto.png"));
            spriteVida = ImageIO.read(getClass().getResource("/vida.png"));
            spritePoder = ImageIO.read(getClass().getResource("/poder.png"));

            java.net.URL urlFondo = getClass().getResource("/fondo.gif");
            if (urlFondo != null) {
                fondoAnimado = new ImageIcon(urlFondo).getImage();
            }

        }catch (IOException | IllegalArgumentException e){
            System.err.println("Error al cargar la imagen de la nave");
            e.printStackTrace();
        }
    }

    /**
     * Dibuja todos los elementos del juego en el panel.
     *
     * @param g el contexto gráfico
     */
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        if (fondoAnimado != null) {
            g.drawImage(fondoAnimado, 0, 0, getWidth(), getHeight(), this);
        }

        Graphics2D g2d = (Graphics2D) g;
        if(jugador != null) {
            dibujarJugador(g2d);
        }
        if(entidades != null) {
            dibujarEntidades(g2d);
        }
        dibujarHUD(g2d);
    }

    /**
     * Dibuja la nave del jugador.
     *
     * @param g el contexto gráfico 2D
     */
    private void dibujarJugador(Graphics2D g){
        int x = jugador.getX();
        int y = jugador.getY();
        int ancho = jugador.getBounds().width ;
        int alto = jugador.getBounds().height ;
        if(jugador.tieneSuperpoder() && spriteNaveJugadorPoder != null){
            int margenAura = 12;
            g.drawImage(spriteNaveJugadorPoder, x - margenAura / 2,y - margenAura / 2, ancho + margenAura, alto + margenAura, this );
        }else if(spriteNaveJugador != null){
            g.drawImage(spriteNaveJugador, x, y, ancho, alto, this);
        }
    }

    /**
     * Dibuja todas las entidades espaciales en el panel.
     *
     * @param g el contexto gráfico 2D
     */
    private void dibujarEntidades(Graphics2D g){
        for(EntidadEspacial entidad : entidades){
            if(entidad == null || entidad.getBounds() == null) {
                continue;
            }
            int x = entidad.getX();
            int y = entidad.getY();
            int ancho = entidad.getBounds().width ;
            int alto = entidad.getBounds().height ;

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

    /**
     * Obtiene el sprite correspondiente a un asteroide.
     *
     * @param asteroide el asteroide para el cual obtener el sprite
     * @return la imagen del asteroide
     */
    private Image obtenerSpriteAsteroide(Asteroide asteroide){
            int indice = Math.abs(System.identityHashCode(asteroide)) % spritesAsteroide.length;
            return spritesAsteroide[indice];
        }

        /**
         * Obtiene el sprite correspondiente a un ítem espacial.
         *
         * @param tipo el tipo de ítem
         * @return la imagen del ítem, o null si no se reconoce el tipo
         */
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

    /**
     * Establece la nave del jugador que se visualizará en este panel.
     * Cuando se cambia el jugador, se actualizará el renderizado en el próximo repaint.
     *
     * @param jugador La nave del jugador a establecer.
     */
    public void setJugador(NaveJugador jugador) {
        this.jugador = jugador;
    }

    /**
     * Dibuja el HUD (heads-up display) con la información del juego.
     *
     * @param g el contexto gráfico 2D
     */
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
