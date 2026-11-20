package proyectofinal.mvc.model;

public abstract class Enemigo extends EntidadEspacial{
    private int vida;
    private int dano;

    public Enemigo(int x, int y, int ancho, int alto, int velocidad, int vida, int danio) {
        super(x, y, ancho, alto, velocidad);
        this.vida = vida;
        this.dano = dano;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }
}
