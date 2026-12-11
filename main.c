#include <stdio.h>

/* Prototipos das demonstracoes (definidas nos outros arquivos .c). */
void demonstrarPonteiros(void);
void demonstrarAlocacaoDinamica(void);
void demonstrarUnioes(void);

static void exibirMenu(void) {
    printf("\n===== CLINICA DE ESTETICA - DEMONSTRACOES EM C =====\n");
    printf("1 - Ponteiros\n");
    printf("2 - Alocacao dinamica (array dinamico e fila encadeada)\n");
    printf("3 - Unioes\n");
    printf("4 - Executar todas as demonstracoes\n");
    printf("0 - Sair\n");
    printf("Escolha uma opcao: ");
}

int main(void) {
    int opcao;
    do {
        exibirMenu();
        if (scanf("%d", &opcao) != 1) {
            int c;
            if (feof(stdin)) break;                  /* fim da entrada */
            while ((c = getchar()) != '\n' && c != EOF); /* descarta entrada invalida */
            opcao = -1;
        }
        switch (opcao) {
            case 1: demonstrarPonteiros(); break;
            case 2: demonstrarAlocacaoDinamica(); break;
            case 3: demonstrarUnioes(); break;
            case 4:
                demonstrarPonteiros();
                demonstrarAlocacaoDinamica();
                demonstrarUnioes();
                break;
            case 0: printf("Encerrando.\n"); break;
            default: printf("Opcao invalida.\n");
        }
    } while (opcao != 0);
    return 0;
}
