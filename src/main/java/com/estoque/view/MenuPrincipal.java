package com.estoque.view;

import com.estoque.model.*;
import com.estoque.service.ProdutoService;

import java.time.LocalDate;
import java.util.Scanner;

public class MenuPrincipal {

    Scanner sc = new Scanner(System.in);
    ProdutoService service = new ProdutoService();

    public void iniciar() {

        int op;

        do {

            System.out.println("\n========= ESTOQUE LOJA PRO =========");
            System.out.println("1 - Cadastrar Produto Perecível");
            System.out.println("2 - Cadastrar Produto Eletrônico");
            System.out.println("3 - Listar Produtos");
            System.out.println("4 - Buscar Produto por ID");
            System.out.println("5 - Entrada de Estoque");
            System.out.println("6 - Saída de Estoque");
            System.out.println("7 - Remover Produto");
            System.out.println("8 - Relatório Baixo Estoque");
            System.out.println("9 - Relatório Garantia/Validade");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            op = sc.nextInt();

            switch (op) {

                case 1:
                    cadastrarPerecivel();
                    break;

                case 2:
                    cadastrarEletronico();
                    break;

                case 3:
                    listar();
                    break;

                case 4:
                    buscar();
                    break;

                case 5:
                    entrada();
                    break;

                case 6:
                    saida();
                    break;

                case 7:
                    remover();
                    break;

                case 8:
                    baixoEstoque();
                    break;

                case 9:
                    service.relatorioDescontoEGarantia();
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    private void cadastrarPerecivel() {

        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Preço: ");
        double preco = sc.nextDouble();

        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();

        sc.nextLine();

        System.out.print("Validade (AAAA-MM-DD): ");
        String data = sc.nextLine();

        Produto p = new ProdutoPerecivel(
                nome, preco, qtd, LocalDate.parse(data));

        service.cadastrarProduto(p);

        System.out.println("Produto cadastrado.");
    }

    private void cadastrarEletronico() {

        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Preço: ");
        double preco = sc.nextDouble();

        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();

        System.out.print("Garantia em meses: ");
        int garantia = sc.nextInt();

        Produto p = new ProdutoEletronico(
                nome, preco, qtd, garantia);

        service.cadastrarProduto(p);

        System.out.println("Produto cadastrado.");
    }

    private void listar() {

        for (Produto p : service.listarProdutos()) {

            System.out.println("\nID: " + p.getId());
            System.out.println("Nome: " + p.getNome());
            System.out.println("Qtd: " + p.getQuantidade());
            System.out.println("Preço: R$ " + p.getPrecoBase());
        }
    }

    private void buscar() {

        System.out.print("ID: ");
        int id = sc.nextInt();

        Produto p = service.buscarPorId(id);

        if (p != null) {

            System.out.println("Nome: " + p.getNome());
            System.out.println("Qtd: " + p.getQuantidade());
            System.out.println(p.validadeGarantia());

        } else {
            System.out.println("Não encontrado.");
        }
    }

    private void entrada() {

        System.out.print("ID Produto: ");
        int id = sc.nextInt();

        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();

        service.entradaEstoque(id, qtd);
    }

    private void saida() {

        System.out.print("ID Produto: ");
        int id = sc.nextInt();

        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();

        service.saidaEstoque(id, qtd);
    }

    private void remover() {

        System.out.print("ID: ");
        int id = sc.nextInt();

        service.removerProduto(id);

        System.out.println("Removido.");
    }

    private void baixoEstoque() {

        System.out.print("Limite: ");
        int limite = sc.nextInt();

        service.relatorioBaixoEstoque(limite);
    }
}