
package com.mycompany.lojatcg;

import dao.ProdutoDAO;
import java.util.ArrayList;
import model.Produto;


public class TesteListar {
    
    public static void main (String[] args) {
    
        ProdutoDAO dao = new ProdutoDAO();
        
        ArrayList<Produto> lista = dao.listar();
        
        for(Produto p : lista) {
        
            System.out.println("ID: " + p.getId());
            System.out.println("Nome: " + p.getNome());
            System.out.println("Colecao: " + p.getColecao());
            System.out.println("Preco: " + p.getPreco());
            System.out.println("Quantidade: " + p.getQuantidade());
            System.out.println("---------------------------");
        }
    }  
}
