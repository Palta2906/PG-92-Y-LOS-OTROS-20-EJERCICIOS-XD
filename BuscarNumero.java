import java.util.Scanner;

public class BuscarNumero {
    public static void main(String[] args) {
        int[] numeros = {4, 11, 18, 25, 32, 47, 53, 68, 79, 90};
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número a buscar: ");
        int buscado = scanner.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Número encontrado");
        } else {
            System.out.println("Número no encontrado");
        }

        scanner.close();
    }
}