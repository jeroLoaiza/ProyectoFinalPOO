package proyectofinal.mvc.modelo;

public class NavePirata extends Enemigo{

    private int direccionX;
    private int anchoPantalla;

    public NavePirata(int x, int y, int ancho, int alto, int velocidad, int vida, int impacto, int direccionX, int anchoPantalla) {
        super(x, y, ancho, alto, velocidad, vida, impacto);
        this.direccionX = direccionX;
        this.anchoPantalla = anchoPantalla;
    }

    @Override
    public void mover() {
        y += velocidad;
        x += direccionX * velocidad;

        if (x <= 0) {
            x = 0;
            direccionX *= -1;
        } else if (x >= anchoPantalla - getAncho()) {
            x = anchoPantalla - getAncho();
            direccionX *= -1;
        }
    }
}
