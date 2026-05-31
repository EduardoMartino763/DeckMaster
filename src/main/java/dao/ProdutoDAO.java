
package dao;

import connection.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Produto;

public class ProdutoDAO {
    
    public void cadastrar(Produto produto) {
        String sql =
                "INSERT INTO produtos(nome, colecao, preco, quantidade) VALUES (?, ?, ?, ?)";
        try {
        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        
        stmt.setString(1, produto.getNome());
        stmt.setString(2, produto.getColecao());
        stmt.setDouble(3, produto.getPreco());
        stmt.setInt(4, produto.getQuantidade());
        
        stmt.execute();
        
        stmt.close();
        conn.close();
        
        System.out.println("Produto cadastrado!");
        
        } catch (Exception e) {
        
            System.out.println(e);
        }
    }
    
    public ArrayList<Produto> listar() {
        
        ArrayList<Produto> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM produtos";
        
        try {
        
        Connection conn =
                ConnectionFactory.getConnection();
        
        PreparedStatement stmt =
                conn.prepareStatement(sql);
                
        ResultSet rs = stmt.executeQuery();
        
        while(rs.next()) {
            
            Produto produto = new Produto(
                    rs.getString("nome"),
                    rs.getString("colecao"),
                    rs.getDouble("preco"),
                    rs.getInt("quantidade")
            );
            
            produto.setId(rs.getInt("id"));
            
            lista.add(produto);
        }
        
        stmt.close();
        conn.close();
        
        } catch (Exception e) {
        
            System.out.println(e);
        }
        return lista;
    }
    
    public void atualizar(Produto produto) {
        
            String sql =
                "UPDATE produtos SET nome = ?, colecao = ?, preco = ?, quantidade = ? WHERE id = ?";
        
        try {
            
            Connection conn =
                ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                conn.prepareStatement(sql);
            
            stmt.setString(1, produto.getNome());
            
            stmt.setString(2, produto.getColecao());
            
            stmt.setDouble(3, produto.getPreco());
            
            stmt.setInt(4, produto.getQuantidade());
            
            stmt.setInt(5, produto.getId());
            
            stmt.execute();
            
            stmt.close();
            conn.close();
            
            System.out.println("Produto atualizado!");
            
        } catch (Exception e) {
         
            System.out.println(e);
            
        }
}
    
    public void deletar(int id) {
        
        String sql =
                "DELETE FROM produtos WHERE id = ?";
        
        try {
            
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            stmt.setInt(1, id);
            
            stmt.execute();
            
            stmt.close();
            conn.close();
            
            System.out.println("Produto deletado!");
            
        } catch (Exception e) {
            
            System.out.println(e);
            
        }
    }
    
    public Produto buscarPorNomeExato(String nome) {
        
        String sql =
                "SELECT * FROM produtos WHERE nome = ?";
        
        try {
            
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            stmt.setString(1, nome);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                
                Produto produto = new Produto(
                
                        rs.getString("nome"),
                        rs.getString("colecao"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade")
                );
                
                produto.setId(rs.getInt("id"));
                
                stmt.close();
                conn.close();
                
                return produto;
            }
            
            stmt.close();
            conn.close();
        
    } catch (Exception e) {
    
    System.out.println(e);
} 
        return null;
    }
    

    
    public ArrayList<Produto> buscarPorNome(String nome) {
        
        ArrayList<Produto> busca = new ArrayList<>();
        
        String sql =
                "SELECT * FROM produtos WHERE nome LIKE ?";
        
        try {
            Connection conn =
                ConnectionFactory.getConnection();
        
            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, "%" + nome + "%");
        
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()) {
                
                Produto produto = new Produto(
                
                        rs.getString("nome"),
                        rs.getString("colecao"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade")         
                );
                
                produto.setId(rs.getInt("id"));
                
                busca.add(produto);
                
            }
            
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            
            System.out.println(e);
            
        }
        return busca;
    }
}
