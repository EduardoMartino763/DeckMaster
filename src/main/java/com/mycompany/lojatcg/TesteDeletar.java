
package com.mycompany.lojatcg;

import dao.ProdutoDAO;

public class TesteDeletar {
    
    public static void main(String[] args) {
        
        ProdutoDAO dao = new ProdutoDAO();
        
        dao.deletar(1);
        
    } 
    
}
