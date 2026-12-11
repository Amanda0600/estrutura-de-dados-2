# Parte Java — Fila de Atendimento de Clínica de Estética

**Aluno(s):** [Nome do Aluno]
**Tema:** Sistema de controle de fila de atendimento de uma clínica de estética

## Descrição

Programa de console com menu que gerencia a fila de uma clínica de estética. Clientes são
cadastrados na fila, chamados em ordem de chegada e, ao concluir, o atendimento vai para um
histórico (pilha), de onde o último pode ser desfeito e devolvido ao início da fila.

## Organização do código (programação modular)

| Pacote | Responsabilidade |
|--------|------------------|
| `Main` | Apenas menu e mensagens ao usuário |
| `servico/Clinica` | Regras de negócio; integra array, fila, pilha e lista. Não imprime nada |
| `modelos/` | Tipos de dados estruturados: `Cliente`, `Atendimento` e os enums `StatusAtendimento` e `TipoServico` |
| `estruturas/` | `Pilha`, `Fila` e `Lista` próprias, genéricas e reutilizáveis |
| `util/` | `OperacoesArray`, `Ordenacao`, `Utilitarios` (recursivos), `Entrada` (Scanner) e `Testes` |

## Itens da ementa cobertos

| Item | Onde |
|------|------|
| Array: criação, percurso, busca, ordenação | `util/OperacoesArray.java`, `util/Ordenacao.java` (Bubble, Selection e Insertion Sort manuais) |
| Enum | `modelos/StatusAtendimento.java`, `modelos/TipoServico.java` (descrição, duração e preço) |
| Pilha | `estruturas/Pilha.java`: histórico de concluídos e "desfazer último atendimento" |
| Fila | `estruturas/Fila.java`: fila de espera (enfileirar, desenfileirar, primeiro, vazia, tamanho) |
| Lista | `estruturas/Lista.java`: cadastro de clientes (adicionar, inserir em posição, remover, buscar, listar) |
| Tipos estruturados | `modelos/Cliente.java`, `modelos/Atendimento.java` |
| Recursividade | `util/Utilitarios.java` e `Lista.contarRecursivo` |
| Programação modular | Separação `Main` / `Clinica` / `Entrada`, métodos pequenos com responsabilidade única |
| Testes básicos | `util/Testes.java` |

## Justificativa da Pilha própria

A Pilha foi implementada manualmente (array de tamanho fixo, sem `java.util.Stack`) para
demonstrar o funcionamento interno: índice do topo, controle de pilha cheia e vazia e as
operações `empilhar`, `desempilhar`, `consultarTopo`, `estaVazia` e `tamanho`.

## Recursividade aplicada

- Faturamento do dia: `somaValorPorStatus`.
- Relatório por status: `contarPorStatus`.
- Tempo estimado de espera da fila: `somarDuracaoPorStatus`.
- Busca de atendimento por código: `buscaBinariaRecursiva` (a agenda é ordenada por código antes).
- Conferência do tamanho da lista encadeada: `Lista.contarRecursivo`.

## Como compilar e executar

A partir da pasta `java/`:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main            # menu completo
java -cp out util.Testes     # somente os testes
```

No Windows (PowerShell):

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out Main
```

## Testes básicos

A opção **15** do menu (ou `java -cp out util.Testes`) executa 40 verificações no console, com
`[OK]` ou `[FALHA]` para cada uma, cobrindo Pilha (vazia, cheia, LIFO), Fila (FIFO, vazia,
inserção na frente), Lista (inserir, remover, buscar, índices inválidos), Array com os três
algoritmos de ordenação e os métodos recursivos.

## Exemplo de uso do menu

```
1  -> cadastra "Maria" na fila (escolhe o serviço)
1  -> cadastra "Ana" na fila
2  -> chama Maria (status EM_ATENDIMENTO)
3  -> conclui o atendimento (Maria vai para a pilha de histórico)
10 -> exibe o histórico (Maria no topo)
9  -> desfaz o último atendimento (Maria volta ao início da fila)
6  -> busca por nome ou por código (busca binária recursiva)
7  -> ordena a agenda do dia
11 -> relatório com contagem, faturamento e tempo de espera (recursivo)
13 -> busca cliente no cadastro (Lista) pelo código
14 -> remove cliente do cadastro (Lista)
15 -> executa os testes das estruturas
0  -> sair
```

Entradas inválidas, fila vazia e pilha vazia geram mensagens claras ao usuário.
