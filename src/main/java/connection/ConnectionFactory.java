
package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    
    private static final String URL =
            "jdbc:mysql://localhost:3306/DeckMaster";
    
    private static final String USER = "lojatcg";
    
    private static final String PASS = "042763";
    
    public static Connection getConnection() {
    
     try {

    return DriverManager.getConnection(URL, USER, PASS);
} catch (SQLException e) {

    throw new RuntimeException("Erro conexão: " + e);

}  
}
}
