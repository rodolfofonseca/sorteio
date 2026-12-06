package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe que faz a conexão com o banco de dados.
 *
 * @author RodolfoFonseca
 */
public class Conexao {

    private static final String HOST = "SEU_HOST";
    private static final String BANCO = "SEU_BANCO";
    private static final String USUARIO = "SEU_USUARIO";
    private static final String SENHA = "SUA_SENHA";
    private static final int PORTA = 5432;
    private static final String URL = "jdbc:postgresql://" + HOST + ":" + PORTA + "/" + BANCO;

    /**
     * Função responsável por abrir uma conexão com o banco de dados
     *
     * @return
     * @throws SQLException
     */
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    /**
     * Função responsável por fechar a conexão com o banco de dados
     *
     * @param conexao
     */
    public static void fechar(Connection conexao) {
        if (conexao != null) {
            try {
                conexao.close();
                System.out.println("Conexão fechada.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
