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

    public List<Produto> listarProdutos(){
        return produtos;
    }

    public boolean deletarProduto(int id){

        Produto deletado = buscarProduto(id);

        Boolean isDeletado = false;

        if (deletado != null) {
            isDeletado = produtos.remove(deletado);
        }

        return isDeletado;

    }

    public Produto editarProduto(Produto p){

        Produto editado = buscarProduto(p.getId());

        if (editado != null) {
            produtos.remove(editado);
            editado.setNome(p.getNome());
            editado.setPrecoUnitario(p.getPrecoUnitario());
            produtos.add(editado);
        }

        return editado;
    }

}
