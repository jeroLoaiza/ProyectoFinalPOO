package proyectofinal.mvc.modelo;

public class NaveJugador extends EntidadEspacial {
    private String nombre;
    private int vidas;
    private int puntaje;
    private boolean superpoder;

    public NaveJugador(int x, int y, int ancho, int alto, int velocidad, String nombre) {
        super(x, y, ancho, alto, velocidad);
        this.nombre = nombre;
        this.vidas = 3;
        this.puntaje = 0;
        this.superpoder = false;
    }

    @Override
    public void mover(){
    }

    public void moverIzq(){
        this.x -= this.velocidad;
    }

    public void moverDer(){
        this.x += this.velocidad;
    }
    public void activarPoder(){
        this.superpoder = true;
    }
    public void recuperarVida(){
        this.vidas++;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public void perderVida(int cantidad) {
        this.vidas = Math.max(0, this.vidas - cantidad);
    }

    public int getPuntaje() {
        return puntaje;
    }

    public boolean tieneSuperpoder() {
        return superpoder;
    }

    public void desactivarPoder(){
        this.superpoder = false;
    }

    public String getNombre() {
        return nombre;
    }

    public void sumarPuntaje(int puntos){
        this.puntaje += puntos;    }
}
