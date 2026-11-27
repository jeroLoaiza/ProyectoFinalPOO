package proyectofinal.mvc.controlador;

import proyectofinal.mvc.modelo.NaveJugador;
import proyectofinal.mvc.vista.PanelJuego;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.Timer;



public class ControladorJuego implements KeyListener, ActionListener {

    private NaveJugador jugador;
    private PanelJuego panel;
    private Timer timer;

    private boolean arriba, abajo, izquierda, derecha;

    public ControladorJuego(NaveJugador jugador, PanelJuego panel){
        this.jugador = jugador;
        this.panel = panel;

        this.panel.addKeyListener(this);

        this.timer = new Timer(16, this);
    }
    public void iniciar(){
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e){
        actualizarMovimiento();
        panel.repaint();
    }

    private void actualizarMovimiento(){
        int velocidad = 6;
        int x = jugador.getX();
        int y = jugador.getY();

        if (arriba)     y-= velocidad;
        if (abajo)     y+= velocidad;
        if (izquierda)     y-= velocidad;
        if (derecha)     y+= velocidad;


        int maximoX = panel.getWidth() - jugador.getBounds().width;
        int maximoY = panel.getHeight() - jugador.getBounds().height;

        if(x < 0) x = 0;
        if(y < 0) y = 0;
        if(maximoX > 0 && x > maximoX) x = maximoX;
        if(maximoY > 0 && y > maximoY) y = maximoY;

        jugador.setX(x);
        jugador.setY(y);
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
