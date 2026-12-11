package estruturas;

/**
 * Lista simplesmente encadeada propria (cadastro de clientes).
 * Operacoes: insercao (fim ou posicao), remocao (por valor ou posicao) e busca.
 */
public class Lista<T> {
    private static class No<E> {
        E dado;
        No<E> proximo;
        No(E dado) { this.dado = dado; }
    }

    private No<T> inicio;
    private int tamanho;

    // ---------- insercao ----------

    /** Adiciona ao final da lista. */
    public void adicionar(T elemento) {
        inserirEm(tamanho, elemento);
    }

    /** Insere na posicao indicada (0 = inicio, tamanho = fim). False se o indice for invalido. */
    public boolean inserirEm(int indice, T elemento) {
        if (indice < 0 || indice > tamanho) return false;
        No<T> novo = new No<>(elemento);
        if (indice == 0) {
            novo.proximo = inicio;
            inicio = novo;
        } else {
            No<T> anterior = inicio;
            for (int i = 0; i < indice - 1; i++) anterior = anterior.proximo;
            novo.proximo = anterior.proximo;
            anterior.proximo = novo;
        }
        tamanho++;
        return true;
    }

    // ---------- remocao ----------

    /** Remove a primeira ocorrencia (usa equals); false se nao encontrou. */
    public boolean remover(T alvo) {
        int indice = indiceDe(alvo);
        if (indice == -1) return false;
        removerEm(indice);
        return true;
    }

    /** Remove e devolve o elemento da posicao; null se o indice for invalido. */
    public T removerEm(int indice) {
        if (indice < 0 || indice >= tamanho) return null;
        No<T> removido;
        if (indice == 0) {
            removido = inicio;
            inicio = inicio.proximo;
        } else {
            No<T> anterior = inicio;
            for (int i = 0; i < indice - 1; i++) anterior = anterior.proximo;
            removido = anterior.proximo;
            anterior.proximo = removido.proximo;
        }
        tamanho--;
        return removido.dado;
    }

    // ---------- busca ----------

    /** Devolve o elemento igual ao alvo (usa equals); null se nao existe. */
    public T buscar(T alvo) {
        int indice = indiceDe(alvo);
        return indice == -1 ? null : obterEm(indice);
    }

    /** Posicao da primeira ocorrencia do alvo; -1 se nao existe. */
    public int indiceDe(T alvo) {
        No<T> atual = inicio;
        int posicao = 0;
        while (atual != null) {
            if (atual.dado.equals(alvo)) return posicao;
            atual = atual.proximo;
            posicao++;
        }
        return -1;
    }

    /** Elemento na posicao indicada; null se o indice for invalido. */
    public T obterEm(int indice) {
        if (indice < 0 || indice >= tamanho) return null;
        No<T> atual = inicio;
        for (int i = 0; i < indice; i++) atual = atual.proximo;
        return atual.dado;
    }

    // ---------- percurso ----------

    /** Percorre a lista e imprime cada elemento. */
    public void listar() {
        if (tamanho == 0) {
            System.out.println("(lista vazia)");
            return;
        }
        No<T> atual = inicio;
        while (atual != null) {
            System.out.println(" - " + atual.dado);
            atual = atual.proximo;
        }
    }

    // ---------- recursao sobre a estrutura ----------

    /** Conta os nos de forma recursiva (conferencia do atributo tamanho). */
    public int contarRecursivo() {
        return contarRecursivo(inicio);
    }

    private int contarRecursivo(No<T> no) {
        if (no == null) return 0;                 // caso base: fim da lista
        return 1 + contarRecursivo(no.proximo);   // caso recursivo
    }

    public boolean estaVazia() { return tamanho == 0; }
    public int tamanho() { return tamanho; }
}
