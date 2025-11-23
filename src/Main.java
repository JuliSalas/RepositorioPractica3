import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);
        MinHeap heap = new MinHeap();
        int opcion = -1;

        while (true) {
            System.out.println("\n= MENU MIN-HEAP =");
            System.out.println("1. Insertar un valor");
            System.out.println("2. Eliminar mínimo");
            System.out.println("3. Ver mínimo (peek)");
            System.out.println("4. Crear heap con heapify()");
            System.out.println("5. Mostrar heap actual");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción (1-6): ");

            try {
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar newline
            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida. Por favor ingrese un número entre 1 y 6.");
                sc.nextLine(); // limpiar token inválido
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese valor entero a insertar: ");
                    try {
                        int v = sc.nextInt();
                        sc.nextLine();
                        heap.insertar(v);
                        System.out.println("Insertado: " + v);
                    } catch (InputMismatchException e) {
                        System.out.println("Valor no válido. Debe ser un entero.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    Integer eliminado = heap.eliminarMin();
                    if (eliminado == null) {
                        System.out.println("El heap está vacío.");
                    } else {
                        System.out.println("Valor eliminado (mínimo): " + eliminado);
                    }
                    break;

                case 3:
                    Integer minimo = heap.peek();
                    if (minimo == null) System.out.println("Heap vacío.");
                    else System.out.println("Mínimo actual: " + minimo);
                    break;

                case 4:
                    System.out.print("¿Cuántos elementos tendrá el arreglo? ");
                    int n;
                    try {
                        n = sc.nextInt();
                        sc.nextLine();
                        if (n < 0) {
                            System.out.println("El número de elementos no puede ser negativo.");
                            break;
                        }
                        ArrayList<Integer> arr = new ArrayList<>();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Elemento " + (i + 1) + ": ");
                            try {
                                int val = sc.nextInt();
                                sc.nextLine();
                                arr.add(val);
                            } catch (InputMismatchException e) {
                                System.out.println("Entrada no válida. Usando 0 para este elemento.");
                                sc.nextLine();
                                arr.add(0);
                            }
                        }
                        heap.heapify(arr);
                        System.out.println("Heap construido mediante heapify.");
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada no válida. Debe ingresar un entero.");
                        sc.nextLine();
                    }
                    break;

                case 5:
                    System.out.println("Heap actual (representado como arreglo):");
                    heap.imprimirHeap();
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opción inválida. Seleccione entre 1 y 6.");
            }
        }
    }
}
