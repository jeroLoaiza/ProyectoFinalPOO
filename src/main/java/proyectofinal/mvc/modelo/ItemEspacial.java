package proyectofinal.mvc.modelo;

public class ItemEspacial extends EntidadEspacial{

    public static final String TIPO_VIDA = "vida";
    public static final String TIPO_PUNTOS = "puntos";
    public static final String TIPO_PODER = "poder";

    private String tipo;
    private int valor;

    public ItemEspacial(int x, int y, int ancho, int alto, int velocidad, String tipo, int valor) {
        super(x, y, ancho, alto, velocidad);
        this.tipo = tipo;
        this.valor = valor;
    }

    @Override
    public void mover() {
        y += velocidad;
    }

    public int getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }
}
