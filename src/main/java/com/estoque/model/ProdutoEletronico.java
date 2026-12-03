package com.estoque.model;

public class ProdutoEletronico extends Produto {

    private int garantiaMeses;

    public ProdutoEletronico() {
    }

    public ProdutoEletronico(String nome, double preco, int qtd, int garantia) {
        super(nome, preco, qtd);
        this.garantiaMeses = garantia;
    }

    @Override
    public double calcularDesconto() {

        if (getQuantidade() > 20) {
            return getPrecoBase() * 0.90;
        }

        return getPrecoBase();
    }

    @Override
    public String validadeGarantia() {
        return "Garantia: " + garantiaMeses + " meses";
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }
}