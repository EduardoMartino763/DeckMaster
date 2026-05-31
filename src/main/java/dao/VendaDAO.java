/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connection.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import model.Venda;


public class VendaDAO {
    
    public int cadastrar(Venda venda) {
        
        String sql =
                "INSERT INTO venda(data_venda, cliente_id, valor_total) VALUES (?, ?, ?)";
        
        try {
            
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setString(1, venda.getDataVenda());
            stmt.setInt(2, venda.getClienteId());
            stmt.setDouble(3, venda.getValorTotal());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            
            if (rs.next()) {
                
                int idGerado = rs.getInt(1);
                
                stmt.close();
                conn.close();
                
                return idGerado;
            }
            
            stmt.close();
            conn.close();
        } catch (Exception e) {
            
            System.out.println(e);
        }
        
        return -1;
    }
}
