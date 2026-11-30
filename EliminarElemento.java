import java.util.Scanner;

public class EliminarElemento {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        Scanner scanner = new Scanner(System.in);

        System.out.println("Antes:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println("\n");

        System.out.print("Ingresa el número a eliminar: ");
        int eliminar = scanner.nextInt();

        int contadorRestantes = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] != eliminar) {
                contadorRestantes++;
            }
        }

        int[] nuevoArreglo = new int[contadorRestantes];
        int indiceNuevo = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] != eliminar) {
                nuevoArreglo[indiceNuevo] = numeros[i];
                indiceNuevo++;
            }
        }

        System.out.println("\nDespués:");
        for (int i = 0; i < nuevoArreglo.length; i++) {
            System.out.print(nuevoArreglo[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}