public class ContarPositivosNegativos {
    public static void main(String[] args) {
        int[] numeros = {12, -5, 8, 23, -14, 4, 19, -2, 7, 31};
        int positivos = 0;
        int negativos = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > 0) {
                positivos++;
            } else if (numeros[i] < 0) {
                negativos++;
            }
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
    }
}