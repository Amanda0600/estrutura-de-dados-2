package util;

import modelos.Atendimento;

/** Ordenacoes simples implementadas manualmente (sem Arrays.sort). */
public class Ordenacao {

    private static void trocar(Atendimento[] v, int i, int j) {
        Atendimento aux = v[i];
        v[i] = v[j];
        v[j] = aux;
    }

    /** Bubble Sort por nome do cliente. */
    public static void ordenarPorNome(Atendimento[] v, int qtd) {
        for (int i = 0; i < qtd - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < qtd - 1 - i; j++) {
                String a = v[j].getCliente().getNome();
                String b = v[j + 1].getCliente().getNome();
                if (a.compareToIgnoreCase(b) > 0) {
                    trocar(v, j, j + 1);
                    trocou = true;
                }
            }
            if (!trocou) break; // ja ordenado
        }
    }

    /** Selection Sort por horario de chegada. */
    public static void ordenarPorHorario(Atendimento[] v, int qtd) {
        for (int i = 0; i < qtd - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < qtd; j++) {
                if (v[j].getHorarioChegada() < v[menor].getHorarioChegada()) menor = j;
            }
            if (menor != i) trocar(v, i, menor);
        }
    }

    /** Insertion Sort por codigo do atendimento (necessario para a busca binaria). */
    public static void ordenarPorCodigo(Atendimento[] v, int qtd) {
        for (int i = 1; i < qtd; i++) {
            Atendimento chave = v[i];
            int j = i - 1;
            while (j >= 0 && v[j].getCodigo() > chave.getCodigo()) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = chave;
        }
    }
}
