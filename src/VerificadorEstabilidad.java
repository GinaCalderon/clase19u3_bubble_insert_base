import java.util.Arrays;

public class VerificadorEstabilidad {

    // TODO 4: Ordenar copia de "original" por nota ascendente usando Insertion Sort ESTABLE.
    // Usa condicion estricta (datos[j].getNota() > clave.getNota()) para conservar orden en empates.
    public RegistroNota[] ordenarPorNotaEstable(RegistroNota[] original) {
        return Arrays.copyOf(original, original.length);
    }
}
