package com.lucastameirao.estoque.services;

import com.lucastameirao.estoque.dao.ProdutoDAO;
import com.lucastameirao.estoque.model.Produto;

public class ProdutoService {
    
    private final ProdutoDAO produtoDAO;

    public ProdutoService(ProdutoDAO produtoDAO){
        this.produtoDAO = produtoDAO;
    }

    public Produto criarProduto(String nome, double preco, int estoque){
        Produto novoProduto = new Produto(estoque, nome, preco);
        return produtoDAO.salvarProduto(novoProduto);
    }

    public Produto deletaProduto(Produto p){
        produtoDAO.deletarProduto(p.getId());
        return p;
    }

    public Produto altera(Produto p){
        produtoDAO.editarProduto(p.getId(), p);
        return p;
    }
}
