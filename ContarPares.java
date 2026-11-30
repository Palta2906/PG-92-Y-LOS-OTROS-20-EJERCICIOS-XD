public class ContarPares {
    public static void main(String[] args) {
        int[] numeros = {2, 7, 10, 13, 24, 5, 8, 19, 30, 42};
        int pares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                pares++;
            }
        }

        System.out.println("Cantidad de números pares: " + pares);
    }
}