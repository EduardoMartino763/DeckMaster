
package com.mycompany.lojatcg;

import dao.ProdutoDAO;
import model.Produto;


public class TesteCadastro {
    
    public static void main (String[] args) {
        
        Produto produto =
                new Produto(
                        "Pikachu",
                        "Pokemon",
                        109.90,
                        5
                );
        
        ProdutoDAO dao = new ProdutoDAO();
        
        dao.cadastrar(produto);
    }
}
