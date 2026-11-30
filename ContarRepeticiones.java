import java.util.Scanner;

public class ContarRepeticiones {
    public static void main(String[] args) {
        int[] numeros = {3, 8, 5, 8, 12, 8, 2, 8, 7, 3};
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número para contar sus repeticiones: ");
        int objetivo = scanner.nextInt();
        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == objetivo) {
                contador++;
            }
        }

        System.out.println("El número " + objetivo + " aparece " + contador + " veces.");

        scanner.close();
    }
}