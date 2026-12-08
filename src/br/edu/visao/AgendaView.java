package br.edu.visao;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.edu.controle.AgendaController;
import br.edu.modelo.Contato;

public class AgendaView {

    private final Scanner scanner;
    private AgendaController controller;

    public AgendaView(Scanner scanner) {
        this.scanner = scanner;
    }

    public AgendaView(Scanner scanner, AgendaController controller) {
        this.scanner = scanner;
        this.controller = controller;
    }

    public void setController(AgendaController controller) {
        this.controller = controller;
    }

    public void mostrarInicializacao() {
        System.out.println("================================");
        System.out.println("       AGENDA DE CONTATOS       ");
        System.out.println("================================");
        System.out.println("Versão: V10.0.0");
    }

    public void mostrarMenu() {
        System.out.println();
        System.out.println("1 - Adicionar contato");
        System.out.println("2 - Listar contatos");
        System.out.println("3 - Procurar contato");
        System.out.println("4 - Alterar contato");
        System.out.println("5 - Excluir contato");
        System.out.println("6 - Sair");
        System.out.println("7 - Sobre");
    }

    public int selecionarOpcao() {
        System.out.print("Escolha uma opção: ");

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int selecionarTipoPesquisa() {
        System.out.println("\n=== LOCALIZAR CONTATO ===");
        System.out.println("1 - Buscar por ID");
        System.out.println("2 - Buscar por nome");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int lerIdContato() {
        System.out.print("Informe o ID do contato: ");

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void iniciar() {
        mostrarInicializacao();

        while (true) {
            mostrarMenu();
            int opcao = selecionarOpcao();

            switch (opcao) {
                case 1 -> executarInclusao();
                case 2 -> executarListagem();
                case 3 -> executarPesquisa();
                case 4 -> executarAtualizacao();
                case 5 -> executarExclusao();
                case 6 -> {
                    executarSaida();
                    return;
                }
                case 7 -> mostrarSobre();
                default -> mostrarMensagem("Opção inválida!");
            }
        }
    }

    public void mostrarSobre() {
        System.out.println();
        System.out.println("=== SOBRE O SISTEMA ===");
        System.out.println("Aplicação: Agenda de Contatos");
        System.out.println("Versão: V10.0.0");
        System.out.println("Desenvolvido por Murilo Belizário!");
        System.out.println("Linguagem: Java");
        System.out.println("Arquitetura: MVC");
        System.out.println("Persistência: DAO / JDBC / MySQL");
    }

    public void executarInclusao() {
        System.out.println("\n=== ADICIONAR CONTATO ===");
        Contato contato = lerContato();

        if (contato.getNome().isBlank()) {
            mostrarMensagem("O nome não pode ser vazio!");
            return;
        }

        try {
            boolean adicionado = controller.adicionarContato(contato);
            mostrarMensagem(adicionado
                    ? "Contato adicionado com sucesso!"
                    : "Não foi possível adicionar o contato.");
        } catch (SQLException e) {
            mostrarMensagem("Erro ao adicionar contato: " + e.getMessage());
        }
    }

    public void executarListagem() {
        try {
            List<Contato> contatos = controller.listarContatos();
            mostrarContatos(contatos);
        } catch (SQLException e) {
            mostrarMensagem("Erro ao listar contatos: " + e.getMessage());
        }
    }

    public void executarPesquisa() {
        try {
            Contato contato = localizarContato();
            mostrarResultadoPesquisa(contato);
        } catch (SQLException e) {
            mostrarMensagem("Erro ao pesquisar contato: " + e.getMessage());
        }
    }

    public void executarAtualizacao() {
        try {
            Contato contato = localizarContato();

            if (contato == null) {
                return;
            }

            mostrarResultadoPesquisa(contato);
            System.out.println("\n=== NOVOS DADOS ===");
            Contato novosDados = lerDadosAtualizacao();

            if (novosDados.getNome().isBlank()) {
                mostrarMensagem("O nome não pode ser vazio!");
                return;
            }

            contato.setNome(novosDados.getNome());
            contato.setCelular(novosDados.getCelular());
            contato.setEmail(novosDados.getEmail());

            boolean atualizado = controller.atualizarContato(contato);
            mostrarMensagem(atualizado
                    ? "Contato atualizado com sucesso!"
                    : "Não foi possível atualizar o contato.");

        } catch (SQLException e) {
            mostrarMensagem("Erro ao atualizar contato: " + e.getMessage());
        }
    }

    public void executarExclusao() {
        try {
            Contato contato = localizarContato();

            if (contato == null) {
                return;
            }

            mostrarResultadoPesquisa(contato);

            if (!confirmarExclusao()) {
                mostrarMensagem("Exclusão cancelada.");
                return;
            }

            boolean excluido = controller.excluirContato(contato.getId());
            mostrarMensagem(excluido
                    ? "Contato excluído com sucesso!"
                    : "Não foi possível excluir o contato.");

        } catch (SQLException e) {
            mostrarMensagem("Erro ao excluir contato: " + e.getMessage());
        }
    }

    public Contato localizarContato() throws SQLException {
        int tipo = selecionarTipoPesquisa();

        if (tipo == 0) {
            return null;
        }

        if (tipo == 1) {
            int id = lerIdContato();

            if (id <= 0) {
                mostrarMensagem("ID inválido!");
                return null;
            }

            return controller.pesquisarContatoPorId(id);
        }

        if (tipo == 2) {
            System.out.print("Informe o nome: ");
            String nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                mostrarMensagem("Nome não pode ser vazio!");
                return null;
            }

            List<Contato> contatos = controller.pesquisarContatosPorNome(nome);

            if (contatos.isEmpty()) {
                mostrarMensagem("Nenhum contato encontrado!");
                return null;
            }

            mostrarContatos(contatos);
            System.out.print("Informe o ID do contato desejado (0 para voltar): ");

            int id;

            try {
                id = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                mostrarMensagem("ID inválido!");
                return null;
            }

            if (id == 0) {
                return null;
            }

            for (Contato contato : contatos) {
                if (contato.getId() == id) {
                    return contato;
                }
            }

            mostrarMensagem("ID não encontrado nos resultados!");
            return null;
        }

        mostrarMensagem("Opção inválida!");
        return null;
    }

    public Contato lerContato() {
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o celular: ");
        String celular = scanner.nextLine();

        System.out.print("Digite o email: ");
        String email = scanner.nextLine();

        return new Contato(nome, celular, email);
    }

    public Contato lerDadosAtualizacao() {
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();

        System.out.print("Novo celular: ");
        String celular = scanner.nextLine();

        System.out.print("Novo email: ");
        String email = scanner.nextLine();

        return new Contato(nome, celular, email);
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarContatos(List<Contato> contatos) {
        System.out.println("\n=== LISTA DE CONTATOS ===");

        if (contatos.isEmpty()) {
            mostrarMensagem("Nenhum contato cadastrado.");
            return;
        }

        for (Contato contato : contatos) {
            System.out.println("---------------------------------");
            System.out.println(contato);
        }
    }

    public void mostrarResultadoPesquisa(Contato contato) {
        if (contato == null) {
            mostrarMensagem("Contato não encontrado.");
        } else {
            System.out.println("\nContato encontrado:");
            System.out.println("---------------------------------");
            System.out.println(contato);
        }
    }

    public boolean confirmarExclusao() {
        System.out.print("Deseja realmente excluir? (S/N): ");
        return scanner.nextLine().trim().equalsIgnoreCase("S");
    }

    public void executarSaida() {
        System.out.println("\nEncerrando a Agenda de Contatos...");
        System.out.println("Até a próxima!");
    }

    public boolean confirmarCriacaoBanco() {
        System.out.print("O banco dbAgenda não existe. Deseja criá-lo? (S/N): ");
        return scanner.nextLine().trim().equalsIgnoreCase("S");
    }

    public boolean confirmarCriacaoTabela() {
        System.out.print("A tabela tbContato não existe. Deseja criá-la? (S/N): ");
        return scanner.nextLine().trim().equalsIgnoreCase("S");
    }
}