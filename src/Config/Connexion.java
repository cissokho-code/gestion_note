package Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
    private static final String url = "jdbc:mysql://localhost:3306/gestion_notes?serverTimezone=UTC";
    private static final String username = "root";
    private static final String password = "";

    public static Connection ouvrir() throws SQLException{
        return DriverManager.getConnection(url,username,password);
    }
}
