
import connection.ConnectionFactory;

public class TesteConexao {
    
   public static void main(String[] args) {
   
   ConnectionFactory.getConnection();
   
   System.out.println("Conectado com sucesso!");
   }
}
  