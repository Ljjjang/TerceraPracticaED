public class Nodo {
    private int clave;
    private String dato;

    public Nodo(int clave, String dato) {
        this.clave = clave;
        this.dato = dato;
    }

    public int getClave() {
        return clave;
    }

    public String getDato() {
        return dato;
    }

    @Override
    public String toString() {
        return "(" + clave + ", " + dato + ")";
    }
}
