package com.estoque.model;

public abstract class Produto {

    private int id;
    private String nome;
    private double precoBase;
    private int quantidade;
    private boolean ativo;

    public Produto() {
    }

    public Produto(String nome, double precoBase, int quantidade) {
        this.nome = nome;
        this.precoBase = precoBase;
        this.quantidade = quantidade;
        this.ativo = true;
    }

    public abstract double calcularDesconto();
    public abstract String validadeGarantia();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}