#include <stdio.h>
#include <stdlib.h>
#include <string.h>

/* ========== Parte 1: array dinamico (malloc / realloc / free) ========== */

typedef struct {
    int codigo;
    char cliente[40];
    char servico[30];
    float valor;
} Atendimento;

typedef struct {
    Atendimento *dados;
    int quantidade;
    int capacidade;
} ListaAtendimentos;

static int iniciarLista(ListaAtendimentos *l, int capacidadeInicial) {
    l->dados = (Atendimento *)malloc(capacidadeInicial * sizeof(Atendimento));
    if (l->dados == NULL) return 0;
    l->quantidade = 0;
    l->capacidade = capacidadeInicial;
    return 1;
}

/* Dobra a capacidade com realloc quando a lista enche. */
static int adicionarAtendimento(ListaAtendimentos *l, Atendimento a) {
    if (l->quantidade == l->capacidade) {
        int novaCapacidade = l->capacidade * 2;
        Atendimento *novo = (Atendimento *)realloc(l->dados, novaCapacidade * sizeof(Atendimento));
        if (novo == NULL) return 0;   /* a lista antiga continua valida */
        l->dados = novo;
        l->capacidade = novaCapacidade;
        printf("  (lista ampliada para %d posicoes)\n", novaCapacidade);
    }
    l->dados[l->quantidade++] = a;
    return 1;
}

/* Remove o ultimo e encolhe a memoria com realloc. */
static int removerUltimo(ListaAtendimentos *l) {
    if (l->quantidade == 0) return 0;
    l->quantidade--;
    if (l->quantidade > 0) {
        Atendimento *novo = (Atendimento *)realloc(l->dados, l->quantidade * sizeof(Atendimento));
        if (novo != NULL) {
            l->dados = novo;
            l->capacidade = l->quantidade;
        }
    }
    return 1;
}

static void listarAtendimentos(const ListaAtendimentos *l) {
    printf("  Atendimentos: %d (capacidade %d)\n", l->quantidade, l->capacidade);
    for (int i = 0; i < l->quantidade; i++) {
        printf("   #%d %s - %s - R$ %.2f\n", l->dados[i].codigo, l->dados[i].cliente,
               l->dados[i].servico, l->dados[i].valor);
    }
}

static void demonstrarArrayDinamico(void) {
    printf("\n[1] Array dinamico com malloc/realloc/free\n");
    ListaAtendimentos lista;
    if (!iniciarLista(&lista, 2)) {
        printf("Falha ao alocar memoria.\n");
        return;
    }

    Atendimento exemplos[5] = {
        {1, "Maria", "Limpeza de pele", 120.0f},
        {2, "Ana", "Massagem", 150.0f},
        {3, "Bruno", "Depilacao", 80.0f},
        {4, "Carla", "Manicure", 45.0f},
        {5, "Diego", "Drenagem", 130.0f}
    };
    for (int i = 0; i < 5; i++) {
        if (!adicionarAtendimento(&lista, exemplos[i])) {
            printf("Falha ao ampliar a lista.\n");
            break;
        }
    }
    listarAtendimentos(&lista);

    removerUltimo(&lista);
    printf("Apos remover o ultimo:\n");
    listarAtendimentos(&lista);

    free(lista.dados);
    lista.dados = NULL;
    printf("Memoria do array liberada com free().\n");
}

/* ========== Parte 2: lista encadeada / fila de clientes ========== */

typedef struct No {
    int codigo;
    char nome[40];
    struct No *proximo;
} No;

typedef struct {
    No *inicio;
    No *fim;
    int tamanho;
} FilaClientes;

static void iniciarFila(FilaClientes *f) {
    f->inicio = NULL;
    f->fim = NULL;
    f->tamanho = 0;
}

/* Enfileirar: aloca um no com malloc e liga no fim. */
static int enfileirar(FilaClientes *f, int codigo, const char *nome) {
    No *novo = (No *)malloc(sizeof(No));
    if (novo == NULL) return 0;
    novo->codigo = codigo;
    strncpy(novo->nome, nome, sizeof(novo->nome) - 1);
    novo->nome[sizeof(novo->nome) - 1] = '\0';
    novo->proximo = NULL;
    if (f->fim == NULL) {
        f->inicio = novo;
    } else {
        f->fim->proximo = novo;
    }
    f->fim = novo;
    f->tamanho++;
    return 1;
}

/* Desenfileirar: devolve 1 e preenche o cliente; libera o no com free. */
static int desenfileirar(FilaClientes *f, int *codigo, char *nome, size_t tamNome) {
    if (f->inicio == NULL) return 0;
    No *remover = f->inicio;
    *codigo = remover->codigo;
    strncpy(nome, remover->nome, tamNome - 1);
    nome[tamNome - 1] = '\0';
    f->inicio = remover->proximo;
    if (f->inicio == NULL) f->fim = NULL;
    free(remover);
    f->tamanho--;
    return 1;
}

static No *buscarCliente(const FilaClientes *f, int codigo) {
    for (No *atual = f->inicio; atual != NULL; atual = atual->proximo) {
        if (atual->codigo == codigo) return atual;
    }
    return NULL;
}

static void listarFila(const FilaClientes *f) {
    printf("  Fila (%d):", f->tamanho);
    if (f->inicio == NULL) printf(" vazia");
    for (No *atual = f->inicio; atual != NULL; atual = atual->proximo) {
        printf(" [%d-%s]", atual->codigo, atual->nome);
    }
    printf("\n");
}

/* Libera todos os nos restantes (evita vazamento de memoria). */
static int liberarFila(FilaClientes *f) {
    int liberados = 0;
    No *atual = f->inicio;
    while (atual != NULL) {
        No *proximo = atual->proximo;
        free(atual);
        atual = proximo;
        liberados++;
    }
    iniciarFila(f);
    return liberados;
}

static void demonstrarFilaEncadeada(void) {
    printf("\n[2] Fila (lista encadeada) com malloc/free\n");
    FilaClientes fila;
    iniciarFila(&fila);

    enfileirar(&fila, 1, "Maria");
    enfileirar(&fila, 2, "Ana");
    enfileirar(&fila, 3, "Bruno");
    enfileirar(&fila, 4, "Carla");
    listarFila(&fila);

    int codigo;
    char nome[40];
    if (desenfileirar(&fila, &codigo, nome, sizeof(nome))) {
        printf("  Chamando: #%d %s\n", codigo, nome);
    }
    listarFila(&fila);

    No *achado = buscarCliente(&fila, 3);
    printf("  Busca codigo 3: %s\n", achado ? achado->nome : "nao encontrado");
    achado = buscarCliente(&fila, 99);
    printf("  Busca codigo 99: %s\n", achado ? achado->nome : "nao encontrado");

    int liberados = liberarFila(&fila);
    printf("  Nos restantes liberados com free(): %d\n", liberados);
    listarFila(&fila);
}

void demonstrarAlocacaoDinamica(void) {
    printf("\n--- Alocacao dinamica ---");
    demonstrarArrayDinamico();
    demonstrarFilaEncadeada();
}
