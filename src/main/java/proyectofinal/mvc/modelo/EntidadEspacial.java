package proyectofinal.mvc.modelo;

import java.awt.Rectangle;

public abstract class EntidadEspacial {
    protected int x;
    protected int y;
    protected int ancho;
    protected int alto;
    protected int velocidad;

    public EntidadEspacial(int x, int y, int ancho, int alto, int velocidad) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
    }
    public abstract void mover();

    public Rectangle getBounds(){
        return new Rectangle(x,y,ancho,alto);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getAncho() {
        return ancho;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
