package estruturas;

/**
 * Pilha (LIFO) propria, baseada em array de tamanho fixo.
 * O ultimo elemento empilhado e o primeiro a ser desempilhado.
 */
public class Pilha<T> {
    private final Object[] dados;
    private int topo; // indice do topo; -1 = pilha vazia

    public Pilha(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser maior que zero.");
        }
        this.dados = new Object[capacidade];
        this.topo = -1;
    }

    /** Empilha; devolve false se a pilha estiver cheia. */
    public boolean empilhar(T elemento) {
        if (estaCheia()) return false;
        dados[++topo] = elemento;
        return true;
    }

    /** Remove e devolve o topo; devolve null se a pilha estiver vazia. */
    @SuppressWarnings("unchecked")
    public T desempilhar() {
        if (estaVazia()) return null;
        T elemento = (T) dados[topo];
        dados[topo--] = null;
        return elemento;
    }

    /** Devolve o topo sem remover; null se vazia. */
    @SuppressWarnings("unchecked")
    public T consultarTopo() {
        return estaVazia() ? null : (T) dados[topo];
    }

    /** Consulta o elemento na posicao indicada (0 = base). Usado para listar sem desempilhar. */
    @SuppressWarnings("unchecked")
    public T obterEm(int indice) {
        if (indice < 0 || indice > topo) return null;
        return (T) dados[indice];
    }

    public boolean estaVazia() { return topo == -1; }
    public boolean estaCheia() { return topo == dados.length - 1; }
    public int tamanho() { return topo + 1; }
}
