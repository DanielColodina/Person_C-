import java.util.HashMap;
import java.util.Map;

public class HashMapTestDSA {

    private static final int TAMANHO = 10_000;

    public static void main(String[] args) {

        Map<Integer, Produto> produtos = new HashMap<>();

        // Preparação: fora do tempo medido.
        for (int id = 1; id <= TAMANHO; id++) {
            produtos.put(id, new Produto(id, "Produto " + id, id * 20.20));
        }

        int encontrados = 0;
        long consultas = 0;

        long inicio = System.nanoTime();

        // Realiza n buscas.
        for (int idBuscado = 1; idBuscado <= TAMANHO; idBuscado++) {

            // Cada get tem custo O(1) em média.
            Produto produto = produtos.get(idBuscado);
            consultas++;

            if (produto != null) {
                encontrados++;
            }
        }

        long fim = System.nanoTime();
        double tempoMs = (fim - inicio) / 1_000_000.0;

        System.out.println("HASHMAP — busca por chave");
        System.out.println("Produtos encontrados: " + encontrados);
        System.out.println("Chamadas ao get: " + consultas);
        System.out.printf("Tempo de execução: %.3f ms%n", tempoMs);
    }
}

