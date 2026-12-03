package com.estoque;

import com.estoque.util.ConnectionFactory;

public class TesteConexao {

    public static void main(String[] args) {

        try {
            ConnectionFactory.getConnection();
            System.out.println("Conectado com sucesso ao MySQL!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }
}