/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connection.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import model.ItemVenda;


public class ItemVendaDAO {
    
    public void cadastrar(ItemVenda item) {
        
        String sql =
                "INSERT INTO item_venda(venda_id, produto_id, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";
        
        try {
            Connection conn =
                    ConnectionFactory.getConnection();
            
            PreparedStatement stmt =
                    conn.prepareStatement(sql);
            
            stmt.setInt(1, item.getVendaId());
            stmt.setInt(2, item.getProdutoId());
            stmt.setInt(3, item.getQuantidade());
            stmt.setDouble(4, item.getPrecoUnitario());
            
            stmt.execute();
            
            stmt.close();
            conn.close();
            
            System.out.println("ItemVenda Cadastrado!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
