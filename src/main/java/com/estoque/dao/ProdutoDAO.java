package com.estoque.dao;

import com.estoque.model.*;
import com.estoque.util.ConnectionFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public void inserir(Produto p) {

        String sql = """
            INSERT INTO produtos
            (tipo,nome,preco_base,quantidade,ativo,validade,garantia_meses)
            VALUES (?,?,?,?,?,?,?)
        """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (p instanceof ProdutoPerecivel) {

                ProdutoPerecivel pp = (ProdutoPerecivel) p;

                stmt.setString(1, "PERECIVEL");
                stmt.setString(2, pp.getNome());
                stmt.setDouble(3, pp.getPrecoBase());
                stmt.setInt(4, pp.getQuantidade());
                stmt.setBoolean(5, true);
                stmt.setDate(6, Date.valueOf(pp.getValidade()));
                stmt.setNull(7, Types.INTEGER);

            } else {

                ProdutoEletronico pe = (ProdutoEletronico) p;

                stmt.setString(1, "ELETRONICO");
                stmt.setString(2, pe.getNome());
                stmt.setDouble(3, pe.getPrecoBase());
                stmt.setInt(4, pe.getQuantidade());
                stmt.setBoolean(5, true);
                stmt.setNull(6, Types.DATE);
                stmt.setInt(7, pe.getGarantiaMeses());
            }

            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao inserir produto: " + e.getMessage());
        }
    }

    public List<Produto> listarTodos() {

        List<Produto> lista = new ArrayList<>();

        String sql = "SELECT * FROM produtos WHERE ativo = true";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                String tipo = rs.getString("tipo");

                Produto p;

                if (tipo.equals("PERECIVEL")) {

                    p = new ProdutoPerecivel(
                            rs.getString("nome"),
                            rs.getDouble("preco_base"),
                            rs.getInt("quantidade"),
                            rs.getDate("validade").toLocalDate()
                    );

                } else {

                    p = new ProdutoEletronico(
                            rs.getString("nome"),
                            rs.getDouble("preco_base"),
                            rs.getInt("quantidade"),
                            rs.getInt("garantia_meses")
                    );
                }

                p.setId(rs.getInt("id"));
                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }

    public Produto buscarPorId(int id) {

        String sql = "SELECT * FROM produtos WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String tipo = rs.getString("tipo");

                Produto p;

                if (tipo.equals("PERECIVEL")) {

                    p = new ProdutoPerecivel(
                            rs.getString("nome"),
                            rs.getDouble("preco_base"),
                            rs.getInt("quantidade"),
                            rs.getDate("validade").toLocalDate()
                    );

                } else {

                    p = new ProdutoEletronico(
                            rs.getString("nome"),
                            rs.getDouble("preco_base"),
                            rs.getInt("quantidade"),
                            rs.getInt("garantia_meses")
                    );
                }

                p.setId(rs.getInt("id"));
                return p;
            }

        } catch (Exception e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }

        return null;
    }

    public void atualizarQuantidade(int id, int novaQtd) {

        String sql = "UPDATE produtos SET quantidade=? WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, novaQtd);
            stmt.setInt(2, id);

            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao atualizar estoque.");
        }
    }

    public void remover(int id) {

        String sql = "UPDATE produtos SET ativo=false WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao remover.");
        }
    }
}
