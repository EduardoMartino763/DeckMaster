
package com.mycompany.lojatcg;

import dao.ProdutoDAO;
import java.util.ArrayList;
import model.Produto;


public class TesteBuscar {
    
    public static void main(String[] args) {
        
        ProdutoDAO dao = new ProdutoDAO();
        
        ArrayList<Produto> lista =
                dao.buscarPorNome("Char");
        
        for(Produto p : lista) {
            
            System.out.println(p.getNome());
        }
    }
}
