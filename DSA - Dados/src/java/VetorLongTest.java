import java.sql.SQLOutput;

public class VetorLongTest {
//O(n²) = 2840ms
//N define a entrada ou seja  tamanho,
// o BIG o
// como o trabalho do algoritmo cresce conforme essa entrada aumenta.
// Não é uma medida de tempo em milissegundos.
    private static final int TAMANHO = 100000;

    public static void main(String []args) {
        long[] array = new long[TAMANHO];

        Long startTime = System.currentTimeMillis();

        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                array[i] += j;
            }
        }

        long endTime = System.currentTimeMillis();

        System.out.println("Tempo execução: " +(endTime - startTime)+ "ms");
    }
}
