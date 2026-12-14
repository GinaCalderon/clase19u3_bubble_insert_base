import java.util.Arrays;

public class BubbleSortOptimizado {

    // TODO 1: Implementar Bubble Sort optimizado sobre una copia de "original".
    // Usa bandera boolean huboIntercambio para detener el ciclo externo si no hubo intercambios.
    // Cuenta comparaciones e intercambios y retorna MetricasOrdenamiento.
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        return new MetricasOrdenamiento(copia, 0, 0);
    }
}
