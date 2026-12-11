#include <stdio.h>
#include <string.h>

/* Cliente da clinica (tipo estruturado definido neste arquivo). */
typedef struct {
    int codigo;
    char nome[40];
    float pontos;
} Cliente;

/* 1) Passagem por referencia: altera a variavel original. */
static void aplicarDesconto(float *valor, float percentual) {
    *valor = *valor - (*valor * percentual / 100.0f);
}

/* 2) Troca dois inteiros (ex.: posicoes na fila) usando ponteiros. */
static void trocarPosicoes(int *a, int *b) {
    int aux = *a;
    *a = *b;
    *b = aux;
}

/* 3) Manipula uma struct pelo ponteiro (operador ->). */
static void renomearCliente(Cliente *c, const char *novoNome) {
    strncpy(c->nome, novoNome, sizeof(c->nome) - 1);
    c->nome[sizeof(c->nome) - 1] = '\0';
}

static void darBonus(Cliente *c, float pontos) {
    c->pontos += pontos;
}

/* 4) Aritmetica de ponteiros: percorre o array com (inicio + i). */
static void listarClientes(const Cliente *inicio, int quantidade) {
    for (int i = 0; i < quantidade; i++) {
        const Cliente *atual = inicio + i;
        printf("  [%d] %-6s pontos=%.1f  endereco=%p\n",
               atual->codigo, atual->nome, atual->pontos, (const void *)atual);
    }
}

/* 5) Ponteiro para ponteiro: troca qual cliente esta "em atendimento". */
static void trocarClienteAtual(Cliente **atual, Cliente *novo) {
    *atual = novo;
}

/* 6) Ponteiro para char: conta caracteres andando pela string. */
static int contarCaracteres(const char *texto) {
    int n = 0;
    while (*texto != '\0') {
        n++;
        texto++;
    }
    return n;
}

void demonstrarPonteiros(void) {
    printf("\n--- Ponteiros ---\n");

    /* variaveis simples */
    float preco = 150.0f;
    printf("Preco da massagem: R$ %.2f\n", preco);
    aplicarDesconto(&preco, 10.0f);
    printf("Apos 10%% de desconto (por referencia): R$ %.2f\n", preco);

    int posicaoA = 1, posicaoB = 3;
    printf("Antes da troca: A=%d B=%d\n", posicaoA, posicaoB);
    trocarPosicoes(&posicaoA, &posicaoB);
    printf("Depois da troca: A=%d B=%d\n", posicaoA, posicaoB);

    /* estruturas via ponteiro */
    Cliente clientes[3] = {
        {1, "Maria", 10.0f},
        {2, "Ana", 25.5f},
        {3, "Bruno", 5.0f}
    };
    printf("Clientes (aritmetica de ponteiros):\n");
    listarClientes(clientes, 3);

    renomearCliente(&clientes[1], "Ana Paula");
    darBonus(clientes + 1, 4.5f);
    printf("Ana apos alteracao via ponteiro: %s, %.1f pontos\n",
           clientes[1].nome, clientes[1].pontos);

    /* ponteiro para ponteiro */
    Cliente *atual = &clientes[0];
    printf("Em atendimento: %s\n", atual->nome);
    trocarClienteAtual(&atual, &clientes[2]);
    printf("Apos trocarClienteAtual: %s\n", atual->nome);

    /* ponteiro para char */
    printf("A string \"%s\" tem %d caracteres.\n", clientes[1].nome, contarCaracteres(clientes[1].nome));
}
