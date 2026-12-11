package util;

import modelos.Atendimento;
import modelos.StatusAtendimento;

/** Metodos recursivos usados nos relatorios e buscas. */
public class Utilitarios {

    /** Soma recursiva do valor dos atendimentos com o status informado (considera os n primeiros). */
    public static double somaValorPorStatus(Atendimento[] v, int n, StatusAtendimento status) {
        if (n == 0) return 0;                                   // caso base
        double atual = (v[n - 1].getStatus() == status) ? v[n - 1].getValor() : 0;
        return atual + somaValorPorStatus(v, n - 1, status);    // caso recursivo
    }

    /** Contagem recursiva de atendimentos com o status informado. */
    public static int contarPorStatus(Atendimento[] v, int n, StatusAtendimento status) {
        if (n == 0) return 0;
        int atual = (v[n - 1].getStatus() == status) ? 1 : 0;
        return atual + contarPorStatus(v, n - 1, status);
    }

    /** Busca binaria recursiva por codigo (o array precisa estar ordenado por codigo). Retorna indice ou -1. */
    public static int buscaBinariaRecursiva(Atendimento[] v, int codigo, int inicio, int fim) {
        if (inicio > fim) return -1;                            // nao encontrado
        int meio = (inicio + fim) / 2;
        if (v[meio].getCodigo() == codigo) return meio;
        if (codigo < v[meio].getCodigo()) {
            return buscaBinariaRecursiva(v, codigo, inicio, meio - 1);
        }
        return buscaBinariaRecursiva(v, codigo, meio + 1, fim);
    }

    /** Soma recursiva da duracao (min) dos servicos com o status informado: tempo estimado de espera. */
    public static int somarDuracaoPorStatus(Atendimento[] v, int n, StatusAtendimento status) {
        if (n == 0) return 0;
        int atual = (v[n - 1].getStatus() == status) ? v[n - 1].getServico().getDuracaoMinutos() : 0;
        return atual + somarDuracaoPorStatus(v, n - 1, status);
    }
}
