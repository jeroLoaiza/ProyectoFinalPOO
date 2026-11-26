package proyectofinal.mvc.modelo;

public class Asteroide extends Enemigo {

    public Asteroide(int x, int y, int ancho, int alto, int velocidad, int vida, int impacto) {
        super(x, y, ancho, alto, velocidad, vida, impacto);
    }

    @Override
    public void mover() {
        y += velocidad;
    }

}
