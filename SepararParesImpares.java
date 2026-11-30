public class SepararParesImpares {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};

        int cantPares = 0;
        int cantImpares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                cantPares++;
            } else {
                cantImpares++;
            }
        }

        int[] pares = new int[cantPares];
        int[] impares = new int[cantImpares];

        int idxPar = 0;
        int idxImpar = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                pares[idxPar] = numeros[i];
                idxPar++;
            } else {
                impares[idxImpar] = numeros[i];
                idxImpar++;
            }
        }

        System.out.println("Números pares:");
        for (int i = 0; i < pares.length; i++) {
            System.out.print(pares[i] + " ");
        }

        System.out.println("\n");

        System.out.println("Números impares:");
        for (int i = 0; i < impares.length; i++) {
            System.out.print(impares[i] + " ");
        }
        System.out.println();
    }
}