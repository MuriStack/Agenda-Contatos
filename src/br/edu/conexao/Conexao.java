package br.edu.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = System.getenv().getOrDefault("AGENDA_DB_URL", "jdbc:mysql://localhost:3306/");
    private static final String USUARIO = System.getenv().getOrDefault("AGENDA_DB_USER", "root");
    private static final String SENHA = System.getenv().getOrDefault("AGENDA_DB_PASSWORD", "");

    public Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    public Connection getConexaoAgenda() throws SQLException {
        return DriverManager.getConnection(URL + "dbAgenda", USUARIO, SENHA);
    }
}