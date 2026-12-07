package com.lucastameirao.estoque.ui;

import java.util.Scanner;

public class MenuCLI {

    private static void cabecalho(){
        StringBuilder cabecalho = new StringBuilder("------------------------ Estoque API ------------------------\n");
        System.out.println(cabecalho);
    }

    private static void menuPrincipal(Scanner scanner){
        
        StringBuilder menu = new StringBuilder("Escolha uma opção:\n1 - Cadastrar produto\n2 - Procurar produtos\n3 - Gerenciar Produtos\n>>> ");
        System.out.println(menu);

        String opcao = scanner.next();

        switch (opcao) {
            case "1":
                ProdutoCLI.adicionarProduto(scanner, null);
                break;

            case "2":
                
                break;

            case "3":

                break;
        
            default:
                opcaoInvalida(scanner);
                break;
        }
    }

    private static void opcaoInvalida(Scanner scanner){
        System.out.println("Opção inválida. Escolha uma opção correta");
        menuPrincipal(scanner);
    }

    public void inicio(Scanner scanner){
        cabecalho();
        menuPrincipal(scanner);
    }
}
