package estruturas;

/**
 * Fila (FIFO) propria, com nos encadeados.
 * Quem entra primeiro sai primeiro; guarda referencia para inicio e fim.
 */
public class Fila<T> {
    private static class No<E> {
        E dado;
        No<E> proximo;
        No(E dado) { this.dado = dado; }
    }

    private No<T> inicio;
    private No<T> fim;
    private int tamanho;

    /** Insere no fim da fila. */
    public void enfileirar(T elemento) {
        No<T> novo = new No<>(elemento);
        if (estaVazia()) {
            inicio = novo;
        } else {
            fim.proximo = novo;
        }
        fim = novo;
        tamanho++;
    }

    /** Insere no inicio (usado para devolver ao topo da fila um atendimento desfeito). */
    public void enfileirarNaFrente(T elemento) {
        No<T> novo = new No<>(elemento);
        novo.proximo = inicio;
        inicio = novo;
        if (fim == null) fim = novo;
        tamanho++;
    }

    /** Remove e devolve o primeiro; null se vazia. */
    public T desenfileirar() {
        if (estaVazia()) return null;
        T dado = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        tamanho--;
        return dado;
    }

    /** Devolve o primeiro sem remover; null se vazia. */
    public T primeiro() {
        return estaVazia() ? null : inicio.dado;
    }

    /** Devolve o elemento na posicao (0 = primeiro); null se indice invalido. */
    public T obterEm(int indice) {
        if (indice < 0 || indice >= tamanho) return null;
        No<T> atual = inicio;
        for (int i = 0; i < indice; i++) atual = atual.proximo;
        return atual.dado;
    }

    public boolean estaVazia() { return tamanho == 0; }
    public int tamanho() { return tamanho; }
}
