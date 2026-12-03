package proyectofinal.mvc.controlador;

import com.studiohartman.jamepad.ControllerManager;
import com.studiohartman.jamepad.ControllerState;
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

/**
 * Controlador principal del juego espacial bajo el patron Modelo-Vista-Controlador (MVC).
 * Se encarga de coordinar el bucle principal de juego, la generacion aleatoria de entidades
 * (enemigos e items), la deteccion y resolucion de colisiones, la gestion del tiempo,
 * la entrada por teclado del usuario, el control mediante gamepad/joystick y los efectos de sonido.
 * <p>
 * Admite dos formas de entrada: teclado (teclas WASD y flechas direccionales) y joystick/gamepad
 * a traves de la libreria Jamepad (SDL gamepad). Cuando un mando esta conectado, los ejes del
 * stick izquierdo y el pad direccional del mando desplazan la nave del jugador con la misma
 * velocidad y limites que el teclado.
 *
 * @author Esteban Murillo, Jeronimo Loaiza y Kevin ng
 * @version 2.0
 */
public class ControladorJuego implements KeyListener, ActionListener {

    private NaveJugador jugador;
    private PanelJuego panel;
    private VentanaPrincipal ventana;
    private Timer timer;
    private Timer timerGenerador;
    private Timer timerSegundos;
    private Timer timerSuperpoder;
    private List<EntidadEspacial> entidades = new ArrayList<>();
    private ReproductorSonido sonido = new ReproductorSonido();
    private int tiempoSegundos = 0;
    private static final int DELAY_GENERADOR_INICIAL = 1200;
    private int bonoVelocidad = 0;
    private boolean partidaTerminada = false;
    private boolean arriba, abajo, izquierda, derecha;

    /**
     * Gestor de mandos/gamepad (Jamepad) utilizado para detectar y leer la entrada del joystick.
     * Puede ser {@code null} si no hay mandos disponibles o no se pudo inicializar.
     */
    private ControllerManager mandos;

    /**
     * Constructor del controlador de juego. Inicializa el jugador, el panel,
     * la ventana, los temporizadores del bucle principal y los generadores de entidades,
     * e inicializa el sistema de joystick/gamepad mediante Jamepad.
     *
     * @param jugador Nave del jugador que controla el juego.
     * @param panel   Panel donde se renderiza la partida.
     * @param ventana Ventana principal de la aplicacion (para transiciones de pantalla).
     */
    public ControladorJuego(NaveJugador jugador, PanelJuego panel, VentanaPrincipal ventana) {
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
            if (tiempoSegundos % 10 == 0 && bonoVelocidad < 6) {
                bonoVelocidad++;
            }
            int nuevoDelay = Math.max(450, DELAY_GENERADOR_INICIAL - (tiempoSegundos * 12));
            timerGenerador.setDelay(nuevoDelay);
        });
        this.mandos = new ControllerManager();
        this.mandos.initSDLGamepad();
    }

    /**
     * Inicia una nueva partida restableciendo las variables de estado, temporizadores,
     * entidades activas y reproduciendo la musica de fondo. Si no hay joystick/gamepad conectado
     * o no se pudo inicializar, la partida funcionara solo con entrada de teclado.
     */
    public void iniciar() {
        partidaTerminada = false;
        tiempoSegundos = 0;
        bonoVelocidad = 0;
        timerGenerador.setDelay(DELAY_GENERADOR_INICIAL);
        entidades.clear();
        panel.setEntidades(entidades);
        panel.setTiempoSegundos(tiempoSegundos);

        timer.start();
        timerGenerador.start();
        timerSegundos.start();

        sonido.reproducir("/sonidos/juego.wav", true);
    }

    /**
     * Metodo invocado en cada ciclo del temporizador principal.
     * Actualiza el movimiento del jugador, el desplazamiento de las entidades,
     * evalua colisiones y redibuja la vista.
     *
     * @param e Evento de accion originado por el temporizador.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (partidaTerminada) {
            return;
        }

        actualizarMovimiento();
        actualizarEntidadesYColisiones();
        panel.repaint();
    }

    /**
     * Actualiza la posicion de la nave del jugador con base en las teclas actualmente presionadas
     * (WASD o flechas) o en el joystick/gamepad conectado, restringiendo su desplazamiento
     * a los bordes de la pantalla.
     * <p>
     * Si el joystick esta conectado, se lee el estado del eje izquierdo y del pad direccional
     * del mando y se aplica la direccion correspondiente.
     */
    private void actualizarMovimiento() {
        int velocidad = 6 + Math.min(3, bonoVelocidad / 2);
        int x = jugador.getX();
        int y = jugador.getY();

        if (arriba) y -= velocidad;
        if (abajo) y += velocidad;
        if (izquierda) x -= velocidad;
        if (derecha) x += velocidad;

        if (mandos != null) {
            ControllerState estado = mandos.getState(0);
            if (estado.isConnected) {
                float zonaMuerta = 0.25f;
                if (estado.leftStickY > zonaMuerta || estado.dpadUp) y -= velocidad;
                if (estado.leftStickY < -zonaMuerta || estado.dpadDown) y += velocidad;
                if (estado.leftStickX < -zonaMuerta || estado.dpadLeft) x -= velocidad;
                if (estado.leftStickX > zonaMuerta || estado.dpadRight) x += velocidad;
            }
        }

        int maximoX = panel.getWidth() - jugador.getBounds().width;
        int maximoY = panel.getHeight() - jugador.getBounds().height;

        if (x < 0) x = 0;
        if (y < 0) y = 0;
        if (maximoX > 0 && x > maximoX) x = maximoX;
        if (maximoY > 0 && y > maximoY) y = maximoY;

        jugador.setX(x);
        jugador.setY(y);

    }

    /**
     * Genera de forma pseudoaleatoria una nueva entidad (Asteroide, NavePirata o ItemEspacial)
     * en la parte superior del area de juego con probabilidades especificas.
     */
    private void generarEntidadAleatoria() {
        int anchoPanel = panel.getWidth() > 0 ? panel.getWidth() : 500;
        int y = -70;
        double probabilidad = Math.random();

        if (probabilidad < 0.45) {
            int tamEnemigo = 68;
            int x = (int) (Math.random() * Math.max(1, anchoPanel - tamEnemigo));
            entidades.add(new Asteroide(x, y, tamEnemigo, tamEnemigo, 4 + bonoVelocidad, 1, 1));
        } else if (probabilidad < 0.75) {
            int tamEnemigo = 68;
            int x = (int) (Math.random() * Math.max(1, anchoPanel - tamEnemigo));
            int dir = Math.random() < 0.5 ? 1 : -1;
            entidades.add(new NavePirata(x, y, tamEnemigo, tamEnemigo, 3 + bonoVelocidad, 1, 1, dir, anchoPanel));
        } else {
            int tamItem = 44;
            int x = (int) (Math.random() * Math.max(1, anchoPanel - tamItem));
            double tipoProb = Math.random();
            if (tipoProb < 0.6) {
                entidades.add(new ItemEspacial(x, y, tamItem, tamItem, 3 + bonoVelocidad, ItemEspacial.TIPO_PUNTOS, 50));
            } else if (tipoProb < 0.85) {
                entidades.add(new ItemEspacial(x, y, tamItem, tamItem, 3 + bonoVelocidad, ItemEspacial.TIPO_VIDA, 1));
            } else {
                entidades.add(new ItemEspacial(x, y, tamItem, tamItem, 3 + bonoVelocidad, ItemEspacial.TIPO_PODER, 5));
            }
        }
    }

    /**
     * Desplaza cada entidad presente en pantalla, elimina aquellas que hayan salido
     * de los limites y comprueba intersecciones de colision con la nave del jugador.
     */
    private void actualizarEntidadesYColisiones() {
        if (jugador == null || jugador.getBounds() == null) {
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
            sonido.reproducir("/sonidos/punto.wav", false);
        } else if (ItemEspacial.TIPO_VIDA.equals(tipo)) {
            if (jugador.getVidas() < 3) {
                jugador.recuperarVida();
            }
            sonido.reproducir("/sonidos/vida.wav", false);
        } else if (ItemEspacial.TIPO_PODER.equals(tipo)) {
            activarSuperpoderTemporal(item.getValor() * 1000);
            sonido.reproducir("/sonidos/poder.wav", false);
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
            sonido.reproducir("/sonidos/punto.wav", false);
        } else {
            jugador.setVidas(jugador.getVidas() - enemigo.getImpacto());
            sonido.reproducir("/sonidos/colision.wav", false);

            if (jugador.getVidas() <= 0 && !partidaTerminada) {
                finalizarPartida();
                if (ventana != null) {
                    ventana.getPanelGameOver().mostrarResultados(jugador.getNombre(), jugador.getPuntaje(), tiempoSegundos);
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
        sonido.reproducir("/sonidos/gameover.wav", false);
    }

    /**
     * Maneja el evento de pulsacion de teclas para activar la direccion correspondiente (WASD o flechas).
     *
     * @param e Evento de teclado generado al pulsar una tecla.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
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
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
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
    public void keyTyped(KeyEvent e) {
    }
}
