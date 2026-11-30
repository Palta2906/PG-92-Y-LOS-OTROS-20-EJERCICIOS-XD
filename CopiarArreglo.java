public class CopiarArreglo {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] copiado = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copiado[i] = original[i];
        }

        System.out.println("Arreglo original:");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }

        System.out.println("\n");

        System.out.println("Arreglo copiado:");
        for (int i = 0; i < copiado.length; i++) {
            System.out.print(copiado[i] + " ");
        }
        System.out.println();
    }
}