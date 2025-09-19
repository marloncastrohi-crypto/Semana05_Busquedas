import java.util.Arrays;
import java.util.Random;

public class Main {
    // Contadores que registra cada método
    static int comparacionesLineal = 0;
    static int comparacionesBinaria = 0;

    public static void main(String[] args) {
        Random rand = new Random();

        // 1) Generar arreglo de 20 números aleatorios entre 1 y 100
        int[] arreglo = new int[20];
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = rand.nextInt(100) + 1;
        }

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(arreglo));

        // 2) Ordenarmos para búsqueda binaria
        Arrays.sort(arreglo);
        System.out.println("\nArreglo ordenado:");
        System.out.println(Arrays.toString(arreglo));

        // 3) Probarmos con un número que SÍ esté y otro que NO esté
        int valorPresente = arreglo[10]; // seguro está
        int valorAusente = 101; // fuera del rango, seguro NO está

        System.out.println("\n--- BÚSQUEDA LINEAL ---");
        int idx1 = busquedaLineal(arreglo, valorPresente);
        int comp1 = comparacionesLineal;
        if (idx1 >= 0) {
            System.out.printf("Valor %d encontrado en índice %d. Comparaciones: %d%n",
                    valorPresente, idx1, comp1);
        } else {
            System.out.printf("Valor %d NO encontrado. Comparaciones: %d%n",
                    valorPresente, comp1);
        }

        int idx2 = busquedaLineal(arreglo, valorAusente);
        int comp2 = comparacionesLineal;
        if (idx2 >= 0) {
            System.out.printf("Valor %d encontrado en índice %d. Comparaciones: %d%n",
                    valorAusente, idx2, comp2);
        } else {
            System.out.printf("Valor %d NO encontrado. Comparaciones: %d%n",
                    valorAusente, comp2);
        }

        System.out.println("\n--- BÚSQUEDA BINARIA ---");
        int idx3 = busquedaBinaria(arreglo, valorPresente);
        int comp3 = comparacionesBinaria;
        if (idx3 >= 0) {
            System.out.printf("Valor %d encontrado en índice %d. Comparaciones: %d%n",
                    valorPresente, idx3, comp3);
        } else {
            System.out.printf("Valor %d NO encontrado. Comparaciones: %d%n",
                    valorPresente, comp3);
        }

        int idx4 = busquedaBinaria(arreglo, valorAusente);
        int comp4 = comparacionesBinaria;
        if (idx4 >= 0) {
            System.out.printf("Valor %d encontrado en índice %d. Comparaciones: %d%n",
                    valorAusente, idx4, comp4);
        } else {
            System.out.printf("Valor %d NO encontrado. Comparaciones: %d%n",
                    valorAusente, comp4);
        }
    }

    // Método solicitado: busca y devuelve índice (o -1)
    public static int busquedaLineal(int[] arr, int valor) {
        comparacionesLineal = 0;
        for (int i = 0; i < arr.length; i++) {
            comparacionesLineal++;
            if (arr[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    // Método solicitado: búsqueda binaria (asume arreglo ordenado)
    public static int busquedaBinaria(int[] arr, int valor) {
        comparacionesBinaria = 0;
        int inicio = 0, fin = arr.length - 1;
        while (inicio <= fin) {
            comparacionesBinaria++;
            int medio = inicio + (fin - inicio) / 2;
            if (arr[medio] == valor) return medio;
            if (arr[medio] < valor) inicio = medio + 1;
            else fin = medio - 1;
        }
        return -1;
    }
}
