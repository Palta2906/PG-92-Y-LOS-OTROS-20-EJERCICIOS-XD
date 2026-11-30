public class UnirArreglos {
    public static void main(String[] args) {
        int[] arreglo1 = {5, 10, 15, 20, 25};
        int[] arreglo2 = {30, 35, 40, 45, 50};
        int[] unido = new int[arreglo1.length + arreglo2.length];

        for (int i = 0; i < arreglo1.length; i++) {
            unido[i] = arreglo1[i];
        }

        for (int i = 0; i < arreglo2.length; i++) {
            unido[arreglo1.length + i] = arreglo2[i];
        }

        for (int i = 0; i < unido.length; i++) {
            System.out.print(unido[i] + " ");
        }
        System.out.println();
    }
}