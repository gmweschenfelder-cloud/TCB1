package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    private static final String URL = "jdbc:mysql://localhost:3306/happy_chickens";
    private static final String root = "aluno";
    private static final String senha = "aluno";

    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(URL, root, senha);

    }

}
