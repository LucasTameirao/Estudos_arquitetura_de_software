package com.lucastameirao.estoque.dao;

import java.util.ArrayList;
import java.util.List;

import com.lucastameirao.estoque.model.Produto;

public class ProdutoDAO {

    private ArrayList<Produto> produtos;

    public Produto salvarProduto(Produto p){
        produtos.add(p);
        return p;
    }

    public Produto buscarProduto(int id){
        Produto procurado = null;
        for(Produto p : produtos){
            if (id == p.getId()) {
                procurado = p;
            }
        }

        return procurado;
    }

    public boolean deletarProduto(Produto p){
        return produtos.remove(p);
    }

    public Produto editarProduto(Produto p){
        Produto procurado = buscarProduto(p.getId());
        if (procurado != null) {
            
        }
        return null;
    }

}
