package proyectofinal.mvc.controlador;

import proyectofinal.mvc.modelo.Asteroide;
import proyectofinal.mvc.modelo.Enemigo;
import proyectofinal.mvc.modelo.EntidadEspacial;
import proyectofinal.mvc.modelo.ItemEspacial;
import proyectofinal.mvc.modelo.NaveJugador;
import proyectofinal.mvc.modelo.NavePirata;
import proyectofinal.mvc.vista.PanelJuego;
import proyectofinal.mvc.vista.VentanaPrincipal;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.Timer;

/**
 * Controlador principal del juego espacial bajo el patron Modelo-Vista-Controlador (MVC).
 * Se encarga de coordinar el bucle principal de juego, la generacion aleatoria de entidades
 * (enemigos e items), la deteccion y resolucion de colisiones, la gestion del tiempo,
 * la entrada por teclado del usuario y los efectos de sonido.
 *
 * @author Esteban Murillo
 * @version 1.1
 */
public class ControladorJuego implements KeyListener, ActionListener {

    /**
     * Modelo que representa la nave del jugador.
     */
    private NaveJugador jugador;

    /**
     * Vista correspondiente al lienzo o panel donde se dibuja el juego.
     */
    private PanelJuego panel;

    private VentanaPrincipal ventana;
    /**
     * Temporizador del ciclo principal de actualizacion y renderizado (aprox. 60 FPS).
     */
    private Timer timer;

    /**
     * Temporizador encargado de spawnear o generar entidades aleatorias periodicamente.
     */
    private Timer timerGenerador;

    /**
     * Temporizador encargado de contabilizar los segundos transcurridos de partida.
     */
    private Timer timerSegundos;

    /**
     * Temporizador que controla la duracion temporal del superpoder de la nave.
     */
    private Timer timerSuperpoder;

    /**
     * Coleccion de entidades espaciales activas en pantalla (enemigos e items).
     */
    private List<EntidadEspacial> entidades = new ArrayList<>();

    /**
     * Instancia del reproductor de sonido para efectos de audio y musica ambiental.
     */
    private ReproductorSonido sonido = new ReproductorSonido();

    /**
     * Contador de tiempo en segundos de la partida en curso.
     */
    private int tiempoSegundos = 0;

    /**
     * Indica si la partida ha finalizado (por ejemplo, al agotarse las vidas del jugador).
     */
    private boolean partidaTerminada = false;

    /**
     * Indicadores de estado de pulsacion de teclas de direccion (arriba, abajo, izquierda, derecha).
     */
    private boolean arriba, abajo, izquierda, derecha;

    /**
     * Constructor del controlador de juego.
     * Asocia el modelo del jugador y la vista del panel, registrando los listeners y temporizadores.
     *
     * @param jugador Instancia de la nave del jugador.
     * @param panel Panel visual en el que se renderiza la partida.
     */
    public ControladorJuego(NaveJugador jugador, PanelJuego panel, VentanaPrincipal ventana){
        this.jugador = jugador;
        this.panel = panel;
        this.ventana = ventana;

        this.panel.addKeyListener(this);
        this.timer = new Timer(16, this);

        this.timerGenerador = new Timer(1200, e -> {
            if (!partidaTerminada) {
                generarEntidadAleatoria();
            }
        });

        this.timerSegundos = new Timer(1000, e -> {
            if (!partidaTerminada) {
                tiempoSegundos++;
                panel.setTiempoSegundos(tiempoSegundos);
            }
        });
    }

    /**
     * Inicia una nueva partida restableciendo las variables de estado, temporizadores,
     * entidades activas y reproduciendo la musica de fondo.
     */
    public void iniciar(){
        partidaTerminada = false;
        tiempoSegundos = 0;
        entidades.clear();
        panel.setEntidades(entidades);
        panel.setTiempoSegundos(tiempoSegundos);

        timer.start();
        timerGenerador.start();
        timerSegundos.start();

        sonido.reproducir("/juego.wav", true);
    }

    /**
     * Metodo invocado en cada ciclo del temporizador principal.
     * Actualiza el movimiento del jugador, el desplazamiento de las entidades,
     * evalua colisiones y redibuja la vista.
     *
     * @param e Evento de accion originado por el temporizador.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        if (partidaTerminada){
            return;
        }

        actualizarMovimiento();
        actualizarEntidadesYColisiones();
        panel.repaint();
    }

    /**
     * Actualiza la posicion de la nave del jugador con base en las teclas actualmente presionadas,
     * restringiendo su desplazamiento a los bordes de la pantalla.
     */
    private void actualizarMovimiento(){
        int velocidad = 6;
        int x = jugador.getX();
        int y = jugador.getY();

        if (arriba) y-= velocidad;
        if (abajo) y+= velocidad;
        if (izquierda) x-= velocidad;
        if (derecha) x+= velocidad;

        int maximoX = panel.getWidth() - jugador.getBounds().width;
        int maximoY = panel.getHeight() - jugador.getBounds().height;

        if(x < 0) x = 0;
        if(y < 0) y = 0;
        if(maximoX > 0 && x > maximoX) x = maximoX;
        if(maximoY > 0 && y > maximoY) y = maximoY;

        jugador.setX(x);
        jugador.setY(y);
    }

    /**
     * Genera de forma pseudoaleatoria una nueva entidad (Asteroide, NavePirata o ItemEspacial)
     * en la parte superior del area de juego con probabilidades especificas.
     */
    private void generarEntidadAleatoria(){
        int anchoPanel = panel.getWidth() > 0 ? panel.getWidth() : 500;
        int x = (int) (Math.random() * Math.max(1, anchoPanel - 50));
        int y = -40;
        double probabilidad = Math.random();

        if(probabilidad < 0.45) {
            entidades.add(new Asteroide(x, y, 45,45,4,1,1));
        } else if (probabilidad < 0.75) {
            int dir = Math.random() < 0.5 ? 1 : -1;
            entidades.add(new NavePirata(x, y, 45, 45, 3, 1, 1, dir, anchoPanel));
        } else {
            double tipoProb = Math.random();
            if (tipoProb < 0.6) {
                entidades.add(new ItemEspacial(x, y, 32, 32, 3, ItemEspacial.TIPO_PUNTOS, 50));
            } else if (tipoProb < 0.85) {
                entidades.add(new ItemEspacial(x, y, 32, 32, 3, ItemEspacial.TIPO_VIDA, 1));
            } else {
                entidades.add(new ItemEspacial(x, y, 32, 32, 3, ItemEspacial.TIPO_PODER, 5));
            }
        }
    }

    /**
     * Desplaza cada entidad presente en pantalla, elimina aquellas que hayan salido
     * de los limites y comprueba intersecciones de colision con la nave del jugador.
     */
    private void actualizarEntidadesYColisiones(){
        if ( jugador == null || jugador.getBounds() == null) {
            return;
        }

        Iterator<EntidadEspacial> it = entidades.iterator();
        while (it.hasNext()) {
            EntidadEspacial entidad = it.next();
            if (entidad == null || entidad.getBounds() == null) {
                it.remove();
                continue;
            }

            entidad.mover();

            if (entidad.getY() > panel.getHeight() + 60) {
                it.remove();
                continue;
            }

            if (jugador.getBounds().intersects(entidad.getBounds())) {
                if (entidad instanceof ItemEspacial) {
                    aplicarEfectoItem((ItemEspacial) entidad);
                    it.remove();
                } else if (entidad instanceof Enemigo) {
                    aplicarColisionEnemigo((Enemigo) entidad);
                    it.remove();
                }
            }
        }
        panel.setEntidades(entidades);
        panel.setTiempoSegundos(tiempoSegundos);
    }

    /**
     * Aplica el beneficio otorgado por un item recolectado por el jugador (puntos, vida o superpoder)
     * y ejecuta el sonido correspondiente.
     *
     * @param item El item espacial recolectado.
     */
    private void aplicarEfectoItem(ItemEspacial item) {
        String tipo = item.getTipo();
        if (ItemEspacial.TIPO_PUNTOS.equals(tipo)) {
            jugador.sumarPuntaje(item.getValor());
            sonido.reproducir("/punto.wav", false);
        } else if (ItemEspacial.TIPO_VIDA.equals(tipo)) {
            if (jugador.getVidas() < 3) {
                jugador.recuperarVida();
            }
            sonido.reproducir("/vida.wav", false);
        } else if (ItemEspacial.TIPO_PODER.equals(tipo)) {
            activarSuperpoderTemporal(item.getValor() * 1000);
            sonido.reproducir("/poder.wav", false);
        }
    }

    /**
     * Procesa la colision entre la nave del jugador y un enemigo.
     * Si el jugador tiene superpoder activo, destruye al enemigo y suma puntos;
     * de lo contrario, reduce vidas y finaliza la partida si las vidas llegan a cero.
     *
     * @param enemigo El enemigo con el que ha colisionado el jugador.
     */
    private void aplicarColisionEnemigo(Enemigo enemigo) {
        if (jugador.tieneSuperpoder()) {
            jugador.sumarPuntaje(100);
            sonido.reproducir("/punto.wav", false);
        } else {
            jugador.setVidas(jugador.getVidas() - enemigo.getImpacto());
            sonido.reproducir("/colision.wav", false);

            if (jugador.getVidas() <= 0 && !partidaTerminada) {
                finalizarPartida();
                if(ventana != null){
                    ventana.getPanelGameOver().mostrarResultados(jugador.getNombre(), jugador.getPuntaje(),tiempoSegundos );
                    ventana.mostrarPantalla(VentanaPrincipal.PANTALLA_GAME_OVER);
                }
            }
        }
    }

    /**
     * Activa el modo de superpoder en la nave del jugador durante un periodo determinado de tiempo.
     *
     * @param duracionMs Duracion del superpoder en milisegundos.
     */
    private void activarSuperpoderTemporal(int duracionMs) {
        jugador.activarPoder();
        if (timerSuperpoder != null && timerSuperpoder.isRunning()) {
            timerSuperpoder.stop();
        }
        timerSuperpoder = new Timer(duracionMs, e -> {
            jugador.desactivarPoder();
            timerSuperpoder.stop();
        });
        timerSuperpoder.setRepeats(false);
        timerSuperpoder.start();
    }

    /**
     * Da por concluida la partida, detiene todos los temporizadores activos y reproduce
     * el sonido de fin de juego ("game over").
     */
    public void finalizarPartida() {
        partidaTerminada = true;
        timer.stop();
        timerGenerador.stop();
        timerSegundos.stop();
        if (timerSuperpoder != null) {
            timerSuperpoder.stop();
        }
        sonido.detenerTodo();
        sonido.reproducir("/gameover.wav", false);
    }

    /**
     * Maneja el evento de pulsacion de teclas para activar la direccion correspondiente (WASD o flechas).
     *
     * @param e Evento de teclado generado al pulsar una tecla.
     */
    @Override
    public void keyPressed(KeyEvent e){
        switch(e.getKeyCode()){
            case KeyEvent.VK_W, KeyEvent.VK_UP -> arriba = true;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> abajo = true;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> izquierda = true;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> derecha = true;
        }
    }

    /**
     * Maneja el evento de liberacion de teclas para desactivar la direccion correspondiente (WASD o flechas).
     *
     * @param e Evento de teclado generado al soltar una tecla.
     */
    @Override
    public void keyReleased(KeyEvent e){
        switch(e.getKeyCode()){
            case KeyEvent.VK_W, KeyEvent.VK_UP -> arriba = false;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> abajo = false;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> izquierda = false;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> derecha = false;
        }
    }

    /**
     * Invocado cuando se ha escrito un caracter con el teclado (no implementado).
     *
     * @param e Evento de tipeo de tecla.
     */
    @Override
    public void keyTyped(KeyEvent e){
    }
}
