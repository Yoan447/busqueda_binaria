import java.util.Scanner;

public class App {

    public static int busquedaBinaria(int[] arreglo, int valor) {
        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (arreglo[medio] == valor) {
                return medio;
            }

            if (arreglo[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = {2, 5, 8, 12, 16, 23, 38, 45, 56, 72};

        System.out.println("=== BÚSQUEDA BINARIA ===");
        System.out.print("Ingrese el número que desea buscar: ");
        int dato = sc.nextInt();

        int posicion = busquedaBinaria(numeros, dato);

        if (posicion != -1) {
            System.out.println("El número " + dato + " fue encontrado en la posición " + posicion + ".");
        } else {
            System.out.println("El número no se encuentra en el arreglo.");
        }

        sc.close();
    }
}