import modelos.Atendimento;
import modelos.Cliente;
import modelos.StatusAtendimento;
import modelos.TipoServico;
import servico.Clinica;
import util.Entrada;
import util.OperacoesArray;
import util.Testes;

/**
 * Sistema de controle de fila de atendimento de uma clinica de estetica.
 * O Main cuida apenas do menu e das mensagens; as regras ficam em servico.Clinica.
 */
public class Main {
    private static final Clinica clinica = new Clinica();

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = Entrada.lerInteiro("Escolha uma opcao: ");
            executarOpcao(opcao);
        } while (opcao != 0);
        System.out.println("Encerrando o sistema. Ate logo!");
    }

    // ---------- menu ----------

    private static void exibirMenu() {
        System.out.println("\n===== CLINICA DE ESTETICA - FILA DE ATENDIMENTO =====");
        System.out.println(" 1 - Cadastrar cliente na fila");
        System.out.println(" 2 - Chamar proximo cliente");
        System.out.println(" 3 - Concluir atendimento atual");
        System.out.println(" 4 - Cancelar atendimento atual");
        System.out.println(" 5 - Listar fila de espera");
        System.out.println(" 6 - Buscar cliente na agenda do dia");
        System.out.println(" 7 - Ordenar agenda do dia");
        System.out.println(" 8 - Listar agenda do dia");
        System.out.println(" 9 - Desfazer ultimo atendimento (pilha)");
        System.out.println("10 - Exibir historico de concluidos");
        System.out.println("11 - Relatorio do dia (recursivo)");
        System.out.println("12 - Listar clientes cadastrados (lista)");
        System.out.println("13 - Buscar cliente cadastrado por codigo (lista)");
        System.out.println("14 - Remover cliente do cadastro (lista)");
        System.out.println("15 - Executar testes das estruturas");
        System.out.println(" 0 - Sair");
    }

    private static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1: cadastrarClienteNaFila(); break;
            case 2: chamarProximo(); break;
            case 3: concluirAtendimento(); break;
            case 4: cancelarAtendimento(); break;
            case 5: listarFila(); break;
            case 6: buscarNaAgenda(); break;
            case 7: ordenarAgenda(); break;
            case 8: listarAgenda(); break;
            case 9: desfazerUltimoAtendimento(); break;
            case 10: exibirHistorico(); break;
            case 11: exibirRelatorio(); break;
            case 12: listarClientes(); break;
            case 13: buscarClienteCadastrado(); break;
            case 14: removerClienteCadastrado(); break;
            case 15: Testes.executarTodos(); break;
            case 0: break;
            default: System.out.println("Opcao invalida. Tente novamente.");
        }
    }

    // ---------- operacoes do menu ----------

    private static void cadastrarClienteNaFila() {
        if (clinica.agendaCheia()) {
            System.out.println("Agenda do dia cheia (" + Clinica.CAPACIDADE + " atendimentos).");
            return;
        }
        String nome = Entrada.lerTexto("Nome do cliente: ");
        if (nome.isEmpty()) {
            System.out.println("O nome nao pode ser vazio.");
            return;
        }
        String telefone = Entrada.lerTexto("Telefone: ");
        TipoServico servico = escolherServico();
        if (servico == null) return;

        Atendimento atendimento = clinica.registrarChegada(nome, telefone, servico);
        System.out.println("Cliente na fila! Posicao: " + clinica.getFilaEspera().tamanho() + " -> " + atendimento);
    }

    private static TipoServico escolherServico() {
        TipoServico[] servicos = TipoServico.values();
        System.out.println("Servicos disponiveis:");
        for (int i = 0; i < servicos.length; i++) {
            System.out.printf(" %d - %s (%d min, R$ %.2f)%n", i + 1, servicos[i].getDescricao(),
                    servicos[i].getDuracaoMinutos(), servicos[i].getPreco());
        }
        int escolha = Entrada.lerInteiro("Escolha o servico: ");
        if (escolha < 1 || escolha > servicos.length) {
            System.out.println("Servico invalido.");
            return null;
        }
        return servicos[escolha - 1];
    }

    private static void chamarProximo() {
        if (clinica.temAtendimentoEmAndamento()) {
            System.out.println("Ja ha um atendimento em andamento: " + clinica.getAtendimentoAtual());
            System.out.println("Conclua ou cancele antes de chamar o proximo.");
            return;
        }
        Atendimento proximo = clinica.chamarProximo();
        if (proximo == null) {
            System.out.println("A fila esta vazia.");
        } else {
            System.out.println("Chamando: " + proximo);
        }
    }

    private static void concluirAtendimento() {
        if (!clinica.temAtendimentoEmAndamento()) {
            System.out.println("Nenhum atendimento em andamento.");
            return;
        }
        Atendimento concluido = clinica.concluirAtendimentoAtual();
        if (concluido == null) {
            System.out.println("Historico cheio. Nao e possivel concluir.");
        } else {
            System.out.println("Concluido e enviado ao historico: " + concluido);
        }
    }

    private static void cancelarAtendimento() {
        Atendimento cancelado = clinica.cancelarAtendimentoAtual();
        if (cancelado == null) {
            System.out.println("Nenhum atendimento em andamento.");
        } else {
            System.out.println("Atendimento cancelado: " + cancelado);
        }
    }

    private static void listarFila() {
        System.out.println("--- Fila de espera (" + clinica.getFilaEspera().tamanho() + ") ---");
        if (clinica.getFilaEspera().estaVazia()) {
            System.out.println("(fila vazia)");
        } else {
            for (int i = 0; i < clinica.getFilaEspera().tamanho(); i++) {
                System.out.println((i + 1) + "o: " + clinica.getFilaEspera().obterEm(i));
            }
        }
        if (clinica.temAtendimentoEmAndamento()) {
            System.out.println("Em atendimento agora: " + clinica.getAtendimentoAtual());
        }
    }

    private static void buscarNaAgenda() {
        if (clinica.getQtdAgenda() == 0) {
            System.out.println("Agenda vazia.");
            return;
        }
        System.out.println("1 - Buscar por nome (busca sequencial)");
        System.out.println("2 - Buscar por codigo do atendimento (busca binaria recursiva)");
        int tipo = Entrada.lerInteiro("Opcao: ");
        Atendimento encontrado;
        if (tipo == 1) {
            encontrado = clinica.buscarAtendimentoPorNome(Entrada.lerTexto("Nome (ou parte): "));
        } else if (tipo == 2) {
            encontrado = clinica.buscarAtendimentoPorCodigo(Entrada.lerInteiro("Codigo: "));
        } else {
            System.out.println("Opcao invalida.");
            return;
        }
        System.out.println(encontrado == null ? "Cliente nao encontrado." : "Encontrado: " + encontrado);
    }

    private static void ordenarAgenda() {
        if (clinica.getQtdAgenda() == 0) {
            System.out.println("Agenda vazia.");
            return;
        }
        System.out.println("1 - Por nome (Bubble Sort)");
        System.out.println("2 - Por horario (Selection Sort)");
        System.out.println("3 - Por codigo (Insertion Sort)");
        if (clinica.ordenarAgenda(Entrada.lerInteiro("Opcao: "))) {
            System.out.println("Agenda ordenada!");
            listarAgenda();
        } else {
            System.out.println("Opcao invalida.");
        }
    }

    private static void listarAgenda() {
        System.out.println("--- Agenda do dia (" + clinica.getQtdAgenda() + "/" + Clinica.CAPACIDADE + ") ---");
        OperacoesArray.percorrer(clinica.getAgenda(), clinica.getQtdAgenda());
    }

    private static void desfazerUltimoAtendimento() {
        Atendimento desfeito = clinica.desfazerUltimoAtendimento();
        if (desfeito == null) {
            System.out.println("Historico vazio: nada para desfazer.");
        } else {
            System.out.println("Atendimento desfeito e devolvido ao inicio da fila: " + desfeito);
        }
    }

    private static void exibirHistorico() {
        System.out.println("--- Historico de concluidos (topo primeiro) ---");
        if (clinica.getHistorico().estaVazia()) {
            System.out.println("(historico vazio)");
            return;
        }
        int topo = clinica.getHistorico().tamanho() - 1;
        for (int i = topo; i >= 0; i--) {
            String marca = (i == topo) ? "TOPO -> " : "        ";
            System.out.println(marca + clinica.getHistorico().obterEm(i));
        }
    }

    private static void exibirRelatorio() {
        System.out.println("--- Relatorio do dia ---");
        for (StatusAtendimento s : StatusAtendimento.values()) {
            System.out.println(s.getDescricao() + ": " + clinica.contarPorStatus(s));
        }
        System.out.printf("Faturamento (concluidos): R$ %.2f%n", clinica.faturamentoConcluidos());
        System.out.println("Tempo estimado de espera da fila: " + clinica.tempoEstimadoEsperaMinutos() + " min");
    }

    private static void listarClientes() {
        System.out.println("--- Clientes cadastrados (" + clinica.getCadastro().tamanho() + ") ---");
        clinica.getCadastro().listar();
    }

    private static void buscarClienteCadastrado() {
        Cliente c = clinica.buscarClienteCadastrado(Entrada.lerInteiro("Codigo do cliente: "));
        System.out.println(c == null ? "Cliente nao encontrado no cadastro." : "Encontrado: " + c);
    }

    private static void removerClienteCadastrado() {
        int codigo = Entrada.lerInteiro("Codigo do cliente a remover: ");
        if (clinica.removerClienteDoCadastro(codigo)) {
            System.out.println("Cliente removido do cadastro.");
        } else {
            System.out.println("Cliente nao encontrado no cadastro.");
        }
    }
}
