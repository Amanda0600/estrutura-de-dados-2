package servico;

import estruturas.Fila;
import estruturas.Lista;
import estruturas.Pilha;
import modelos.Atendimento;
import modelos.Cliente;
import modelos.StatusAtendimento;
import modelos.TipoServico;
import util.OperacoesArray;
import util.Ordenacao;
import util.Utilitarios;

/**
 * Regras de negocio da clinica. Reune as estruturas (array, fila, pilha, lista)
 * e NAO imprime nada: quem interage com o usuario e o Main.
 */
public class Clinica {
    public static final int CAPACIDADE = 30;

    private final Atendimento[] agenda = OperacoesArray.criarAgenda(CAPACIDADE);
    private int qtdAgenda = 0;
    private final Fila<Atendimento> filaEspera = new Fila<>();
    private final Pilha<Atendimento> historico = new Pilha<>(CAPACIDADE);
    private final Lista<Cliente> cadastro = new Lista<>();
    private Atendimento atendimentoAtual = null;

    private int proximoCodigoCliente = 1;
    private int proximoCodigoAtendimento = 1;
    private int relogio = 8 * 60; // horario simulado de chegada (comeca 08:00)

    // ---------- consultas de estado ----------

    public boolean agendaCheia() { return qtdAgenda >= agenda.length; }
    public boolean temAtendimentoEmAndamento() { return atendimentoAtual != null; }
    public Atendimento getAtendimentoAtual() { return atendimentoAtual; }
    public Atendimento[] getAgenda() { return agenda; }
    public int getQtdAgenda() { return qtdAgenda; }
    public Fila<Atendimento> getFilaEspera() { return filaEspera; }
    public Pilha<Atendimento> getHistorico() { return historico; }
    public Lista<Cliente> getCadastro() { return cadastro; }

    // ---------- fluxo de atendimento ----------

    /** Cadastra o cliente, cria o atendimento, guarda na agenda e entra na fila. Null se a agenda estiver cheia. */
    public Atendimento registrarChegada(String nome, String telefone, TipoServico servico) {
        if (agendaCheia()) return null;
        Cliente cliente = new Cliente(proximoCodigoCliente++, nome, telefone);
        cadastro.adicionar(cliente);
        Atendimento atendimento = new Atendimento(proximoCodigoAtendimento++, cliente, servico, relogio);
        relogio += 15;
        agenda[qtdAgenda++] = atendimento;
        filaEspera.enfileirar(atendimento);
        return atendimento;
    }

    /** Chama o primeiro da fila. Null se ja ha atendimento em andamento ou a fila esta vazia. */
    public Atendimento chamarProximo() {
        if (temAtendimentoEmAndamento() || filaEspera.estaVazia()) return null;
        atendimentoAtual = filaEspera.desenfileirar();
        atendimentoAtual.setStatus(StatusAtendimento.EM_ATENDIMENTO);
        return atendimentoAtual;
    }

    /** Conclui o atendimento atual e o empilha no historico. Null se nao ha atendimento ou o historico esta cheio. */
    public Atendimento concluirAtendimentoAtual() {
        if (atendimentoAtual == null || historico.estaCheia()) return null;
        Atendimento concluido = atendimentoAtual;
        concluido.setStatus(StatusAtendimento.CONCLUIDO);
        historico.empilhar(concluido);
        atendimentoAtual = null;
        return concluido;
    }

    /** Cancela o atendimento atual. Null se nao ha atendimento em andamento. */
    public Atendimento cancelarAtendimentoAtual() {
        if (atendimentoAtual == null) return null;
        Atendimento cancelado = atendimentoAtual;
        cancelado.setStatus(StatusAtendimento.CANCELADO);
        atendimentoAtual = null;
        return cancelado;
    }

    /** Desfaz o ultimo concluido (desempilha) e o devolve ao inicio da fila. Null se o historico estiver vazio. */
    public Atendimento desfazerUltimoAtendimento() {
        Atendimento ultimo = historico.desempilhar();
        if (ultimo == null) return null;
        ultimo.setStatus(StatusAtendimento.AGUARDANDO);
        filaEspera.enfileirarNaFrente(ultimo);
        return ultimo;
    }

    // ---------- buscas ----------

    /** Busca sequencial por nome (parcial) na agenda. */
    public Atendimento buscarAtendimentoPorNome(String nome) {
        int indice = OperacoesArray.buscarPorNome(agenda, qtdAgenda, nome);
        return indice == -1 ? null : agenda[indice];
    }

    /** Ordena por codigo (pre-requisito) e faz busca binaria recursiva. */
    public Atendimento buscarAtendimentoPorCodigo(int codigo) {
        Ordenacao.ordenarPorCodigo(agenda, qtdAgenda);
        int indice = Utilitarios.buscaBinariaRecursiva(agenda, codigo, 0, qtdAgenda - 1);
        return indice == -1 ? null : agenda[indice];
    }

    /** Busca na Lista de cadastro pelo codigo do cliente. */
    public Cliente buscarClienteCadastrado(int codigo) {
        return cadastro.buscar(new Cliente(codigo, "", ""));
    }

    /** Remove da Lista de cadastro o cliente com o codigo informado. */
    public boolean removerClienteDoCadastro(int codigo) {
        return cadastro.remover(new Cliente(codigo, "", ""));
    }

    // ---------- ordenacao ----------

    /** 1 = nome (Bubble), 2 = horario (Selection), 3 = codigo (Insertion). False se o criterio for invalido. */
    public boolean ordenarAgenda(int criterio) {
        switch (criterio) {
            case 1: Ordenacao.ordenarPorNome(agenda, qtdAgenda); return true;
            case 2: Ordenacao.ordenarPorHorario(agenda, qtdAgenda); return true;
            case 3: Ordenacao.ordenarPorCodigo(agenda, qtdAgenda); return true;
            default: return false;
        }
    }

    // ---------- relatorio (recursivo) ----------

    public int contarPorStatus(StatusAtendimento status) {
        return Utilitarios.contarPorStatus(agenda, qtdAgenda, status);
    }

    public double faturamentoConcluidos() {
        return Utilitarios.somaValorPorStatus(agenda, qtdAgenda, StatusAtendimento.CONCLUIDO);
    }

    public int tempoEstimadoEsperaMinutos() {
        return Utilitarios.somarDuracaoPorStatus(agenda, qtdAgenda, StatusAtendimento.AGUARDANDO);
    }
}
