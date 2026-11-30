public class SegundoNumeroMayor {
    public static void main(String[] args) {
        int[] numeros = {45, 90, 12, 85, 67, 30};

        int mayor = Integer.MIN_VALUE;
        int segundoMayor = Integer.MIN_VALUE;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                segundoMayor = mayor;
                mayor = numeros[i];
            } else if (numeros[i] > segundoMayor && numeros[i] != mayor) {
                segundoMayor = numeros[i];
            }
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Segundo mayor: " + segundoMayor);
    }
}