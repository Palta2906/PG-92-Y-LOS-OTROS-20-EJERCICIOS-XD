public class CalcularPromedio {
    public static void main(String[] args) {
        double[] notas = {15, 16, 17, 14, 18};
        double sumaNotas = 0;

        for (int i = 0; i < notas.length; i++) {
            sumaNotas += notas[i];
        }

        double promedio = sumaNotas / notas.length;

        System.out.println("Suma de notas: " + sumaNotas);
        System.out.println("Promedio: " + promedio);
    }
}