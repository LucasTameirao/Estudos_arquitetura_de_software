package com.lucastameirao.estoque.ui;

import java.util.List;
import java.util.Scanner;

import com.lucastameirao.estoque.model.Produto;
import com.lucastameirao.estoque.services.ProdutoService;

public class ProdutoCLI {

    private final ProdutoService produtoService;
    private final Scanner scanner;

    public ProdutoCLI(ProdutoService produtoService, Scanner scanner){
        this.produtoService = produtoService;
        this.scanner = scanner;
    }

    public void menuProdutos(){
        System.out.println("------------------------ Gerenciamento de Produtos ------------------------\n\n");
        System.out.println("Escolha uma opção:\n1 - Adicionar Produto\n2 - Listar Produtos\n3 - Procurar Produto\n4 - Editar Produto\n5 - Deletar Produto\n>>> ");
        int opcao = scanner.nextInt();
        switch (opcao) {
            case 1:
                adicionarProduto();
                break;
            case 2:
                listarProdutos();
                break;
            case 3:
                procurarProdutos();
                break;
            case 4:
                editarProduto();
                break;
            case 5:
                deletarProduto();
                break;
            default:
                System.out.println("Opção inválida. Escolha uma opção correta");
                menuProdutos();
                break;
        }
    }

    public void adicionarProduto(){
        System.out.println("------------------------ Cadastro de Produtos ------------------------\n\n");

        String nome = new String();
        double precoUnitario;
        Integer qtdEstoque = null;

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
        System.out.println("------------------------ Lista de Produtos ------------------------\n\n");

        List<Produto> produtos = produtoService.listarProdutos();

        StringBuilder listaProdutos = new StringBuilder();
        for (Produto p : produtos) {
            listaProdutos.append(p.toString() + "\n");
        }
        
        
    }

    private void procurarProdutos(){

        int metodo = 0;
        int id = 0;
        String nome = null;

        System.out.println("------------------------ Procurar Produto ------------------------\n\n");

        System.out.println("Escolha o método de pesquisa:\n1 - Por ID\n2 - Por Nome\n>>> ");
        
        try {
            metodo = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            procurarProdutos();
        }

        switch (metodo) {
            case 1:
                
                break;

            case 2:

                break;
        
            default:
                break;
        }


    }

    public void gerenciarProdutos(){

    }

    private void editarProduto(){

    }

    private void deletarProduto(){

    }


}
