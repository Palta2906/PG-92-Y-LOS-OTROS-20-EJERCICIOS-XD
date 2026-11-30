public class ContarImpares {
    public static void main(String[] args) {
        int[] numeros = {2, 7, 10, 13, 24, 5, 8, 19, 30, 42};
        int impares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 != 0) {
                impares++;
            }
        }

        System.out.println("Cantidad de números impares: " + impares);
    }
}