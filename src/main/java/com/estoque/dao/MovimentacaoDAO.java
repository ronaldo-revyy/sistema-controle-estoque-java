package com.estoque.dao;

import com.estoque.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MovimentacaoDAO {

    public void registrar(int produtoId, String tipo, int qtd, String obs) {

        String sql = """
            INSERT INTO movimentacoes
            (produto_id,tipo_mov,qtd,obs)
            VALUES (?,?,?,?)
        """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, produtoId);
            stmt.setString(2, tipo);
            stmt.setInt(3, qtd);
            stmt.setString(4, obs);

            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao registrar movimentação.");
        }
    }
}
