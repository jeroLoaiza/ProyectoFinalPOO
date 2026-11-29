package proyectofinal.mvc.controlador;

import proyectofinal.mvc.modelo.Asteroide;
import proyectofinal.mvc.modelo.Enemigo;
import proyectofinal.mvc.modelo.EntidadEspacial;
import proyectofinal.mvc.modelo.ItemEspacial;
import proyectofinal.mvc.modelo.NaveJugador;
import proyectofinal.mvc.modelo.NavePirata;
import proyectofinal.mvc.vista.PanelJuego;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.Timer;


public class ControladorJuego implements KeyListener, ActionListener {

    private NaveJugador jugador;
    private PanelJuego panel;
    private Timer timer;
    private Timer timerGenerador;
    private Timer timerSegundos;
    private Timer timerSuperpoder;

    private List<EntidadEspacial> entidades = new ArrayList<>();
    private ReproductorSonido sonido = new ReproductorSonido();
    private int tiempoSegundos = 0;
    private boolean partidaTerminada = false;

    private boolean arriba, abajo, izquierda, derecha;

    public ControladorJuego(NaveJugador jugador, PanelJuego panel){
        this.jugador = jugador;
        this.panel = panel;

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
    public void iniciar(){
        partidaTerminada = false;
        tiempoSegundos = 0;
        entidades.clear();
        panel.setEntidades(entidades);
        panel.setTiempoSegundos(tiempoSegundos);

        timer.start();
        timerGenerador.start();
        timerSegundos.start();

        sonido.reproducir("/sonido/juego.wav", true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (partidaTerminada){
            return;
        }

        actualizarMovimiento();
        actualizarEntidadesYColisiones();
        panel.repaint();
    }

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

    private void generarEntidadAleatoria(){
        int anchoPanel = panel.getWidth() > 0 ? panel.getWidth() : 800;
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

    private void aplicarEfectoItem(ItemEspacial item) {
        String tipo = item.getTipo();
        if (ItemEspacial.TIPO_PUNTOS.equals(tipo)) {
            jugador.sumarPuntaje(item.getValor());
            sonido.reproducir("/sonido/punto.wav", false);
        } else if (ItemEspacial.TIPO_VIDA.equals(tipo)) {
            if (jugador.getVidas() < 3) {
                jugador.recuperarVida();
            }
            sonido.reproducir("/sonido/vida.wav", false);
        } else if (ItemEspacial.TIPO_PODER.equals(tipo)) {
            activarSuperpoderTemporal(item.getValor() * 1000);
            sonido.reproducir("/sonido/poder.wav", false);
        }
    }

    private void aplicarColisionEnemigo(Enemigo enemigo) {
        if (jugador.tieneSuperpoder()) {
            jugador.sumarPuntaje(100);
            sonido.reproducir("/sonido/punto.wav", false);
        } else {
            jugador.setVidas(jugador.getVidas() - enemigo.getImpacto());
            sonido.reproducir("/sonido/colision.wav", false);

            if (jugador.getVidas() <= 0) {
                finalizarPartida();
            }
        }
    }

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

    public void finalizarPartida() {
        partidaTerminada = true;
        timer.stop();
        timerGenerador.stop();
        timerSegundos.stop();
        if (timerSuperpoder != null) {
            timerSuperpoder.stop();
        }
        sonido.detenerTodo();
        sonido.reproducir("/sonido/gameover.wav", false);
    }

    @Override
    public void keyPressed(KeyEvent e){
        switch(e.getKeyCode()){
            case KeyEvent.VK_W, KeyEvent.VK_UP -> arriba = true;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> abajo = true;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> izquierda = true;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> derecha = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e){
        switch(e.getKeyCode()){
            case KeyEvent.VK_W, KeyEvent.VK_UP -> arriba = false;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> abajo = false;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> izquierda = false;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> derecha = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e){
    }
}
