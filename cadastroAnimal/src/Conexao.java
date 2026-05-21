import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    public static Connection conectar() throws SQLException {
        // Substitua 'root' pela sua senha do MySQL, se houver
        String url = "jdbc:mysql://localhost:3306/adocao_db";
        String user = "root";
        String password = "root";

        return DriverManager.getConnection(url, user, password);
    }
}