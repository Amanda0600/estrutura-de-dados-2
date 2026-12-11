package util;

import modelos.Atendimento;

/** Operacoes basicas com array de atendimentos (criacao, percurso e busca). */
public class OperacoesArray {

    /** Cria o array de tamanho fixo. A quantidade preenchida e controlada por quem usa. */
    public static Atendimento[] criarAgenda(int capacidade) {
        return new Atendimento[capacidade];
    }

    /** Percurso: imprime os 'quantidade' primeiros elementos. */
    public static void percorrer(Atendimento[] vetor, int quantidade) {
        if (quantidade == 0) {
            System.out.println("(agenda vazia)");
            return;
        }
        for (int i = 0; i < quantidade; i++) {
            System.out.println(" [" + i + "] " + vetor[i]);
        }
    }

    /** Busca sequencial por nome (parcial, sem diferenciar maiusculas). Retorna o indice ou -1. */
    public static int buscarPorNome(Atendimento[] vetor, int quantidade, String nome) {
        String procurado = nome.toLowerCase();
        for (int i = 0; i < quantidade; i++) {
            if (vetor[i].getCliente().getNome().toLowerCase().contains(procurado)) {
                return i;
            }
        }
        return -1;
    }
}
