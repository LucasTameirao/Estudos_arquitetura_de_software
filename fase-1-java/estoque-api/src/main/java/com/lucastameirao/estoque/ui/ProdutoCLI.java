package com.lucastameirao.estoque.ui;

import java.util.Scanner;

import com.lucastameirao.estoque.services.ProdutoService;

public class ProdutoCLI {

    private final ProdutoService produtoService;
    private final Scanner scanner;

    public ProdutoCLI(ProdutoService produtoService, Scanner scanner){
        this.produtoService = produtoService;
        this.scanner = scanner;
    }

    public void adicionarProduto(){
        System.out.println("------------------------ Cadastro de Produtos ------------------------\n\n");

        String nome = new String();
        double precoUnitario;
        Integer qtdEstoque;

        do {
            System.out.println("Digite o nome do produto >>> ");
            nome = scanner.next();
        } while (nome.trim().equals(""));

        do {
            System.out.println("Digite o preco do produto >>> ");
            precoUnitario = scanner.nextDouble();
        } while (Double.isNaN(precoUnitario));

        do {
            System.out.println("Digite o nome do produto >>> ");
            qtdEstoque = scanner.nextInt();
        } while (qtdEstoque != null);
        
        produtoService.criarProduto(nome, precoUnitario, qtdEstoque);
    }

    public void listarProdutos(){

    }

    private void procurarProdutos(){

    }

    public void gerenciarProdutos(){

    }

    private void editarProduto(){

    }

    private void deletarProduto(){

    }


}
