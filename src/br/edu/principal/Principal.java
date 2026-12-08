package br.edu.principal;

import java.sql.SQLException;
import java.util.Scanner;

import br.edu.conexao.Conexao;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDAO;
import br.edu.visao.AgendaView;

public class Principal {

    public static void main(String[] args) {
        Conexao conexao = new Conexao();
        InicializadorBanco inicializador = new InicializadorBanco(conexao);
        Scanner scanner = new Scanner(System.in);
        AgendaView view = new AgendaView(scanner);

        try {
            if (!inicializador.bancoExiste()) {
                boolean autorizacao = view.confirmarCriacaoBanco();

                if (!inicializador.prepararBanco(autorizacao)) {
                    System.out.println("Inicialização interrompida.");
                    return;
                }
            }

            if (!inicializador.tabelaExiste()) {
                boolean autorizacao = view.confirmarCriacaoTabela();

                if (!inicializador.prepararTabela(autorizacao)) {
                    System.out.println("Inicialização interrompida.");
                    return;
                }
            }

            ContatoDAO dao = new ContatoDAO(conexao);
            AgendaController controller = new AgendaController(dao);

            view.setController(controller);
            view.iniciar();

        } catch (SQLException e) {
            System.out.println("Erro na inicialização: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}