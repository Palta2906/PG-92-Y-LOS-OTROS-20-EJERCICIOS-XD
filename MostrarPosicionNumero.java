import java.util.Scanner;

public class MostrarPosicionNumero {
    public static void main(String[] args) {
        int[] numeros = {4, 12, 19, 25, 31, 48, 53, 60, 67, 74, 81, 88, 92, 96, 105};
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número a buscar: ");
        int buscado = scanner.nextInt();
        int posicion = -1;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                posicion = i;
                break;
            }
        }

        if (posicion != -1) {
            System.out.println("El número se encuentra en la posición " + posicion);
        } else {
            System.out.println("El número no se encuentra en el arreglo.");
        }

        scanner.close();
    }
}