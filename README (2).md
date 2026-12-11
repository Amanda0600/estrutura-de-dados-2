# Parte C — Demonstrações para a Clínica de Estética

**Aluno(s):** [Nome do Aluno]
**Tema:** Sistema de controle de fila de atendimento de uma clínica de estética

## Descrição

Demonstrações em C ligadas ao tema da clínica, acessadas por um menu em `main.c`
(opções 1 a 3 para cada tópico e 4 para executar todos).

## Tópicos cobertos

| Tópico | Arquivo | O que demonstra |
|--------|---------|-----------------|
| Ponteiros | `ponteiros.c` | Passagem por referência, struct via `->`, aritmética de ponteiros no array de clientes, ponteiro para ponteiro, ponteiro para `char` |
| Alocação dinâmica | `alocacao_dinamica.c` | Array dinâmico com `malloc`/`realloc`/`free` e fila de clientes como lista encadeada, com `free` de cada nó |
| Uniões | `unioes.c` | `union` em `struct` para pagamento (dinheiro, cartão ou Pix) e para desconto (percentual ou valor fixo), além da memória compartilhada |

## Como compilar e executar

A partir da pasta `c/src/`:

```bash
gcc -Wall -Wextra main.c ponteiros.c alocacao_dinamica.c unioes.c -o clinica
./clinica        # no Windows: clinica.exe
```

Os quatro arquivos devem ser compilados juntos, pois apenas `main.c` tem a função `main`.
O programa foi verificado com `valgrind --leak-check=full`, sem vazamentos de memória.
