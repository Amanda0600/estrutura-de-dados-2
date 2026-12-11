# Projeto de Estrutura de Dados — Fila de Atendimento de Clínica de Estética

**Aluno(s):** [Nome do Aluno]
**Disciplina:** Estrutura de Dados
**Tema:** Sistema de controle de fila de atendimento de uma clínica de estética
**Etapas cobertas:** N1 + N2

## Descrição

Projeto acadêmico que simula a recepção de uma clínica de estética: os clientes entram na
fila, são chamados por ordem de chegada, têm o atendimento concluído ou cancelado e podem
ter o último atendimento desfeito. O projeto é dividido em duas partes independentes:

- **Java** (`java/`): estruturas de dados aplicadas ao sistema da clínica, com menu de console.
- **C** (`c/`): demonstrações de ponteiros, alocação dinâmica e uniões, no mesmo tema.

## Estrutura de pastas

```
projeto-estrutura-dados/
├── java/
│   ├── src/
│   │   ├── Main.java            # menu de console (entrada e saída)
│   │   ├── modelos/             # Cliente, Atendimento, StatusAtendimento, TipoServico
│   │   ├── estruturas/          # Pilha, Fila, Lista (implementações próprias)
│   │   ├── servico/             # Clinica: regras de negócio que integram as estruturas
│   │   └── util/                # OperacoesArray, Ordenacao, Utilitarios, Entrada, Testes
│   └── README.md
├── c/
│   ├── src/                     # main.c, ponteiros.c, alocacao_dinamica.c, unioes.c
│   └── README.md
└── README.md
```

## Itens da ementa implementados

| Item | Etapa | Linguagem | Onde |
|------|-------|-----------|------|
| Array (criação, percurso, busca, ordenação) | N1 | Java | `util/OperacoesArray.java`, `util/Ordenacao.java` |
| Enum | N1 | Java | `modelos/StatusAtendimento.java`, `modelos/TipoServico.java` |
| Pilha (empilhar, desempilhar, topo) | N1 | Java | `estruturas/Pilha.java` |
| Menu de console integrado | N1 | Java | `Main.java` |
| Programação modular (métodos coesos e reutilizáveis) | N1/N2 | Java | `Main` (só menu), `servico/Clinica.java` (regras), `util/Entrada.java` (leitura) |
| Recursividade | N2 | Java | `util/Utilitarios.java`, `estruturas/Lista.java` |
| Tipos de dados estruturados (classes das entidades) | N2 | Java | `modelos/Cliente.java`, `modelos/Atendimento.java` |
| Lista própria (inserção, remoção, busca) | N2 | Java | `estruturas/Lista.java` |
| Fila própria (FIFO) integrada ao sistema | N2 | Java | `estruturas/Fila.java`, usada em `servico/Clinica.java` |
| Testes básicos de cada estrutura (console) | N2 | Java | `util/Testes.java` (opção 15 do menu) |
| Ponteiros | N2 | C | `c/src/ponteiros.c` |
| Alocação dinâmica (`malloc`/`realloc`/`free`) em lista encadeada | N2 | C | `c/src/alocacao_dinamica.c` |
| Uniões (`union`) | N2 | C | `c/src/unioes.c` |
| Integração N1 + N2 | N2 | Java e C | Java e C entregues como partes separadas do mesmo projeto |

## Como compilar e executar

### Parte Java (requer JDK 17 ou superior)

A partir da pasta `java/`:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main            # sistema completo com menu
java -cp out util.Testes     # somente os testes das estruturas
```

No Windows (PowerShell):

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out Main
```

### Parte C (requer gcc)

A partir da pasta `c/src/`:

```bash
gcc -Wall -Wextra main.c ponteiros.c alocacao_dinamica.c unioes.c -o clinica
./clinica                    # no Windows: clinica.exe
```

## Como os conceitos foram aplicados

### Recursividade (Java)
- `somaValorPorStatus`: soma recursiva do valor dos atendimentos de um status (faturamento do dia).
- `contarPorStatus`: contagem recursiva de atendimentos por status (relatório).
- `somarDuracaoPorStatus`: soma recursiva da duração dos serviços que aguardam, dando o tempo estimado de espera da fila.
- `buscaBinariaRecursiva`: busca de atendimento por código em array ordenado.
- `Lista.contarRecursivo`: percorre os nós encadeados recursivamente.
Todas têm caso base (`n == 0`, `inicio > fim` ou nó nulo) e caso recursivo que reduz o problema.

### Ponteiros (C)
- Passagem por referência (`aplicarDesconto`, `trocarPosicoes`) altera a variável original.
- Struct manipulada por ponteiro com `->` (`renomearCliente`, `darBonus`).
- Aritmética de ponteiros para percorrer o array de clientes (`inicio + i`).
- Ponteiro para ponteiro (`trocarClienteAtual`) muda qual cliente está em atendimento.
- Ponteiro para `char` percorre uma string (`contarCaracteres`).

### Alocação dinâmica (C)
- Array dinâmico de atendimentos: `malloc` inicial, `realloc` para dobrar a capacidade e para encolher, `free` no final.
- Fila de clientes como lista encadeada: cada nó é criado com `malloc` ao enfileirar e liberado com `free` ao desenfileirar. Ao final, `liberarFila` libera os nós restantes. A execução foi conferida com `valgrind` sem vazamentos.

### Uniões (C)
- `Pagamento`: `union` com dinheiro, código do cartão ou chave Pix, acompanhada de um campo `tipo` que indica qual valor está em uso.
- `Desconto`: `union` entre percentual e valor fixo, aplicada ao preço de um serviço.
- Demonstração de que os campos compartilham a mesma memória (`sizeof` da union é o do maior campo).
