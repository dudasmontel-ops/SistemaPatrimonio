import java.sql.*;

public class Conexao {

    private static final String URL = "jdbc:sqlite:patrimonio.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}