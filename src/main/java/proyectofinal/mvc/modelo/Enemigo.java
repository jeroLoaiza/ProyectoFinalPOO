package proyectofinal.mvc.modelo;

public abstract class Enemigo extends EntidadEspacial{
    private int vida;
    private int impacto;

    public Enemigo(int x, int y, int ancho, int alto, int velocidad, int vida, int impacto) {
        super(x, y, ancho, alto, velocidad);
        this.vida = vida;
        this.impacto = impacto;
    }

    public int getImpacto() {
        return impacto;
    }

    public void setImpacto(int impacto) {
        this.impacto = impacto;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }
}
