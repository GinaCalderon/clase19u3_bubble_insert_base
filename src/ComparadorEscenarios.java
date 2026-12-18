public class ComparadorEscenarios {

    // TODO 3: Ejecutar bubble.ordenar(datos) e insertion.ordenar(datos) e imprimir
    // en dos lineas
    // nombre, resultado, comparaciones y movimientos de cada algoritmo.
    public void comparar(String nombreEscenario, int[] datos, BubbleSortOptimizado bubble, InsertionSort insertion) {
        MetricasOrdenamiento resultadoBubble = bubble.ordenar(datos);
        MetricasOrdenamiento resultadoInsertion = insertion.ordenar(datos);

        System.out.printf(
                "%s - Bubble Sort Optimizado: %s | Comparaciones: %d | Movimientos: %d%n",
                nombreEscenario,
                resultadoBubble.resumenDatos(),
                resultadoBubble.getComparaciones(),
                resultadoBubble.getMovimientos());

        System.out.printf(
                "%s - Insertion Sort: %s | Comparaciones: %d | Movimientos: %d%n",
                nombreEscenario,
                resultadoInsertion.resumenDatos(),
                resultadoInsertion.getComparaciones(),
                resultadoInsertion.getMovimientos());
    }
}
