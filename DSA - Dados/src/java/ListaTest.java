import java.util.ArrayList;
import java.util.List;

public class ListaTest {

    //Constante
    // "-" é para Facil leitura
    private static final int TAMANHO = 10_000;

    public static void main(String[] args) {

        /*Criamos uma lista que armazena objetos do tipo Produto.
        List define
        o contrato da lista, e ArrayList é
        a implementação que estamos utilizando.*/
        List<Produto> produtos = new ArrayList<>();

        // Preparação: fora do tempo medido.
        /*O laço cria um produto para cada ID,
        de 1 até 10 mil, e adiciona esse produto à lista.”*/
        for (int id = 1; id <= TAMANHO; id++) {
            produtos.add(new Produto(id, "Produto " + id, id * 20.20));
        }

        int encontrados = 0;
        long comparacoes = 0;

        long inicio = System.nanoTime();

        // Realiza n buscas.
        for (int idBuscado = 1; idBuscado <= TAMANHO; idBuscado++) {

            // Cada busca percorre a lista até encontrar o produto.
            for (Produto produto : produtos) {
                comparacoes++;

                if (produto.getId().equals(idBuscado)) {
                    encontrados++;
                    break;
                }
            }
        }

        long fim = System.nanoTime();
        double tempoMs = (fim - inicio) / 1_000_000.0;

        System.out.println("LISTA — busca sequencial");
        System.out.println("Produtos encontrados: " + encontrados);
        System.out.println("Comparações de ID: " + comparacoes);
        System.out.printf("Tempo de execução: %.3f ms%n", tempoMs);
    }
}