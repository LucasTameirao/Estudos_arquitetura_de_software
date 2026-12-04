package com.lucastameirao.estoque.model;

public class Produto {
    private static int id = 0;
    private static int qtdEmEstoque;
    private String nome;
    private double precoUnitario;

    public Produto(int estoque, String nome, double precoUnitario){
        id = id + 1;
        qtdEmEstoque = estoque;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
    }

    public int adicionarAoEstoque(int qtd){

        qtdEmEstoque = qtdEmEstoque + qtd;

        return qtdEmEstoque;
    }

    public int removerDoEstoque(int qtd){

        if (qtd < qtdEmEstoque) {
            throw new IllegalStateException("Quantidade escolhida maior que o estoque disponível");
        }

        qtdEmEstoque = qtdEmEstoque - qtd;

        return qtdEmEstoque;
    }

    public String alterarNome(String nome){
        this.nome = nome;
        return this.nome;
    }

    public double alterarPreco(double novoPreco){
        precoUnitario = novoPreco;
        return precoUnitario;
    }

    public int getId(){
        return id;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("");
        s.append("id: " + id);
        s.append("estoque : " + qtdEmEstoque);
        s.append("nome: " + nome);
        s.append("preço unitário: " + precoUnitario);

        return s.toString();
    }

    public String setNome(String nome){
        this.nome = nome;
        return this.nome;
    }

    public double setPrecoUnitario(double precoUnitario){
        this.precoUnitario = precoUnitario;
        return this.precoUnitario;
    }

    public String getNome(){
        return nome;
    }

    public double getPrecoUnitario(){
        return precoUnitario;
    }

}
