package factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    // Configurações do Banco de Dados local
    private static final String URL = "jdbc:mysql://localhost:3306/fintrack_db?useTimezone=true&serverTimezone=UTC";
    private static final String USER = "root"; 
    private static final String PASSWORD = "v1234"; 
    
   
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do MySQL não foi encontrado no projeto!", e);
        }
    }
}
