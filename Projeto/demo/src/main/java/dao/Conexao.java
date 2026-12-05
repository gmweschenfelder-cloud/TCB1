package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    
    private static final String URL_SERVIDOR = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String URL_BANCO = "jdbc:mysql://localhost:3306/happy_chickens?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String root = "root";
    private static final String senha = "Gmwpro246@";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL_BANCO, root, senha);
    }

    public static void inicializarBanco() {

        try (Connection conn = DriverManager.getConnection(URL_SERVIDOR, root, senha);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS happy_chickens");
            stmt.executeUpdate("USE happy_chickens");

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS jogador (" +
                "id INT PRIMARY KEY, " +
                "nome VARCHAR(100) NOT NULL DEFAULT 'Jogador', " +
                "dinheiro INT NOT NULL DEFAULT 100, " +
                "ovos_totais INT NOT NULL DEFAULT 0, " +
                "fome_galinhas INT NOT NULL DEFAULT 100, " +
                "racao INT NOT NULL DEFAULT 0)"
            );

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS galinhas (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "jogador_id INT NOT NULL DEFAULT 1, " +
                "nome VARCHAR(100) NOT NULL DEFAULT 'Galinha', " +
                "raca VARCHAR(50) NOT NULL, " +
                "qnt_ovos INT NOT NULL DEFAULT 0, " +
                "FOREIGN KEY (jogador_id) REFERENCES jogador(id) ON DELETE CASCADE)"
            );

            stmt.executeUpdate(
                "INSERT IGNORE INTO jogador (id, nome, dinheiro, ovos_totais, fome_galinhas, racao) " +
                "VALUES (1, 'Jogador', 100, 0, 0, 0)"
            );

        } catch (SQLException e) {
            System.out.println("Erro ao inicializar banco de dados: " + e.getMessage());
        }
    }

    public static Connection getConnection() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getConnection'");
    }
}