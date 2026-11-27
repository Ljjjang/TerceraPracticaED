import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Nodo> monticulo;

    public MinHeap() {
        this.monticulo = new ArrayList<>();
    }

    private int padre(int i) {
        return (i - 1) / 2;
    }

    private int hijoIzquierdo(int i) {
        return 2 * i + 1;
    }

    private int hijoDerecho(int i) {
        return 2 * i + 2;
    }

    private void intercambiar(int i, int j) {
        Nodo temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    public void insertar(int clave, String dato) {
        monticulo.add(new Nodo(clave, dato));
        upHeapify(monticulo.size() - 1);
    }

    public Nodo eliminarMin() {
        if (monticulo.isEmpty()) {
            return null;
        }
        Nodo min = monticulo.get(0);
        Nodo ultimo = monticulo.remove(monticulo.size() - 1);
        if (!monticulo.isEmpty()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return min;
    }

    public Nodo peek() {
        if (monticulo.isEmpty()) {
            return null;
        }
        return monticulo.get(0);
    }

    public void heapify(ArrayList<Nodo> arreglo) {
        this.monticulo = new ArrayList<>(arreglo);
        for (int i = (monticulo.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void upHeapify(int i) {
        if (i <= 0) {
            return;
        }
        int p = padre(i);
        if (monticulo.get(i).getClave() < monticulo.get(p).getClave()) {
            intercambiar(i, p);
            upHeapify(p);
        }
    }

    private void downHeapify(int i) {
        int izq = hijoIzquierdo(i);
        int der = hijoDerecho(i);
        int menor = i;

        if (izq < monticulo.size()
                && monticulo.get(izq).getClave() < monticulo.get(menor).getClave()) {
            menor = izq;
        }
        if (der < monticulo.size()
                && monticulo.get(der).getClave() < monticulo.get(menor).getClave()) {
            menor = der;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int tamanio() {
        return monticulo.size();
    }

    @Override
    public String toString() {
        return monticulo.toString();
    }
}
