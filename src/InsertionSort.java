import java.util.Arrays;

public class InsertionSort {

    // TODO 2: Implementar Insertion Sort sobre una copia de "original".
    // Toma clave = datos[i] y mientras j >= 0 compara si datos[j] > clave para desplazar a la derecha.
    // Cuenta comparaciones y desplazamientos y retorna MetricasOrdenamiento.
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        return new MetricasOrdenamiento(copia, 0, 0);
    }
}
