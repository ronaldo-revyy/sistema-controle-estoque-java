package com.estoque.service;

import com.estoque.dao.MovimentacaoDAO;
import com.estoque.dao.ProdutoDAO;
import com.estoque.model.Produto;

import java.util.List;

public class ProdutoService {

    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private MovimentacaoDAO movDAO = new MovimentacaoDAO();

    public void cadastrarProduto(Produto p) {
        produtoDAO.inserir(p);
    }

    public List<Produto> listarProdutos() {
        return produtoDAO.listarTodos();
    }

    public Produto buscarPorId(int id) {
        return produtoDAO.buscarPorId(id);
    }

    public void removerProduto(int id) {
        produtoDAO.remover(id);
    }

    public void entradaEstoque(int id, int qtd) {

        Produto p = produtoDAO.buscarPorId(id);

        if (p != null) {

            int novaQtd = p.getQuantidade() + qtd;

            produtoDAO.atualizarQuantidade(id, novaQtd);
            movDAO.registrar(id, "ENTRADA", qtd, "Reposição de estoque");

            System.out.println("Entrada registrada com sucesso.");
        }
    }

    public void saidaEstoque(int id, int qtd) {

        Produto p = produtoDAO.buscarPorId(id);

        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        if (p.getQuantidade() < qtd) {
            System.out.println("Estoque insuficiente.");
            return;
        }

        int novaQtd = p.getQuantidade() - qtd;

        produtoDAO.atualizarQuantidade(id, novaQtd);
        movDAO.registrar(id, "SAIDA", qtd, "Venda");

        System.out.println("Saída registrada com sucesso.");
    }

    public void relatorioBaixoEstoque(int limite) {

        List<Produto> lista = produtoDAO.listarTodos();

        System.out.println("\n=== RELATÓRIO BAIXO ESTOQUE ===");

        for (Produto p : lista) {

            if (p.getQuantidade() <= limite) {

                System.out.println("ID: " + p.getId());
                System.out.println("Nome: " + p.getNome());
                System.out.println("Qtd: " + p.getQuantidade());
                System.out.println("------------------");
            }
        }
    }

    public void relatorioDescontoEGarantia() {

        List<Produto> lista = produtoDAO.listarTodos();

        System.out.println("\n=== RELATÓRIO PRODUTOS ===");

        for (Produto p : lista) {

            System.out.println("ID: " + p.getId());
            System.out.println("Nome: " + p.getNome());

            System.out.println("Preço Base: R$ " + p.getPrecoBase());
            System.out.println("Preço Final: R$ " + p.calcularDesconto());

            // POLIMORFISMO AQUI
            System.out.println(p.validadeGarantia());

            System.out.println("----------------------");
        }
    }
}