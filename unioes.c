#include <stdio.h>
#include <string.h>

/* ========== Cenario 1: forma de pagamento ========== */

typedef enum { DINHEIRO, CARTAO, PIX } TipoPagamento;

/* Union: todos os campos dividem o mesmo espaco; so um vale por vez. */
typedef union {
    float valorDinheiro;
    char codigoCartao[20];
    char chavePix[40];
} DadosPagamento;

typedef struct {
    int codigoAtendimento;
    TipoPagamento tipo;      /* "etiqueta" que diz qual campo da union esta em uso */
    DadosPagamento dados;
} Pagamento;

static void exibirPagamento(const Pagamento *p) {
    printf("  Atendimento #%d - ", p->codigoAtendimento);
    switch (p->tipo) {
        case DINHEIRO: printf("Dinheiro: R$ %.2f\n", p->dados.valorDinheiro); break;
        case CARTAO:   printf("Cartao: %s\n", p->dados.codigoCartao); break;
        case PIX:      printf("Pix: %s\n", p->dados.chavePix); break;
    }
}

static void demonstrarPagamentos(void) {
    printf("\n[1] Pagamento (union dentro de struct)\n");
    Pagamento pagamentos[3];

    pagamentos[0].codigoAtendimento = 1;
    pagamentos[0].tipo = DINHEIRO;
    pagamentos[0].dados.valorDinheiro = 120.0f;

    pagamentos[1].codigoAtendimento = 2;
    pagamentos[1].tipo = CARTAO;
    strcpy(pagamentos[1].dados.codigoCartao, "**** 4321");

    pagamentos[2].codigoAtendimento = 3;
    pagamentos[2].tipo = PIX;
    strcpy(pagamentos[2].dados.chavePix, "clinica@email.com");

    for (int i = 0; i < 3; i++) exibirPagamento(&pagamentos[i]);

    printf("  sizeof(DadosPagamento) = %zu bytes (o maior campo, nao a soma)\n",
           sizeof(DadosPagamento));
}

/* ========== Cenario 2: desconto percentual OU valor fixo ========== */

typedef enum { PERCENTUAL, VALOR_FIXO } TipoDesconto;

typedef struct {
    TipoDesconto tipo;
    union {
        int percentual;      /* ex.: 10 = 10% */
        float valorFixo;     /* ex.: 20.00 reais */
    } valor;
} Desconto;

static float aplicarDesconto(float preco, const Desconto *d) {
    if (d->tipo == PERCENTUAL) return preco - preco * d->valor.percentual / 100.0f;
    return preco - d->valor.valorFixo;
}

static void demonstrarDescontos(void) {
    printf("\n[2] Desconto (percentual ou valor fixo)\n");
    float preco = 150.0f;
    Desconto promocao = { PERCENTUAL, { .percentual = 10 } };
    Desconto cupom = { VALOR_FIXO, { .valorFixo = 20.0f } };

    printf("  Massagem R$ %.2f com 10%% -> R$ %.2f\n", preco, aplicarDesconto(preco, &promocao));
    printf("  Massagem R$ %.2f com cupom de R$ 20 -> R$ %.2f\n", preco, aplicarDesconto(preco, &cupom));
}

/* ========== Cenario 3: memoria compartilhada ========== */

static void demonstrarMemoriaCompartilhada(void) {
    printf("\n[3] Memoria compartilhada\n");
    DadosPagamento d;
    d.valorDinheiro = 99.9f;
    printf("  Gravou valorDinheiro = %.1f\n", d.valorDinheiro);
    strcpy(d.chavePix, "11999990000");
    printf("  Gravou chavePix = %s\n", d.chavePix);
    printf("  Agora valorDinheiro nao e mais confiavel (o texto sobrescreveu a memoria).\n");
}

void demonstrarUnioes(void) {
    printf("\n--- Unioes ---");
    demonstrarPagamentos();
    demonstrarDescontos();
    demonstrarMemoriaCompartilhada();
}
