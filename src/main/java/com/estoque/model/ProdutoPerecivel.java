package com.estoque.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ProdutoPerecivel extends Produto {

    private LocalDate validade;

    public ProdutoPerecivel() {
    }

    public ProdutoPerecivel(String nome, double preco, int qtd, LocalDate validade) {
        super(nome, preco, qtd);
        this.validade = validade;
    }

    @Override
    public double calcularDesconto() {

        long dias = ChronoUnit.DAYS.between(LocalDate.now(), validade);

        if (dias <= 5) {
            return getPrecoBase() * 0.70;
        } else if (dias <= 10) {
            return getPrecoBase() * 0.85;
        }

        return getPrecoBase();
    }

    @Override
    public String validadeGarantia() {
        return "Validade: " + validade;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }
}
