
package com.mycompany.lojatcg;

import dao.ProdutoDAO;
import model.Produto;


public class TesteAtualizar {
    
    public static void main(String[] args) {
        
        Produto produto = new Produto (
                "Charizard GX",
                "Pokemon",
                299.90,
                10
        );
        
        produto.setId(1);
        
        ProdutoDAO dao = new ProdutoDAO();
        
        dao.atualizar(produto);
    }
    
}
