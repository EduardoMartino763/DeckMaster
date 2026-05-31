/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connection.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Cliente;


public class ClienteDAO {
    
    public void cadastrar(Cliente cliente) {
        String sql =
                "INSERT INTO cliente(nome, email, telefone) VALUES (?, ?, ?)";
        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getTelefone());
            
            stmt.execute();
            
            stmt.close();
            conn.close();
            
            System.out.println("Cliente cadastrado!");
            
        } catch (Exception e) {
            
            System.out.println(e);
        }
    }
  
    public ArrayList<Cliente> listar() {
        
        ArrayList<Cliente> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM cliente";
        
        try {
            
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()) {
                
                Cliente cliente = new Cliente(
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("telefone")
                );
                
                cliente.setId(rs.getInt("id"));
                
                lista.add(cliente);
            }
            
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            
            System.out.println(e);
        }
        return lista;
    }
    
    public void atualizar(Cliente cliente) {
        
        String sql =
                "UPDATE cliente SET nome = ?, email = ?, telefone = ? WHERE id = ?"; 
        
        try {
            
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getTelefone());
            stmt.setInt(4, cliente.getId());
            
            stmt.execute();
            
            stmt.close();
            conn.close();
            
            System.out.println("Cliente atualizado!");
            
        } catch (Exception e) {
            
            System.out.println(e);
            
        }
    }
    
    public void deletar(int id) {
        
        String sql =
                "DELETE FROM cliente WHERE id = ?";
        
        try {
            
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            stmt.setInt(1, id);
            
            stmt.execute();
            
            stmt.close();
            conn.close();
            
            System.out.println("Cliente deletado!");
            
        } catch (Exception e) {
            
            System.out.println(e);
        }
    }
    
    public Cliente buscarPorNomeExato (String nome) {
        
        String sql =
                "SELECT * FROM cliente WHERE nome = ?";
        
        try {
            
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            stmt.setString(1, nome);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                
                Cliente cliente = new Cliente(
                        
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("telefone")
                );
                
                cliente.setId(rs.getInt("id"));
                
                stmt.close();
                conn.close();
                
                return cliente;
            }
            
            stmt.close();
            conn.close();
        
    } catch (Exception e) {
        
        System.out.println(e);
    }
        return null;
    }
        
    
    public ArrayList<Cliente> buscarPorNome(String nome) {
        
        ArrayList<Cliente> lista = new ArrayList<>();
        
        String sql =
                "SELECT * FROM cliente WHERE nome LIKE ?";
        
        try {
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            stmt.setString(1, "%" + nome + "%");
            
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()) {
                
                Cliente cliente = new Cliente(
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("telefone")
                );
                
                cliente.setId(rs.getInt("id"));
                
                lista.add(cliente);
            }
            
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            
            System.out.println(e);
        }
        return lista;
    }
    
}
