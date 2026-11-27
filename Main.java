import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final MinHeap heap = new MinHeap();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        int opcion;
        do {
            System.out.println("\n===== MONTICULO MINIMO (MIN-HEAP) =====");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar minimo");
            System.out.println("3. Ver cima");
            System.out.println("4. Construir monticulo desde un arreglo (heapify)");
            System.out.println("5. Mostrar monticulo");
            System.out.println("0. Salir");
            opcion = leerEntero("Opcion: ");

            switch (opcion) {
                case 1:
                    int clave = leerEntero("Clave (entero): ");
                    System.out.print("Dato asociado: ");
                    String dato = sc.nextLine().trim();
                    heap.insertar(clave, dato);
                    System.out.println("Insertado: (" + clave + ", " + dato + ")");
                    break;
                case 2:
                    Nodo min = heap.eliminarMin();
                    System.out.println(min == null
                            ? "El monticulo esta vacio."
                            : "Minimo eliminado: " + min);
                    break;
                case 3:
                    Nodo cima = heap.peek();
                    System.out.println(cima == null
                            ? "El monticulo esta vacio."
                            : "Cima: " + cima);
                    break;
                case 4:
                    opcionHeapify();
                    break;
                case 5:
                    System.out.println(heap.estaVacio()
                            ? "El monticulo esta vacio."
                            : "Monticulo (" + heap.tamanio() + " elementos): " + heap);
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    private static void opcionHeapify() {
        System.out.println("Ingrese los elementos separados por espacios.");
        System.out.println("Formato: clave o clave:dato   (ej: 8 3:Ana 5 1:Luis 9)");
        System.out.print("> ");
        String linea = sc.nextLine().trim();
        if (linea.isEmpty()) {
            System.out.println("No se ingresaron elementos.");
            return;
        }

        ArrayList<Nodo> arreglo = new ArrayList<>();
        for (String token : linea.split("\\s+")) {
            try {
                String[] partes = token.split(":", 2);
                int clave = Integer.parseInt(partes[0]);
                String dato = partes.length > 1 ? partes[1] : "dato" + clave;
                arreglo.add(new Nodo(clave, dato));
            } catch (NumberFormatException e) {
                System.out.println("Elemento invalido '" + token + "'. Operacion cancelada.");
                return;
            }
        }

        System.out.println("Arreglo original: " + arreglo);
        heap.heapify(arreglo);
        System.out.println("Monticulo resultante: " + heap);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }
}
