package org.aplicacao.dao;

import org.aplicacao.Sessao;
import org.aplicacao.database.DatabaseMaterial;
import org.aplicacao.model.Material;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MaterialDao {

    public static void cadastrar(String nome, String quantidade, String descricao) throws SQLException {
        String sql = "INSERT INTO material (idItem, quantidade, item, descricao, enderecoItem, idUser) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection c = DatabaseMaterial.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            String idAleatorio = UUID.randomUUID().toString(); // Gera o UUID no Java

            ps.setString(1, idAleatorio);
            ps.setString(2, quantidade);
            ps.setString(3, nome);
            ps.setString(4, descricao);
            ps.setString(5, Sessao.userAdress);
            ps.setString(6, Sessao.userId);

            ps.executeUpdate();
        }
    }

    public static List<Material> listarPorNome(String itemBusca) throws SQLException {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT * FROM material WHERE item LIKE ?";

        try (Connection conn = DatabaseMaterial.conectar();

             PreparedStatement ps = conn.prepareStatement(sql)) {
             ps.setString(1, "%"+itemBusca+"%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Material m = new Material(
                            rs.getString("quantidade"),
                            rs.getString("item"),
                            rs.getString("descricao"),
                            rs.getString("enderecoItem"),
                            rs.getString("idUser")
                    );
                    m.setIdItem(rs.getString("idItem")); // Agora usa getString
                    lista.add(m);
                    System.out.println(m.getIdItem());
                }
            }
        }
        return lista;
    }

    public static String updateMaterialInfo(String idItem, String operacao, String troca) {
        String coluna = switch (operacao) {
            case "quantidade"   -> "quantidade";
            case "item"         -> "item";
            case "descricao"    -> "descricao";
            case "enderecoItem" -> "enderecoItem";
            default -> null;
        };

        if (coluna == null) {
            return "erro";
        }

        String sql = "UPDATE material SET " + coluna + " = ? WHERE idItem = ? AND idUser = ?";

        try (Connection conn = DatabaseMaterial.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, troca);
            ps.setString(2, idItem); // Agora usa setString
            ps.setString(3, Sessao.userId);

            int linhas = ps.executeUpdate();
            return linhas > 0 ? "material atualizado" : "erro";

        } catch (SQLException ex) {
            ex.printStackTrace();
            return "erro";
        }
    }

    public static boolean delete(String idItem) {
        String sql = "DELETE FROM material WHERE idItem = ? AND idUser = ?";

        try (Connection conn = DatabaseMaterial.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idItem); // Agora usa setString
            ps.setString(2, Sessao.userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
