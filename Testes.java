package util;

import estruturas.Fila;
import estruturas.Lista;
import estruturas.Pilha;
import modelos.Atendimento;
import modelos.Cliente;
import modelos.StatusAtendimento;
import modelos.TipoServico;

/** Testes basicos (por console) de cada estrutura implementada. Pode rodar pelo menu ou isolado. */
public class Testes {
    private static int aprovados = 0;
    private static int falhas = 0;

    public static void main(String[] args) {
        executarTodos();
    }

    public static void executarTodos() {
        aprovados = 0;
        falhas = 0;
        testarPilha();
        testarFila();
        testarLista();
        testarArrayEOrdenacao();
        testarRecursao();
        System.out.println("\n=== Resultado: " + aprovados + " aprovados, " + falhas + " falhas ===");
    }

    private static void verificar(String descricao, boolean condicao) {
        if (condicao) aprovados++; else falhas++;
        System.out.println("  [" + (condicao ? "OK" : "FALHA") + "] " + descricao);
    }

    private static Atendimento criar(int codigo, String nome, TipoServico servico, int horario) {
        return new Atendimento(codigo, new Cliente(codigo, nome, "0000"), servico, horario);
    }

    // ---------- Pilha ----------
    private static void testarPilha() {
        System.out.println("\n--- Teste: Pilha ---");
        Pilha<String> p = new Pilha<>(2);
        verificar("pilha nova esta vazia", p.estaVazia());
        verificar("desempilhar pilha vazia devolve null", p.desempilhar() == null);
        verificar("consultarTopo em pilha vazia devolve null", p.consultarTopo() == null);
        p.empilhar("A");
        p.empilhar("B");
        verificar("tamanho 2 apos empilhar A e B", p.tamanho() == 2);
        verificar("pilha cheia recusa novo elemento", !p.empilhar("C"));
        verificar("topo e B (LIFO)", "B".equals(p.consultarTopo()));
        verificar("desempilhar devolve B", "B".equals(p.desempilhar()));
        verificar("depois devolve A", "A".equals(p.desempilhar()));
        verificar("pilha volta a ficar vazia", p.estaVazia());
    }

    // ---------- Fila ----------
    private static void testarFila() {
        System.out.println("\n--- Teste: Fila ---");
        Fila<Integer> f = new Fila<>();
        verificar("fila nova esta vazia", f.estaVazia());
        verificar("desenfileirar fila vazia devolve null", f.desenfileirar() == null);
        f.enfileirar(1);
        f.enfileirar(2);
        f.enfileirar(3);
        verificar("tamanho 3", f.tamanho() == 3);
        verificar("primeiro e 1 (FIFO)", f.primeiro() == 1);
        verificar("desenfileirar devolve 1", f.desenfileirar() == 1);
        f.enfileirarNaFrente(9);
        verificar("enfileirarNaFrente coloca 9 no inicio", f.primeiro() == 9);
        verificar("obterEm(2) e 3", f.obterEm(2) == 3);
        verificar("indice invalido devolve null", f.obterEm(10) == null);
        f.desenfileirar(); f.desenfileirar(); f.desenfileirar();
        verificar("fila esvaziada", f.estaVazia() && f.tamanho() == 0);
    }

    // ---------- Lista ----------
    private static void testarLista() {
        System.out.println("\n--- Teste: Lista ---");
        Lista<Cliente> l = new Lista<>();
        Cliente a = new Cliente(1, "Ana", "1");
        Cliente b = new Cliente(2, "Bia", "2");
        Cliente c = new Cliente(3, "Carla", "3");
        l.adicionar(a);
        l.adicionar(c);
        verificar("tamanho 2 apos adicionar", l.tamanho() == 2);
        verificar("inserirEm(1) coloca Bia no meio", l.inserirEm(1, b) && l.obterEm(1) == b);
        verificar("inserirEm com indice invalido falha", !l.inserirEm(10, b));
        verificar("buscar por codigo encontra Carla", l.buscar(new Cliente(3, "", "")) == c);
        verificar("buscar inexistente devolve null", l.buscar(new Cliente(99, "", "")) == null);
        verificar("indiceDe(Carla) = 2", l.indiceDe(c) == 2);
        verificar("contagem recursiva = 3", l.contarRecursivo() == 3);
        verificar("remover Bia", l.remover(b) && l.tamanho() == 2);
        verificar("remover inexistente devolve false", !l.remover(b));
        verificar("removerEm(0) devolve Ana", l.removerEm(0) == a);
        verificar("removerEm indice invalido devolve null", l.removerEm(5) == null);
        verificar("sobra so Carla", l.tamanho() == 1 && l.obterEm(0) == c);
    }

    // ---------- Array + ordenacao ----------
    private static void testarArrayEOrdenacao() {
        System.out.println("\n--- Teste: Array e ordenacao ---");
        Atendimento[] v = OperacoesArray.criarAgenda(5);
        v[0] = criar(3, "Carla", TipoServico.MANICURE, 500);
        v[1] = criar(1, "Ana", TipoServico.MASSAGEM, 520);
        v[2] = criar(2, "Bia", TipoServico.DEPILACAO, 480);
        int qtd = 3;
        verificar("busca sequencial acha 'bia'", OperacoesArray.buscarPorNome(v, qtd, "bia") == 2);
        verificar("busca sequencial inexistente = -1", OperacoesArray.buscarPorNome(v, qtd, "zzz") == -1);
        Ordenacao.ordenarPorNome(v, qtd);
        verificar("Bubble Sort por nome: Ana, Bia, Carla",
                v[0].getCliente().getNome().equals("Ana") && v[1].getCliente().getNome().equals("Bia")
                        && v[2].getCliente().getNome().equals("Carla"));
        Ordenacao.ordenarPorHorario(v, qtd);
        verificar("Selection Sort por horario: Bia (480) primeiro", v[0].getCliente().getNome().equals("Bia"));
        Ordenacao.ordenarPorCodigo(v, qtd);
        verificar("Insertion Sort por codigo: 1, 2, 3",
                v[0].getCodigo() == 1 && v[1].getCodigo() == 2 && v[2].getCodigo() == 3);
    }

    // ---------- Recursao ----------
    private static void testarRecursao() {
        System.out.println("\n--- Teste: Recursao ---");
        Atendimento[] v = OperacoesArray.criarAgenda(4);
        v[0] = criar(1, "Ana", TipoServico.LIMPEZA_DE_PELE, 480);
        v[1] = criar(2, "Bia", TipoServico.MASSAGEM, 495);
        v[2] = criar(3, "Carla", TipoServico.MANICURE, 510);
        v[0].setStatus(StatusAtendimento.CONCLUIDO);
        v[1].setStatus(StatusAtendimento.CONCLUIDO);
        int qtd = 3;
        verificar("contarPorStatus(CONCLUIDO) = 2", Utilitarios.contarPorStatus(v, qtd, StatusAtendimento.CONCLUIDO) == 2);
        verificar("somaValorPorStatus(CONCLUIDO) = 270.00",
                Math.abs(Utilitarios.somaValorPorStatus(v, qtd, StatusAtendimento.CONCLUIDO) - 270.0) < 0.001);
        verificar("somarDuracaoPorStatus(AGUARDANDO) = 40 min",
                Utilitarios.somarDuracaoPorStatus(v, qtd, StatusAtendimento.AGUARDANDO) == 40);
        verificar("busca binaria recursiva acha codigo 2 na posicao 1",
                Utilitarios.buscaBinariaRecursiva(v, 2, 0, qtd - 1) == 1);
        verificar("busca binaria recursiva: codigo 99 = -1",
                Utilitarios.buscaBinariaRecursiva(v, 99, 0, qtd - 1) == -1);
    }
}
